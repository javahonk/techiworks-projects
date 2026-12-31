package com.example.workshop.staff;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
class FirstOwner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(FirstOwner.class);

    private final StaffRepository staff;
    private final PasswordEncoder encoder;
    private final String password;

    FirstOwner(StaffRepository staff, PasswordEncoder encoder,
               @Value("${OWNER_PASSWORD:}") String password) {
        this.staff = staff;
        this.encoder = encoder;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (staff.count() > 0) {
            return;
        }
        if (password.length() < 12) {
            log.warn("Nobody can log in: set OWNER_PASSWORD (12 letters or more) and restart");
            return;
        }
        staff.save(new StaffMember("owner", encoder.encode(password), StaffRole.OWNER));
        log.info("Account 'owner' created");
    }
}
