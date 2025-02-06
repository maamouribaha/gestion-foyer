package tn.esprit.workshopfoyer.AOP;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTimeAspect {


    @Around("execution(* tn.esprit.workshopfoyer.Service.ReservationService.ajouterReservation(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("Execution time of " + joinPoint.getSignature() + " is: " + duration + " milliseconds.");
        return result;
    }
}
