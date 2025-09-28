package by.innowise.payment_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.util.retry.Retry;

import javax.naming.ServiceUnavailableException;
import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class RandomNumberService {
    private final WebClient randomNumberWebClient;

    @Value("${random_number.min:1}")
    private int min;
    @Value("${random_number.max:100}")
    private int max;
    @Value("${random_number.count:1}")
    private int count;

    public Integer[] getRandomNumber() {
        return randomNumberWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("min", min)
                        .queryParam("max", max)
                        .queryParam("count", count)
                        .build()
                )
                .retrieve()
                .bodyToMono(Integer[].class)
                .retryWhen(Retry.backoff(3, Duration.ofSeconds(1))
                        .filter(e -> e instanceof ServiceUnavailableException))
                .doOnSubscribe(sub -> log.debug("Generating random number"))
                .doOnSuccess(number -> log.debug("Successfully generated random number: {}", number))
                .doOnError(error -> log.error("Failed to generate random number", error))
                .block();
    }
}
