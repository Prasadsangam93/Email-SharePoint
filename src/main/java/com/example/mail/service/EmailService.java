package com.example.mail.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendSharedPointFiles(String to) throws Exception {

        String folderPath = "C:/sharedpoint-files";

        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) ->
                name.endsWith(".xls") ||
                name.endsWith(".xlsx") ||
                name.endsWith(".pdf"));

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject("Excel and PDF Files");
        helper.setText("Please find attached Excel and PDF files from sharedpoint-files folder.");

        if (files != null) {
            for (File file : files) {
                helper.addAttachment(file.getName(), file);
            }
        }

        mailSender.send(message);
    }
}