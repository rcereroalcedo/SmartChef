package es.safareyes.smartchef;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

class GenerarHashesTest {

    @Test
    void generarHashes() {
        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        System.out.println(encoder.encode("SmartChef2026!"));
        System.out.println(encoder.encode("SmartChef2026!"));
        System.out.println(encoder.encode("SmartChef2026!"));
    }
}