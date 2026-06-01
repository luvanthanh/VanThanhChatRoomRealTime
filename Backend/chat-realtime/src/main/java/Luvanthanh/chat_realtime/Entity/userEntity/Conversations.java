package Luvanthanh.chat_realtime.Entity.userEntity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name ="conversations")
public class Conversations {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String  conversationId;
    private String conversationType;
    private String conversationName;
    private String conversationBy;
    private String conversationAt;
}
