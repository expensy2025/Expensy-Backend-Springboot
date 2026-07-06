package expensy.backendProgram.otpVerification;

import expensy.backendProgram.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OtpVerificationController {

    @Autowired
    OtpVerificationService otpVerificationService;

    @GetMapping("/verifyOtp/{email}")
    public Object verifyOtp(@PathVariable("email") String toEmail){
        return otpVerificationService.getOtp(toEmail);
    }
}
