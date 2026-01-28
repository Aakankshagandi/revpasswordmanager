package com.rev.passwordmanager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    @Test
    void testRegisterAndLogin() throws Exception {
        AuthService service = new AuthService();
        User u = new User();
        String username = "test_"+System.currentTimeMillis();
        u.setUsername(username);
        u.setEmail("test@mail.com");
        u.setMasterPassword("ProjectK@12345");
        u.setSecurityQuestion("Pet?");
        u.setSecurityAnswer("dog");

        service.register(u);
        assertNotNull(service.login(username, "ProjectK@12345"));
    }
}