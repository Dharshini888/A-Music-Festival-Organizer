// package com.examly.springapp.aspect;

// import org.aspectj.lang.annotation.Aspect;

// @Aspect
// public class LoggingAspect {

// //logger.info

// }

package com.examly.springapp.aspect;



import org.aspectj.lang.annotation.AfterReturning;

import org.aspectj.lang.annotation.Aspect;

import org.aspectj.lang.annotation.Before;

import org.aspectj.lang.JoinPoint;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;



@Aspect
@Component
public class LoggingAspect {



    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);



    @Before("execution(* com.examly.springapp.service.*.*(..))")

    public void logBeforeMethod(JoinPoint joinPoint) {

        logger.info("Executing method: " + joinPoint.getSignature().toShortString());

    }



    @AfterReturning("execution(* com.examly.springapp.service.*.*(..))")

    public void logAfterMethod(JoinPoint joinPoint) {

        logger.info("Completed execution of method: " + joinPoint.getSignature().toShortString());

    }

}