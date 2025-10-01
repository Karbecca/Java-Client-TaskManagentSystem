/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package karbecca.auca.rw.utils;

import java.net.Authenticator;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author karbecca
 */
public class Mailer {
    public static boolean send(String email, String message, String subject) {
		String host = "smtp.gmail.com";
		String port = "587";
		String username = "dushimeconso1234@gmail.com";
		String password = "hzpy ahcy vjwb kord";
                
                Properties props = new Properties();
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", port);
		props.put("mail.smtp.auth", true);
		props.put("mail.smtp.starttls.enable",true);
//		props.put("mail.debug", true);
//		props.put("mail.smtp.ssl.protocols", "TLSv1.3");
//		props.put("mail.smtp.ssl.ciphersuites", "TLS_AES_128_GCM_SHA256");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		
		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});
		try {
			Message msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(username));
			msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
			msg.setSubject(subject);
			msg.setText(message);
			
			Transport.send(msg);
			return true;
		}catch(Exception e) {
			e.printStackTrace();
                        return false;
		}
                
	}

}
