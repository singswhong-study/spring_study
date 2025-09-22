package com.example.spring_study.repository;

import com.example.spring_study.domain.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final Map<Long, User> store = new HashMap<>();

    public InMemoryUserRepository() {
        // 임시 데이터 추가
        store.put(1L, new User(1L, "A", "A@email.com"));
        store.put(2L, new User(2L, "B", "B@email.com"));
    }

    @Override
    public User findById(Long id) {
        return store.get(id);
    }

    @Override
    public void save(User user) {
        store.put(user.getId(), user);
    }
}
