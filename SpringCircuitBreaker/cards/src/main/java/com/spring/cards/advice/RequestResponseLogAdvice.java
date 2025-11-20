package com.spring.cards.advice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;
import org.springframework.web.util.WebUtils;


@Aspect
@Component
public class  RequestResponseLogAdvice{
    Logger logger = LoggerFactory.getLogger(RequestResponseLogAdvice.class);
    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logApi(ProceedingJoinPoint pjp) throws Throwable {

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        HttpServletResponse response = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getResponse();

        ContentCachingRequestWrapper reqWrapper = WebUtils.getNativeRequest(request, ContentCachingRequestWrapper.class);
        ContentCachingResponseWrapper resWrapper = WebUtils.getNativeResponse(response, ContentCachingResponseWrapper.class);

        long start = System.currentTimeMillis();
        Object result = pjp.proceed();
        long timeTaken = System.currentTimeMillis() - start;

        String requestBody = reqWrapper != null ? new String(reqWrapper.getContentAsByteArray()) : null;
        String responseBody = resWrapper != null ? new String(resWrapper.getContentAsByteArray()) : null;

        logger.info("API LOG | method={} uri={} reqBody={} resBody={} time={}ms",
                request.getMethod(),
                request.getRequestURI(),
                requestBody,
                responseBody,
                timeTaken
        );

        return result;
    }
}
