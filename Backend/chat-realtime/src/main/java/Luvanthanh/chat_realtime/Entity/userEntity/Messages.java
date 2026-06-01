package Luvanthanh.chat_realtime.Entity.userEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name ="messages")
public class Messages {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String messageId;
    private LocalDateTime messageCreateAt;
    private String messageContent;


    private String  conversationId;
    private String userId;

}
