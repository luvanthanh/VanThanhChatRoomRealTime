package Luvanthanh.chat_realtime.repository.userRepository;


import Luvanthanh.chat_realtime.Entity.userEntity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,String> {
    boolean  existsByUserName(String userName);

}
