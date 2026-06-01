package Luvanthanh.chat_realtime.service.userService;


import Luvanthanh.chat_realtime.Entity.enums.Role;
import Luvanthanh.chat_realtime.Entity.userEntity.User;
import Luvanthanh.chat_realtime.dto.request.userRequest.AuthenticationRequest;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.response.AuthenticationResponse;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import Luvanthanh.chat_realtime.mapper.userMapper.UserMapper;
import Luvanthanh.chat_realtime.repository.userRepository.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Service
@Slf4j
public class AuthenticationService {

    @Autowired
     UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserMapper userMapper;

    @Value("${jwt.signerKey}")
    private String SIGER_KEY;

//    đăng kí
    public UserResponse register(UserCreationRequest request) {
        if(userRepository.existsByUserName(request.getUserName())){
            throw new RuntimeException("User has been in database! ");
        }

        User  user = new User();
        user.setUserName(request.getUserName());
        user.setUserPassword(passwordEncoder.encode(request.getUserPassword()));
        user.setUserPhone(request.getUserPhone());
        user.setUserStatus(true);
        user.setUserAvatar(request.getUserAvatar());
        user.setRole(Role.USER.name());

        userRepository.save(user);
        return userMapper.toUserResponse(user);


    }

    public AuthenticationResponse login(AuthenticationRequest request) {
        User user = userRepository.findByUserName(request.getUserName())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        boolean checkPassword = passwordEncoder.matches(request.getUserPassword(), user.getUserPassword());
        if(!checkPassword){
            throw new  RuntimeException("Wrong password!");
        }
        else{
            String token = generateToken(user);

            return AuthenticationResponse.builder()
                    .authenticated(true)
                    .token(token)
                    .build();
        }
    }

    private String generateToken(User user)
    {
        JWSHeader jwsHeader= new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet jwtClaimsSet= new JWTClaimsSet.Builder()
                .subject(user.getUserName())
                .issuer("Van Thanh Web chat realtime! ")
                .issueTime(new Date())
                .expirationTime(new Date(
                        Instant.now().plus(1, ChronoUnit.HOURS).toEpochMilli()))
                .jwtID(UUID.randomUUID().toString()) // random chuỗi kí tự
                .claim("scope",user.getRole()) //
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader,payload);

        try
        {
            jwsObject.sign(new MACSigner(SIGER_KEY.getBytes()));
            return  jwsObject.serialize();
        }
        catch (JOSEException exception)
        {
            log.error("can't generate token, error message:",exception);
            throw new RuntimeException(exception);
        }
    }


}
