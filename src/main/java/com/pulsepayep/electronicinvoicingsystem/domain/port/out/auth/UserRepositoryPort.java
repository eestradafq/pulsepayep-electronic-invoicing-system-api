package com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import java.util.Optional;

public interface UserRepositoryPort {
  Optional<User> findByUsername(String username);

  Optional<User> findById(Long id);

  boolean existsByUsername(String username);

  boolean existsByEmail(String email);

  User save(User user);
}
