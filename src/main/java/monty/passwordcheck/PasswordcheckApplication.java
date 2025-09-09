package monty.passwordcheck;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class PasswordcheckApplication {

	public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

//        String rawPassword = "admin";
//        String hashedPassword = "$2a$10$gSAhZrxMllrbgj/kkK9UceBPpChGWJA7SYIb1Mqo.n5aNLq1/oRrC";
        String rawPassword = "user";
        String hashedPassword = "$2a$10$VEjxo0jq2YG9Rbk2HmX9S.k1uZBGYUHdUcid3g/vfiEl7lwWgOH/K";

        boolean result = encoder.matches(rawPassword, hashedPassword);
        System.out.println("Password match: " + result);
	}

}
