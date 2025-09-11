package com.pulsepayep.electronicinvoicingsystem.application.service.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import com.pulsepayep.electronicinvoicingsystem.domain.port.in.auth.UserUseCase;
import com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth.UserRepositoryPort;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService implements UserUseCase {
  private final UserRepositoryPort userRepositoryPort;

  @Override
  @Transactional(readOnly = true)
  public Optional<User> findByUsername(String username) {
    return this.userRepositoryPort.findByUsername(username);
  }
}
