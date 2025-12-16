package microservices.user.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import microservices.user.configuration.RabbitMQConfig;
import microservices.user.dto.EmailMessageDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmailProducer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public EmailProducer(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper){
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendEmail(EmailMessageDTO dto){
        try {
            String json = objectMapper.writeValueAsString(dto);

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EMAIL_QUEUE,json
            );
            System.out.println("Message send success" + json);
        } catch (JsonProcessingException e){
            throw  new RuntimeException("Error for convert message from json", e);
        }
    }
}
