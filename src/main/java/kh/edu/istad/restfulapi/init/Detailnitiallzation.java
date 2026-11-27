package kh.edu.istad.restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class Detailnitiallzation {
    private final UserRepository userRepository;



    @PostConstruct
    void init(){
        if(userRepository.count() == 0) {
            //insert user into table m1_user
            //1. create enity object
            User user1 = new User();
            user1.setFullName("Admin");
            user1.setUsername("admin");
            user1.setPassword("qwer");
            user1.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Admin2");
            user2.setUsername("admin2");
            user2.setPassword("qwer");
            user2.setIsActive(true);

            User user3 = new User();
            user3.setFullName("Puthy Lyhong");
            user3.setUsername("puthylyhong");
            user3.setPassword("qwer");
            user3.setIsActive(false);

            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

        }
    }
}
