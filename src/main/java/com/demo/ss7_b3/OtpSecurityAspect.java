package com.demo.ss7_b3;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(com.demo.ss7_b3.RequiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        String otp = null;
        for (Object arg : args) {
            if (arg instanceof String value) {
                otp = value;
            }
        }

        if (!verifyOtp(otp)) {
            return "Giao dịch thất bại: Sai OTP";
        }

        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        return otp != null && otp.equals("123456");
    }
}