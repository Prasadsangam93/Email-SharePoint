package com.example.mail.controller;

import com.example.mail.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class MailController {

    private final EmailService emailService;

    public MailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/send-mail")
    public String sendMail() {

        log.info("Send mail API triggered");

        try {
            log.info("Sending email to: prasad.sangam@eidiko-india.com");

            emailService.sendSharedPointFiles("prasad.sangam@eidiko-india.com");

            log.info("Email sent successfully with Excel and PDF files");

            return "Email sent with Excel and PDF files from sharedpoint-files folder";

        } catch (Exception e) {
            log.error("Error occurred while sending email", e);
            return "Failed to send email. Check logs.";
        }
    }
}
