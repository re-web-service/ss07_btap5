package com.demo.aspect;


import com.demo.exception.HighRiskException;
import com.demo.exception.InvalidAddressException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitoringAspect {

    @Around(
            "execution(* com.demo.service.TransactionService.performTransaction(..))"
    )
    public Object monitorTransaction(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String walletAddress = (String) args[0];
        double amount = (double) args[1];

        System.out.println("===== TRANSACTION LOG =====");
        System.out.println("Wallet: " + walletAddress);
        System.out.println("Amount: " + amount);

        // Validate amount
        if (amount < 0) {

            throw new IllegalArgumentException(
                    "Số tiền không được âm"
            );
        }

        // Validate wallet
        if (walletAddress == null
                || walletAddress.trim().length() < 5) {

            throw new InvalidAddressException(
                    "Địa chỉ ví không hợp lệ"
            );
        }

        // High risk detection
        if (amount > 10000) {

            throw new HighRiskException(
                    "Giao dịch vượt ngưỡng an toàn. Yêu cầu duyệt thủ công"
            );
        }

        Object result = joinPoint.proceed();

        System.out.println("Transaction completed successfully");

        return result;
    }
}