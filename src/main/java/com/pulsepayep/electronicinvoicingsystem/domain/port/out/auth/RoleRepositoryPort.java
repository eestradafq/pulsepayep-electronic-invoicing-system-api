package com.pulsepayep.electronicinvoicingsystem.domain.port.out.auth;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import java.util.Optional;

public interface RoleRepositoryPort {
  Optional<Role> findByName(String name);
}
