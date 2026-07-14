package com.flmfoods.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
	Logger log= LoggerFactory.getLogger(LoggingAspect.class);
	@Before("execution(* com.flmfoods.controller.ItemController.getAllItems(..))")
	public void logBefore() {
		log.info("Entering method");
	}
	
	@After("execution(* com.flmfoods.controller.ItemController.getAllItems(..))")
	public void logAfter() {
		log.info("Method executed");
	}
}
