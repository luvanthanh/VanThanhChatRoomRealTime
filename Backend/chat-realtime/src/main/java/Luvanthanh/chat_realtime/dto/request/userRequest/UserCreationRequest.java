package Luvanthanh.chat_realtime.dto.request.userRequest;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreationRequest {
    private String userName;
    private String password;
    private String email;
    private String phone;
    private String address;
    private Boolean isOnline;
    private String role;
}
