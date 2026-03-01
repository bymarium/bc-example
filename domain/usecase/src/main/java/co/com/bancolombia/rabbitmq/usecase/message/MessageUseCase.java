package co.com.bancolombia.rabbitmq.usecase.message;

import co.com.bancolombia.rabbitmq.model.events.gateways.EventsGateway;
import co.com.bancolombia.rabbitmq.model.message.Message;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class MessageUseCase {
    private final EventsGateway eventsGateway;

    public Mono<Void> emitMessage(Message message) {
        return eventsGateway.emit(message);
    }
}
