package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.adapter.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Permission;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.UserRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.RoleEntity;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.UserEntity;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.entity.auth.UserRoleEntity;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.PermissionMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.RoleMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.UserMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.PermissionRepository;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.RoleRepository;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.UserRepository;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.UserRoleRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class UserAdapter implements UserRepositoryPort {
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PermissionRepository permissionRepository;
  private final UserRoleRepository userRoleRepository;
  private final UserMapper userMapper;
  private final RoleMapper roleMapper;
  private final PermissionMapper permissionMapper;

  @Override
  public Optional<User> findByUsername(String username) {
    return this.userRepository
        .findByUsername(username)
        .map(this.userMapper::toUser)
        .map(this::getUserRolesAndPermissions);
  }

  @Override
  public Optional<User> findById(Long id) {
    return this.userRepository
        .findById(id)
        .map(this.userMapper::toUser)
        .map(this::getUserRolesAndPermissions);
  }

  @Override
  public boolean existsByUsername(String username) {
    return this.userRepository.existsByUsername(username);
  }

  @Override
  public boolean existsByEmail(String email) {
    return this.userRepository.existsByEmail(email);
  }

  @Override
  @Transactional
  public User save(User user) {
    UserEntity userEntity = this.userMapper.toUserEntity(user);
    userEntity.setIsActive(Boolean.TRUE);
    userEntity.setCreatedDate(LocalDateTime.now());
    userEntity.setCreatedBy(user.getUsername());

    UserEntity savedUserEntity = this.userRepository.save(userEntity);

    Long userId = savedUserEntity.getId();

    Optional.ofNullable(user.getRoles()).orElse(List.of()).stream()
        .map(role -> resolveRoleId(role, userId))
        .filter(Optional::isPresent)
        .map(Optional::get)
        .forEach(
            userRoleEntity -> {
              userRoleEntity.setAssignedDate(LocalDateTime.now());
              userRoleEntity.setAssignedBy("ADMIN");

              this.userRoleRepository.save(userRoleEntity);
            });

    User userSaved = this.userMapper.toUser(savedUserEntity);

    return getUserRolesAndPermissions(userSaved);
  }

  private User getUserRolesAndPermissions(User user) {
    user.setRoles(findRolesWithPermissions(user.getId()));

    return user;
  }

  private List<Role> findRolesWithPermissions(Long userId) {
    return this.roleRepository.findByUserId(userId).stream()
        .map(this.roleMapper::toRole)
        .map(this::attachPermissions)
        .toList();
  }

  private Role attachPermissions(Role role) {
    role.setPermissions(
        Optional.ofNullable(role.getId()).map(this::findPermissionsByRoleId).orElse(List.of()));

    return role;
  }

  private List<Permission> findPermissionsByRoleId(Long roleId) {
    return this.permissionRepository.findByRoleId(roleId).stream()
        .map(this.permissionMapper::toPermission)
        .toList();
  }

  private Optional<UserRoleEntity> resolveRoleId(Role role, Long userId) {
    return findRoleId(role)
        .map(roleId -> UserRoleEntity.builder().userId(userId).roleId(roleId).build());
  }

  private Optional<Long> findRoleId(Role role) {
    return Optional.ofNullable(role.getId())
        .or(
            () ->
                Optional.ofNullable(role.getName())
                    .flatMap(this.roleRepository::findByName)
                    .map(RoleEntity::getId));
  }
}
