package ru.wordle.infrastructure.kafka;

import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.wordle.infrastructure.kafka.dto.GameFinishedEventDto;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConsumerFactory<String, GameFinishedEventDto> gameFinishedConsumerFactory(
            KafkaProperties kafkaProperties
    ) {
        JsonDeserializer<GameFinishedEventDto> valueDeserializer =
                new JsonDeserializer<>(GameFinishedEventDto.class, false);

        valueDeserializer.addTrustedPackages(
                "ru.wordle.infrastructure.kafka.dto"
        );

        return new DefaultKafkaConsumerFactory<>(
                kafkaProperties.buildConsumerProperties(),
                new StringDeserializer(),
                valueDeserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, GameFinishedEventDto>
    gameFinishedKafkaListenerContainerFactory(
            ConsumerFactory<String, GameFinishedEventDto> gameFinishedConsumerFactory
    ) {
        ConcurrentKafkaListenerContainerFactory<String, GameFinishedEventDto> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(gameFinishedConsumerFactory);

        return factory;
    }
}