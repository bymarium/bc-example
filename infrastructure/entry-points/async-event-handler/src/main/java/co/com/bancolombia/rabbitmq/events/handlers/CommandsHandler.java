package co.com.bancolombia.rabbitmq.events.handlers;

import lombok.RequiredArgsConstructor;
import org.reactivecommons.api.domain.Command;
import org.reactivecommons.async.impl.config.annotations.EnableCommandListeners;
import reactor.core.publisher.Mono;
import lombok.extern.java.Log;
import java.util.logging.Level;

@Log
@RequiredArgsConstructor
@EnableCommandListeners
public class CommandsHandler {
//    private final SampleUseCase sampleUseCase;

    public Mono<Void> handleCommandA(Command<Object/*change for proper model*/> command) {
        log.log(Level.INFO, "Command received: {0} -> {1}", new Object[]{command.getName(), command.getData()}); // TODO: Remove this line
//        return sampleUseCase.doSomething(command.getData());
        return Mono.empty();
    }

}
