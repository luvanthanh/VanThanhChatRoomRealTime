package Luvanthanh.chat_realtime.service.userService;


import Luvanthanh.chat_realtime.Entity.enums.Role;
import Luvanthanh.chat_realtime.Entity.userEntity.User;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserUpdateRequest;
import Luvanthanh.chat_realtime.dto.response.APIResponse;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import Luvanthanh.chat_realtime.mapper.userMapper.UserMapper;
import Luvanthanh.chat_realtime.repository.userRepository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;


    public APIResponse<UserResponse> createUser(@RequestBody UserCreationRequest request){
        User user = new User();

        user = userMapper.toUser(request);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        String roles = Role.USER.name();
        user.setRole(roles);
        userRepository.save(user);

        UserResponse userResponse = userMapper.toUserResponse(user);
        return APIResponse.<UserResponse>builder()
                .code(1000)
                .message(" Đã thêm user thành công !")
                .data(userResponse)
                .build();
    }


    public APIResponse<UserResponse> updateUser(@RequestBody UserUpdateRequest request , @PathVariable String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User not found!"));

        userMapper.toUpdateUser(user, request);
        userRepository.save(user);
        UserResponse userResponse = userMapper.toUserResponse(user);
        return APIResponse.<UserResponse>builder()
                .code(1000)
                .message(" đã update user thành công!")
                .data(userResponse)
                .build();
    }



}
