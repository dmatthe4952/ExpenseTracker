package com.trtechapp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.trtechapp.model.AppUser;
import com.trtechapp.model.Role;
import com.trtechapp.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                    PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()){
            AppUser adminUser = new AppUser();
            adminUser.setUsername("admin");
            adminUser.setEncryptedPassword(passwordEncoder.encode("admin123"));
            adminUser.setFullName("Administrative User");
            adminUser.setRole(Role.ADMIN);
            userRepository.save(adminUser);

            System.out.println("Admin User created username='admin' and password='admin123' ");
        }
    }
}
