package com.example.spring_study.service;

import com.example.spring_study.domain.User;
import com.example.spring_study.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository; // 불변성을 위해 final

    // 생성자 주입: 스프링 컨테이너가 UserRepository 구현체를 찾아서 주입
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUserById(Long id) {
        System.out.println("UserService에서 사용자 ID " + id + "를 조회.");
        return userRepository.findById(id);
    }

    public void registerUser(User user) {
        System.out.println("UserService에서 사용자 " + user.getName() + "를 등록.");
        userRepository.save(user);
    }

}
