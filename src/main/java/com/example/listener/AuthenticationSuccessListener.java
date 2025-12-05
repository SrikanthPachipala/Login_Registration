package com.example.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.example.util.MailService;
@Component
public class AuthenticationSuccessListener implements ApplicationListener<AuthenticationSuccessEvent> {

    @Autowired
    private MailService mailService;

    @Override
    public void onApplicationEvent(AuthenticationSuccessEvent event) {
        Authentication auth = event.getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String username = auth.getName();
            String subject = "Login Alert - Successful Login";
            String text = String.format("Hello %s,\n\nYou have just successfully logged in to the application.\nIf this wasn't you, please contact support.\n\nRegards,\nYour App", username);
            try {
                mailService.sendSimpleMessage(username, subject, text); // username is email
            } catch (Exception e) {
                // Logging is recommended; don't interrupt login flow
                System.err.println("Failed to send login email: " + e.getMessage());
            }
        }
    }
}