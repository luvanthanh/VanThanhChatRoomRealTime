package Luvanthanh.chat_realtime.controller.userController;


import Luvanthanh.chat_realtime.dto.request.userRequest.AuthenticationRequest;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.response.APIResponse;
import Luvanthanh.chat_realtime.dto.response.AuthenticationResponse;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import Luvanthanh.chat_realtime.service.userService.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/register")
    APIResponse<?> register(@RequestBody UserCreationRequest userCreationRequest){
        var result = authenticationService.register(userCreationRequest);

        return APIResponse.<UserResponse>builder()
                .code(200)
                .data(result)
                .message("Register successfully!")
                .build();
    }


    @PostMapping("/login")
    APIResponse<?> login(@RequestBody AuthenticationRequest request){
        var result = authenticationService.login(request);
        return APIResponse.<AuthenticationResponse>builder()
                .code(200)
                .data(result)
                .message("Login successfully!")
                .build();
    }

}
