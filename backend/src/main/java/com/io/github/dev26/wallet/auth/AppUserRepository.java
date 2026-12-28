package com.io.github.dev26.wallet.auth;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.io.github.dev26.wallet.auth.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long>{        
   
    Optional<AppUser> findByUsername(String username);
    
    boolean existsByUsername(String username);
}
