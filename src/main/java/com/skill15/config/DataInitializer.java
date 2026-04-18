package com.skill15.config;

import com.skill15.entity.Employee;
import com.skill15.entity.User;
import com.skill15.repository.EmployeeRepository;
import com.skill15.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ── Seed ADMIN user ──────────────────────────────────────────────────
        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ROLE_ADMIN")
                    .build());
            System.out.println("✅ Default ADMIN user created  →  username: admin  |  password: admin123");
        }

        // ── Seed EMPLOYEE user ───────────────────────────────────────────────
        if (userRepository.findByUsername("employee").isEmpty()) {
            userRepository.save(User.builder()
                    .username("employee")
                    .password(passwordEncoder.encode("emp123"))
                    .role("ROLE_EMPLOYEE")
                    .build());
            System.out.println("✅ Default EMPLOYEE user created  →  username: employee  |  password: emp123");
        }

        // ── Seed sample employees ────────────────────────────────────────────
        if (employeeRepository.count() == 0) {
            employeeRepository.save(Employee.builder()
                    .name("Alice Johnson")
                    .email("alice@company.com")
                    .department("Engineering")
                    .designation("Senior Developer")
                    .build());
            employeeRepository.save(Employee.builder()
                    .name("Bob Smith")
                    .email("bob@company.com")
                    .department("HR")
                    .designation("HR Manager")
                    .build());
            System.out.println("✅ Sample employees seeded.");
        }
    }
}
