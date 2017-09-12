package model;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.*;

public class MailSender {
	 
	public void inviaMail(String recipients[ ], String subject, String message , String from, String username, String password) throws MessagingException
	{
	  boolean debug = false;
	 
	  // Impostazioni SMTP
	  Properties props = new Properties();
	  props.put("mail.smtp.starttls.enable", true); // added this line
	  props.put("mail.smtp.host", "smtp.gmail.com");
	  props.put("mail.smtp.user", username);
	  props.put("mail.smtp.password", password);
	  props.put("mail.smtp.port", "587");
	  props.put("mail.smtp.auth", true);
	  
	  // istanzio un oggetto Session
	  Session session = Session.getDefaultInstance(props, null);
	  session.setDebug(debug);
	 
	  // creo l'oggetto Message partendo da Session
	  Message msg = new MimeMessage(session);
	 
	  // Definisco mittente
	  InternetAddress addressFrom = new InternetAddress(from);
	  msg.setFrom(addressFrom);
	 
	  // Destinatari
	  InternetAddress[] addressTo = new InternetAddress[recipients.length]; 
	  for (int i = 0; i < recipients.length; i++)
	  {
	    addressTo[i] = new InternetAddress(recipients[i]);
	  }
	  msg.setRecipients(Message.RecipientType.TO, addressTo);
	 
	  // Imposto il subject, il contenuto ed il content type (testo semplice)
	  msg.setSubject(subject);
	  msg.setContent(message, "text/plain");
	  
	  // Spedisco
	  Transport.send(msg);
	}

}
