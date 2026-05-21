package ra.edu.bai3_session7.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpAspect {
    @Around("@annotation(ra.edu.bai3_session7.annotation.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] args = joinPoint.getArgs();
        String otp = extractOtpFromArgs(args);
        String methodName = joinPoint.getSignature().getName();

        System.out.println("Verifying OTP for method: " + methodName);

        if (otp == null) {
            throw new RuntimeException(
                    String.format("[%s] OTP required: OTP cannot be null", methodName)
            );
        }

        if (otp.trim().isEmpty()) {
            throw new RuntimeException(
                    String.format("[%s] OTP required: OTP cannot be empty", methodName)
            );
        }

        if (!verifyOtpCode(otp)) {
            throw new RuntimeException(
                    String.format("[%s] Invalid OTP: '%s' is incorrect", methodName, otp)
            );
        }

        System.out.println("OTP verified successfully for: " + methodName);

        return joinPoint.proceed();
    }

    private String extractOtpFromArgs(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String) {
                return (String) args[i];
            }
        }
        return null;
    }

    private boolean verifyOtpCode(String otp) {
        return "123456".equals(otp);
    }
}
