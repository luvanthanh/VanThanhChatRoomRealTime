package Luvanthanh.chat_realtime.mapper.userMapper;

import Luvanthanh.chat_realtime.Entity.userEntity.User;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserCreationRequest;
import Luvanthanh.chat_realtime.dto.request.userRequest.UserUpdateRequest;
import Luvanthanh.chat_realtime.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface UserMapper {
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "userPassword" ,ignore = true)
    User toUser(UserCreationRequest request);
    User toUpdateUser(@MappingTarget User user, UserUpdateRequest request);
    UserResponse toUserResponse(User user);

}
