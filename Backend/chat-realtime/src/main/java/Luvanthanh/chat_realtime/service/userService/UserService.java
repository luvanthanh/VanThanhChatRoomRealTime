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


}
