package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import kh.edu.istad.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.data.repository.core.RepositoryCreationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    @Override
    public void deleteById(UUID id){
        //validate user id

    }

    @Override
    public UserResponse create(UserCreateRequest  userCreateRequest) {
        User user = new User();
        user.setFullName(userCreateRequest.fullName());
        user.setUsername(userCreateRequest.username());
        user.setPassword(userCreateRequest.password());
        user.setIsActive(true);

        User savedUser =  userRepository.save(user);
        log.info("After saving user: {}", user.getId());

        return UserResponse.builder()
                .id(user.getId())
                .fullname(user.getFullName())
                .isActive(user.getIsActive())
                .build();
    }


    @Override
    public List<UserResponse> getAll(){

        return userRepository.findAll()
                .stream()
                .map( user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .stream()
                .map( user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .findAny().orElseThrow(() -> new ResponseStatusException
                        (HttpStatus.NOT_FOUND, "Resource not found"));
    }

}


