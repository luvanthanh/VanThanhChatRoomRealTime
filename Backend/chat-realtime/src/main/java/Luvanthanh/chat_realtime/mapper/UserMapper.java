package Luvanthanh.chat_realtime.mapper;


import Luvanthanh.chat_realtime.Entity.entity.User;
import Luvanthanh.chat_realtime.dto.request.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper  {

    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);
}
