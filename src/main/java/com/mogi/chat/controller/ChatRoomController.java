package com.mogi.chat.controller;

import com.dtcenter.dtlab.entity.ChatMessage;
import com.dtcenter.dtlab.entity.ChatRoom;
import com.dtcenter.dtlab.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/room")
@RequiredArgsConstructor
public class ChatRoomController {

    private final ChatRoomRepository chatRoomRepository;

    @PostMapping("/create")
    public void sendMessage(@RequestBody ChatRoom chatRoom) {

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findRoom(@PathVariable("id") long id) {
        try {
            ChatRoom room = chatRoomRepository.findById(id);

            if (room != null) {
                return new ResponseEntity<>(room, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
        }
    }
}
