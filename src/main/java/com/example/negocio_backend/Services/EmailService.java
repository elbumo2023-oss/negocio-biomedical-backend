package com.example.negocio_backend.Services;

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

        public void sendEmail(String to, String subject, String tempPassword) {
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

                helper.setTo(to);
                helper.setSubject(subject);
                helper.setFrom("elbumo2023@gmail.com");

                // 💎 Plantilla simple y elegante con logo y contraseña
                String htmlContent = """
                <html>
                <body style="font-family: Arial, sans-serif; background-color: #f6f8fa; padding: 40px;">
                    <div style="max-width: 600px; margin: auto; background: white; border-radius: 10px;
                                box-shadow: 0 4px 12px rgba(0,0,0,0.1); padding: 30px;">
                                
                        <div style="text-align: center; margin-bottom: 25px;">
                            <img src="https://storage.googleapis.com/imagenes-biomedicas-sistema/VITANOVA.png"
                                 alt="VITANOVA Logo" style="width: 140px; height: auto;">
                        </div>

                        <h2 style="color: #1E4460; text-align: center;">🔐 Recuperación de Contraseña</h2>

                        <p style="font-size: 16px; color: #333; text-align: justify;">
                            Hola,<br><br>
                            Has solicitado restablecer tu contraseña de acceso a <b>VITANOVA</b>.
                        </p>

                        <p style="font-size: 16px; color: #333;">Tu nueva contraseña temporal es:</p>

                        <div style="text-align: center; margin: 25px 0;">
                            <span style="font-size: 22px; font-weight: bold; color: #1E4460;
                                         background-color: #E8F0FE; padding: 12px 24px;
                                         border-radius: 8px; letter-spacing: 1px;">
                                %s
                            </span>
                        </div>

                        <p style="font-size: 15px; color: #555;">
                            Por seguridad, cámbiala inmediatamente después de iniciar sesión.
                        </p>

                        <hr style="border: none; border-top: 1px solid #ddd; margin: 40px 0;">

                        <p style="text-align: center; color: #888; font-size: 13px; line-height: 1.4;">
                            © 2025 <b>VITANOVA</b> | Sistema Biomédico<br>
                            Este correo fue generado automáticamente, por favor no respondas.
                        </p>
                    </div>
                </body>
                </html>
                """.formatted(tempPassword);

                helper.setText(htmlContent, true);
                mailSender.send(message);

                System.out.println("✅ [EMAIL ENVIADO] a " + to + " con contraseña temporal: " + tempPassword);

            } catch (MessagingException e) {
                throw new RuntimeException("Error al enviar el correo: " + e.getMessage());
            }
        }
}