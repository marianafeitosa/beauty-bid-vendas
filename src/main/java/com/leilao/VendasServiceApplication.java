package com.leilao;

import com.leilao.common.EventoDTO;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableRetry
@EnableScheduling
@RegisterReflectionForBinding(EventoDTO.class)
public class VendasServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                VendasServiceApplication.class,
                args
        );
    }
}