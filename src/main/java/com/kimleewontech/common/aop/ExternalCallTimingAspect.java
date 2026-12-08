package com.kimleewontech.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExternalCallTimingAspect {

	@Around("within(com.kimleewontech.payment.gateway.PortOneClient)")
	public Object measureExternalCall(ProceedingJoinPoint joinPoint) throws Throwable {
		String methodName = joinPoint.getSignature().getName();  // 호출된 메서드 이름
		long start = System.nanoTime();                          // 시작 시각
		boolean success = false;

		try {
			Object result = joinPoint.proceed();  // PortOneClient 메서드 실행
			success = true;                       // 예외 없이 끝나면 성공
			return result;                        // 결과를 그대로 돌려줌
		} finally {
			long elapsedMs = (System.nanoTime() - start) / 1_000_000;   // 걸린 시간(ms)
			log.info("[외부 호출] PortOne.{} {}ms success={}", methodName, elapsedMs, success);
		}
	}
}
