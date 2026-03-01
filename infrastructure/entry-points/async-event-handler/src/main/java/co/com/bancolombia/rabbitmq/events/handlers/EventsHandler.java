package co.com.bancolombia.rabbitmq.events.handlers;

import co.com.bancolombia.rabbitmq.model.message.Message;
import co.com.bancolombia.rabbitmq.usecase.message.MessageUseCase;
import lombok.RequiredArgsConstructor;
import org.reactivecommons.api.domain.DomainEvent;
import org.reactivecommons.async.impl.config.annotations.EnableEventListeners;
import reactor.core.publisher.Mono;
import lombok.extern.java.Log;
import java.util.logging.Level;

@Log
@RequiredArgsConstructor
@EnableEventListeners
public class EventsHandler {
    private final MessageUseCase messageUseCase;

    public Mono<Void> handleEventA(DomainEvent<Message> event) {
        log.log(Level.INFO, "Event received: {0} -> {1}", new Object[]{event.getName(), event.getData().getContent()});
        return messageUseCase.emitMessage(event.getData());
    }
}
