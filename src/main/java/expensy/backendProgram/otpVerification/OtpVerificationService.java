package expensy.backendProgram.otpVerification;

import expensy.backendProgram.mailUtils.MailTemplate;
import expensy.backendProgram.serviceImplementations.EmailServiceImplementation;
import expensy.backendProgram.serviceImplementations.SelectEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.annotation.JsonAppend;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

@Service
public class OtpVerificationService {
    @Autowired
    SelectEmailService selectEmailService;

    @Autowired
    MailTemplate mailTemplate;


    private final SecureRandom secureRandom = new SecureRandom();

    public Object getOtp(String toEmail) {

        int number = secureRandom.nextInt(900000);
        int otp = 100000 + number;

        Map<String,Object>response = new HashMap<>();
        response.put("code",200);
        response.put("otp",String.valueOf(otp));

        String subject = "OTP VERIFICATION FOR REGISTRATION";
        String message = "Your OTP is :- <strong><h3>"+String.valueOf(otp)+"</h3></strong>";
        String body = mailTemplate.getMailTemplate(message);

        selectEmailService.sendOtpMail(toEmail,subject,body);


        return response;
    }
}
