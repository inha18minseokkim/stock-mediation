package com.kbank.convenience.stock.stock.mediation

import io.micrometer.context.ContextRegistry
import io.micrometer.context.integration.Slf4jThreadLocalAccessor
import org.slf4j.LoggerFactory
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
open class StockMediationApplication
inline fun <reified T> T.logger() = LoggerFactory.getLogger(T::class.java)!!
    fun main(args: Array<String>) {
        // spring.reactor.context-propagation=auto 는 리액터 오퍼레이터가 스레드를 넘나들 때마다
        // ContextRegistry에 등록된 ThreadLocalAccessor들을 스냅샷/복원해주는 훅인데, MDC(Slf4j)용
        // accessor는 기본으로 등록돼있지 않다. 등록해두면 micrometer-tracing-bridge-otel이
        // span 시작 시 MDC에 넣어준 traceId/spanId가 스레드가 바뀌어도(WebClient 응답 등) 유지된다.
        ContextRegistry.getInstance().registerThreadLocalAccessor(Slf4jThreadLocalAccessor())
        SpringApplication.run(StockMediationApplication::class.java, *args)
    }
