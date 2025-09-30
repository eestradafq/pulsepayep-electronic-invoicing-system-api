package com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.adapter.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Permission;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.RoleRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.PermissionMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.mapper.auth.RoleMapper;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.PermissionRepository;
import com.pulsepayep.electronicinvoicingsystem.infrastructure.outbound.persistence.repository.auth.RoleRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleAdapter implements RoleRepositoryPort {
  private final RoleRepository roleRepository;
  private final PermissionRepository permissionRepository;
  private final RoleMapper roleMapper;
  private final PermissionMapper permissionMapper;

  @Override
  public Optional<Role> findByName(String name) {
    return this.roleRepository
        .findByName(name)
        .map(this.roleMapper::toRole)
        .map(this::enrichRoleWithPermissions);
  }

  private Role enrichRoleWithPermissions(Role role) {
    List<Permission> permissions =
        this.permissionRepository.findByRoleId(role.getId()).stream()
            .map(this.permissionMapper::toPermission)
            .collect(Collectors.toList());
    role.setPermissions(permissions);

    return role;
  }
}
