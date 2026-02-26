package com.scm.helpers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class Helper {

    @Value("${server.baseUrl:http://localhost:8080}")
    private String baseUrl;

    public static String getEmailOfLoggedInUser(Authentication authentication) {
        return authentication.getName(); // normal login only
    }

    public String getLinkForEmailVerificatiton(String emailToken) {
        return this.baseUrl + "/auth/verify-email?token=" + emailToken;
    }
}
