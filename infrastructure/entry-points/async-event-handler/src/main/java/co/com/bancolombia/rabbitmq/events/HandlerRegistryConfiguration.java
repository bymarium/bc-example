package co.com.bancolombia.rabbitmq.events;
import co.com.bancolombia.rabbitmq.events.handlers.CommandsHandler;
import co.com.bancolombia.rabbitmq.events.handlers.EventsHandler;
import co.com.bancolombia.rabbitmq.events.handlers.QueriesHandler;
import co.com.bancolombia.rabbitmq.model.message.Message;
import org.reactivecommons.async.api.HandlerRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HandlerRegistryConfiguration {

    // see more at: https://reactivecommons.org/reactive-commons-java/#_handlerregistry_2
    @Bean
    public HandlerRegistry handlerRegistry(CommandsHandler commands, EventsHandler events, QueriesHandler queries) {
        return HandlerRegistry.register()
                .listenEvent("some.event.name", events::handleEventA, Message.class);
    }
}
