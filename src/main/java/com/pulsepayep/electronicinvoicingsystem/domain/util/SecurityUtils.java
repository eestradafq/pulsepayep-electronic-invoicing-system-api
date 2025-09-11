package com.pulsepayep.electronicinvoicingsystem.domain.util;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.experimental.UtilityClass;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@UtilityClass
public class SecurityUtils {

  public static Set<GrantedAuthority> getAuthorities(User user) {
    return Optional.ofNullable(user.getRoles()).stream()
        .flatMap(Collection::stream)
        .flatMap(
            role -> {
              Stream<GrantedAuthority> roleAuthority =
                  Stream.of(new SimpleGrantedAuthority(ConstantUtils.ROLE.concat(role.getName())));
              Stream<GrantedAuthority> permissionAuthorities =
                  Optional.ofNullable(role.getPermissions()).stream()
                      .flatMap(Collection::stream)
                      .map(permission -> new SimpleGrantedAuthority(permission.getName()));
              return Stream.concat(roleAuthority, permissionAuthorities);
            })
        .collect(Collectors.toSet());
  }
}
