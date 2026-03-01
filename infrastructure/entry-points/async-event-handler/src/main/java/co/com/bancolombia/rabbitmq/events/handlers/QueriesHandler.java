package co.com.bancolombia.rabbitmq.events.handlers;

import lombok.RequiredArgsConstructor;
import org.reactivecommons.async.impl.config.annotations.EnableQueryListeners;
import reactor.core.publisher.Mono;
import lombok.extern.java.Log;
import java.util.logging.Level;
@Log
@RequiredArgsConstructor
@EnableQueryListeners
public class QueriesHandler {
//    private final SampleUseCase sampleUseCase;



    public Mono<Object/*change for proper model*/> handleQueryA(Object query/*change for proper model*/) {
        log.log(Level.INFO, "Query received -> {0}", query); // TODO: Remove this line
//        return sampleUseCase.doSomethingReturningNoMonoVoid(query);
        return Mono.just("Response Data");
    }

}
