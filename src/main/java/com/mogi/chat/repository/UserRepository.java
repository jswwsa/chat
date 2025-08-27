package com.mogi.chat.repository;

import com.mogi.chat.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    @EntityGraph(attributePaths = "userChatRoomLinks")
    User findByName(String name);

    @EntityGraph(attributePaths = "userChatRoomLinks")
    List<User> findAll();
}
