package com.pulsepayep.electronicinvoicingsystem.application.service.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.UserRepositoryPort;
import com.pulsepayep.electronicinvoicingsystem.domain.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepositoryPort userRepositoryPort;

  @Override
  @Transactional(readOnly = true)
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    return this.userRepositoryPort
        .findByUsername(username)
        .map(
            user ->
                User.builder()
                    .username(user.getUsername())
                    .password(user.getPasswordHash())
                    .authorities(SecurityUtils.getAuthorities(user))
                    .accountExpired(!user.getIsAccountNonExpired())
                    .accountLocked(!user.getIsAccountNonLocked())
                    .credentialsExpired(!user.getIsCredentialsNonExpired())
                    .disabled(!user.getIsEnabled())
                    .build())
        .orElseThrow(
            () -> new UsernameNotFoundException("User not found with username: " + username));
  }
}
