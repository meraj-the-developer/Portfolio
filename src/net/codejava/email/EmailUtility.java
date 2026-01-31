package net.codejava.email;

import java.util.Date;
import java.util.Properties;
import javax.mail.Address;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailUtility {
  public static void sendEmail(String host, String port, String userName, String password, String toAddress, String subject, String message) throws AddressException, MessagingException {
    String mess = "Hi " + subject + ",\r\n" + 
      "Thank You for reaching out for your queries : " + message + "\r\n" + 
      "Will Get Back To You Soon\r\n \r\n-- \r\n" + 
      "Thanks & Regards\r\n" + 
      "MERAJ KHAN\r\n" + 
      "Sr. Software Engineer\r\n" + 
      "(E) merajkhan101@gmail.com";
    Properties properties = new Properties();
    properties.put("mail.smtp.host", host);
    properties.put("mail.smtp.port", port);
    properties.put("mail.smtp.auth", "true");
    properties.put("mail.smtp.starttls.enable", "true");
	/*
	 * Object object = new Object(); Session session =
	 * Session.getInstance(properties, (Authenticator)object);
	 */
    Session session = Session.getDefaultInstance(properties,  
    	    new javax.mail.Authenticator() {  
    	      protected PasswordAuthentication getPasswordAuthentication() {  
    	    return new PasswordAuthentication(userName,password);  
    	      }  
    	    });  
    MimeMessage mimeMessage = new MimeMessage(session);
    mimeMessage.setFrom((Address)new InternetAddress(userName));
    InternetAddress[] toAddresses = { new InternetAddress(toAddress) };
    mimeMessage.setRecipients(Message.RecipientType.TO, (Address[])toAddresses);
    mimeMessage.setSubject("RE:merajKhan.site");
    mimeMessage.setSentDate(new Date());
    mimeMessage.setText(mess);
    Transport.send((Message)mimeMessage);
  }
}
