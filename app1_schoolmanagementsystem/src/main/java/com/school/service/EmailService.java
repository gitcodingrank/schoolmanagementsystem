package com.school.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendRegistrationEmail(String toEmail, String studentName) {
        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(toEmail);
            helper.setSubject("Registration Successful");

            String content = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                      <style>
                        body {
                          font-family: 'Segoe UI', sans-serif;
                          background-color: #f9f9f9;
                          color: #333;
                          padding: 20px;
                        }
                        .container {
                          background-color: #ffffff;
                          border-radius: 8px;
                          padding: 30px;
                          max-width: 600px;
                          margin: auto;
                          box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
                        }
                        .header {
                          text-align: center;
                          color: #2c3e50;
                        }
                        .footer {
                          margin-top: 40px;
                          font-size: 12px;
                          color: #888888;
                          text-align: center;
                          border-top: 1px solid #eeeeee;
                          padding-top: 10px;
                        }
                        .button {
                          display: inline-block;
                          padding: 10px 20px;
                          background-color: #2c7be5;
                          color: white;
                          text-decoration: none;
                          border-radius: 5px;
                          margin-top: 20px;
                        }
                      </style>
                    </head>
                    <body>
                      <div class="container">
                        <h2 class="header">Welcome, %s!</h2>
                        <p>Thank you for registering with <strong>Our Learning Portal</strong>.</p>
                        <p>You can now log in using your registered email address and password.</p>

                        <a href="https://yourdomain.com/login" class="button">Login Now</a>

                        <p>If you have any questions, feel free to reply to this email.</p>

                        <div class="footer">
                          &copy; 2025 Our Learning Portal. All rights reserved.<br>
                          Designed with ❤️ for learners in India.
                        </div>
                      </div>
                    </body>
                    </html>
                    """.formatted(studentName);

            helper.setText(content, true); // true => HTML
            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
