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
@Table(name ="conversations_members")
public class ConversationsMembers {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String conversationMemberId;
    private String conversationMemberName;

    private String conversationId;
    private String userI;
}
