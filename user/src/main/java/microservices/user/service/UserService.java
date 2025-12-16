package microservices.user.service;

import microservices.user.dto.EmailMessageDTO;
import microservices.user.producer.EmailProducer;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final EmailProducer emailProducer;

    public UserService(EmailProducer emailProducer){
        this.emailProducer = emailProducer;
    }

    public String registerUser(String name, String email){

        UUID userId = UUID.randomUUID();

        EmailMessageDTO dto = new EmailMessageDTO(
                userId,
                email,
                "Welcome " + name,
                "Hello " + name + ", thanks for register!"
        );

        emailProducer.sendEmail(dto);
        return "User register success and email send";
    }
}
