package com.io.github.dev26.wallet;

import org.springframework.boot.flyway.autoconfigure.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


@Configuration
@Profile("dev")
public class DevFlywayConfig {
    
    @Bean
    public FlywayMigrationStrategy cleanThenMigrate() {
        
        return flyway -> {          
            flyway.clean(); 
            flyway.migrate();
        };
    }
}
