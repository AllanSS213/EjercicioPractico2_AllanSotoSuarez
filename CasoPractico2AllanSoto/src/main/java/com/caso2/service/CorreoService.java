package com.caso2.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreoBienvenida(String destinatario, String nombreUsuario) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(destinatario);
            helper.setSubject("Bienvenido al gestor de eventos");
            
            String htmlContent = "<h3>Hola " + nombreUsuario + ",</h3>" +
                    "<p>Bienvenido a nuestra Plataforma de Reservas de Eventos.</p>" +
                    "<p>Puedes acceder al sistema y comenzar a explorar.</p>" +
                    "<br><p>Saludos,<br>El equipo de Gestión</p>";
                    
            helper.setText(htmlContent, true);

            mailSender.send(message);
        } catch (MessagingException e) {
            System.err.println("Error al enviar el correo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("No se pudo enviar correo, probablemente falte configuración SMTP. Error: " + e.getMessage());
        }
    }
}
