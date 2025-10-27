package com.fiap.twin.config;

import com.fiap.twin.domain.AppUser;
import com.fiap.twin.repo.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevSeeder implements CommandLineRunner {
  private final AppUserRepository users;
  private final PasswordEncoder encoder;
  public DevSeeder(AppUserRepository users, PasswordEncoder encoder){
    this.users = users; this.encoder = encoder;
  }

  @Override
  public void run(String... args) {
    users.findByUsername("admin").orElseGet(() -> {
      AppUser u = new AppUser();
      u.setUsername("admin");
      u.setPasswordHash(encoder.encode("admin"));
      u.setRole("ADMIN");
      return users.save(u);
    });
  }
}
