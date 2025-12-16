package microservices.user.dto;

import java.util.UUID;

public record EmailMessageDTO(
        UUID userId,
        String emailTo,
        String subject,
        String body
) { }
