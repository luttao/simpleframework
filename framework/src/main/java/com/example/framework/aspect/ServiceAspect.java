package com.example.framework.aspect;

import com.example.framework.core.annotation.Component;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
@Component
public class ServiceAspect {
    @Pointcut("execution(* com.example.framework.aspect.impl.HelloServiceImpl.test(..))")
    public void pointcut() {
    }
    @Before("pointcut()")
    public void before(JoinPoint joinPoint) {
        System.out.println("开始调用 " + joinPoint);
    }
    @After("pointcut()")
    public void after(JoinPoint joinPoint) {
        System.out.println("调用完成 " + joinPoint);
    }
    @Around("pointcut()")
    public Object aroundMe(JoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object returnValue = null;
        System.out.println("开始计时 " + joinPoint);
        Object[] args = joinPoint.getArgs();
        if(args.length>0){
            if(args[0] instanceof Integer) {
                args[0] = 10;
            }
        }


        returnValue = ((ProceedingJoinPoint)joinPoint).proceed(args);
        System.out.println("执行成功，结束计时 " + joinPoint);

        long endTime = System.currentTimeMillis();
        System.out.println("总耗时 "+ joinPoint + "[" + (endTime - startTime) + "]ms");

        return returnValue;
    }
    @AfterReturning(pointcut = "pointcut()", returning = "returnValue")
    public void afterReturning(JoinPoint joinPoint, Object returnValue){
        System.out.println("无论是空还是有值都返回  " + joinPoint + "，返回值[" + returnValue + "]");
    }

    @AfterThrowing(pointcut = "pointcut()", throwing = "exception")
    public void afterThrowing(JoinPoint joinPoint,  Exception exception){

    }
}
