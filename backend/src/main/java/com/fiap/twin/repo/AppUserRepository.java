package com.fiap.twin.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.fiap.twin.domain.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
  Optional<AppUser> findByUsername(String username);
}
