package Luvanthanh.chat_realtime.dto.request.userRequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class AuthenticationRequest {
    private String userName;
    private String userPassword;
}
