package com.pulsepayep.electronicinvoicingsystem.domain.port.in.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import java.util.Optional;

public interface UserUseCase {
  Optional<User> findByUsername(String username);
}
