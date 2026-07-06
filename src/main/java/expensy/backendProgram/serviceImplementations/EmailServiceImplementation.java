package expensy.backendProgram.serviceImplementations;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImplementation {
    @Autowired
    JavaMailSender javaMailSender;

    public void sendMail(String toEmail,String subject,String body){
        try{
            //1.
            SimpleMailMessage mail =  new SimpleMailMessage();
            mail.setTo(toEmail);
            mail.setSubject(subject);
            mail.setText(body);
            javaMailSender.send(mail);
        }catch (Exception e){
            System.out.println("\n"+e+"\n");
        }
    }

    @Async
    public void sendHTMLMail(String toEmail,String subject,String body){
        try{
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper mail  =  new MimeMessageHelper(message,true,"UTF-8");

            mail.setTo(toEmail);
            mail.setSubject(subject);
            mail.setText(body,true);

            javaMailSender.send(message); // message varibale hai
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
