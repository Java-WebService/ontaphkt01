package com.example.hkt;

import com.example.hkt.entity.Book;
import com.example.hkt.repository.BookRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.MDC;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.logging.Filter;
import java.util.logging.LogRecord;

@SpringBootApplication
public class HktApplication {

    public static void main(String[] args) {
        SpringApplication.run(HktApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(BookRepository repo){
        return args -> {
            repo.saveAll(List.of(
                Book.builder().title("Clean Code").author("Robert C. Martin").price(350000.0).publishedYear(2008).build(),
                Book.builder().title("Effective Java").author("Joshua Bloch").price(420000.0).publishedYear(2018).build()
            ));
        };
    }

    @Component
    public static class MdcFilter implements Filter {
        public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
            MDC.put("requestId", UUID.randomUUID().toString().substring(0, 8));
            try { chain.doFilter(req, res); } finally { MDC.remove("requestId"); }
        }

        @Override
        public boolean isLoggable(LogRecord record) {
            return false;
        }
    }

    @Aspect
    @Component
    @Slf4j
    public static class LoggingAspect {
        @Before("execution(* com.example.hkt.controller.*.*(..))")
        public void beforeLog (JoinPoint jp) {
            log.info("API [{}] is calling", jp.getSignature().getName());
        }

        @Around("execution(* com.example.hkt.controller.*.*(..))")
        public Object logTime(ProceedingJoinPoint jp) throws Throwable {
            long start = System.currentTimeMillis();
            Object result = jp.proceed();
            log.info("API [{}] executed in {} ms", jp.getSignature().getName(), (System.currentTimeMillis() - start));
            return result;
        }

        @AfterThrowing(pointcut = "execution(* com.example.hkt.service.*.*(..))", throwing = "ex")
        public void logError(Exception ex) {
            log.error("Service Layer Error: {}", ex.getMessage());
        }
    }
}
