package thicuoimon.duan1.util;

import java.security.SecureRandom;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailUtil {

    private static final String FROM_EMAIL = "shopshoesvvip99@gmail.com";
    private static final String APP_PASSWORD = "ltomoqjmaoycoaiu";
    private static final String CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static Session createMailSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });
    }

    // Gửi thông tin khi tạo mới tài khoản nhân viên
    public static void sendAccountInfo(String toEmail, String username, String password) {
        String subject = "Thông tin tài khoản ShoesVIP";
        String html = "<h3>Xin chào!</h3>"
                + "<p>Tài khoản của bạn đã được tạo trên hệ thống <b>ShoesVIP</b>:</p>"
                + "<ul>"
                + "<li><b>Tên đăng nhập:</b> " + username + "</li>"
                + "<li><b>Mật khẩu:</b> " + password + "</li>"
                + "</ul>"
                + "<p>Vui lòng đăng nhập và đổi mật khẩu sớm nhất có thể.</p>"
                + "<p>Trân trọng,<br>Phòng quản trị ShoesVIP</p>";
        sendHtmlEmail(toEmail, subject, html);
    }

    // Gửi mật khẩu mới khi nhân viên sử dụng chức năng Quên mật khẩu
    public static void sendResetPasswordEmail(String toEmail, String hoTen, String newPassword) {
        String displayName = (hoTen != null && !hoTen.trim().isEmpty()) ? hoTen : toEmail;
        String subject = "Khôi phục mật khẩu - Hệ thống ShoesVIP";
        String html = "<h3>Xin chào " + displayName + ",</h3>"
                + "<p>Hệ thống <b>ShoesVIP</b> đã tiếp nhận yêu cầu đặt lại mật khẩu cho tài khoản của bạn.</p>"
                + "<p>Mật khẩu đăng nhập mới của bạn là: "
                + "<b style='font-size:16px; color:#d9534f;'>" + newPassword + "</b></p>"
                + "<p>Vui lòng đăng nhập bằng mật khẩu này và đổi lại mật khẩu cá nhân ngay sau khi vào hệ thống.</p>"
                + "<p>Trân trọng,<br>Ban quản trị ShoesVIP</p>";
        sendHtmlEmail(toEmail, subject, html);
    }

    private static void sendHtmlEmail(String toEmail, String subject, String htmlContent) {
        if (toEmail == null || toEmail.trim().isEmpty()) {
            throw new IllegalArgumentException("Địa chỉ email người nhận không được để trống.");
        }
        try {
            MimeMessage message = new MimeMessage(createMailSession());
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail.trim()));
            message.setSubject(subject, "UTF-8");
            message.setContent(htmlContent, "text/html; charset=utf-8");

            Transport.send(message);
            System.out.println("Đã gửi email thành công tới: " + toEmail);
        } catch (MessagingException e) {
            throw new RuntimeException("Gửi mail thất bại: " + e.getMessage(), e);
        }
    }

    // Sinh mật khẩu ngẫu nhiên an toàn bằng SecureRandom (gồm chữ hoa, chữ thường, số)
    public static String generateRandomPassword() {
        int length = 8;
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        return sb.toString();
    }
}
