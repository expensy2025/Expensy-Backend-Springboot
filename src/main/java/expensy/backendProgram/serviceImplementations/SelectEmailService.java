package expensy.backendProgram.serviceImplementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SelectEmailService {
    @Autowired(required = true)
    EmailServiceImplementation emailServiceImplementation;

    public void sendWelcomeMail(String toEmail,String subject,String body) {
        emailServiceImplementation.sendHTMLMail(toEmail,subject,body);
    }

    public void sendOtpMail(String toEmail,String subject,String body) {
        emailServiceImplementation.sendHTMLMail(toEmail,subject,body);
    }
}
