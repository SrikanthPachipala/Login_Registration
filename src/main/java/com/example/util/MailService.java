package com.example.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Value;


@Service
public class MailService {
	 @Autowired
	    private JavaMailSender mailSender;

	    @Value("${app.mail.from}")
	    private String from;

	    public void sendSimpleMessage(String to, String subject, String text) {
	        SimpleMailMessage msg = new SimpleMailMessage();
	        msg.setFrom(from);
	        msg.setTo(to);
	        msg.setSubject(subject);
	        msg.setText(text);
	        mailSender.send(msg);
	    }
	}