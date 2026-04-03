package Luvanthanh.chat_realtime.controller.userController;

import Luvanthanh.chat_realtime.Entity.userEntity.User;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserUpdateRequest;
import Luvanthanh.chat_realtime.dto.response.APIResponse;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import Luvanthanh.chat_realtime.service.userService.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

//   thêm mới user
    @PostMapping
    public APIResponse<UserResponse> createdUser(@RequestBody UserCreationRequest request) {
        return userService.createUser(request);
    }

//    sửa user
    @PutMapping("/{user_id}")
    @PreAuthorize("#userId == authentication.name or hasRole('ADMIN')")
    APIResponse<UserResponse> updateUser(@RequestBody UserUpdateRequest request , @PathVariable String user_id) {
        return userService.updateUser(request,user_id);
    }

}
