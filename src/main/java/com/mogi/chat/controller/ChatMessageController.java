package com.mogi.chat.controller;

import com.dtcenter.dtlab.entity.ChatFile;
import com.dtcenter.dtlab.entity.ChatMessage;
import com.dtcenter.dtlab.entity.ChatRoom;
import com.dtcenter.dtlab.repository.ChatFileRepository;
import com.dtcenter.dtlab.repository.ChatMessageRepository;
import com.dtcenter.dtlab.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/message")
public class ChatMessageController {

    private final String uploadPath = "C:\\Users\\221208\\Desktop\\upload\\chat\\";

    private final ChatRoomRepository chatRoomRepository;

    private final ChatFileRepository chatFileRepository;

    private final ChatMessageRepository chatMessageRepository;

    @GetMapping("/{roomId}")
    public ResponseEntity<?> saveMessages(@PathVariable("roomId") long roomId) {
        try {
            ChatRoom room = chatRoomRepository.findById(roomId);
            if (!room.getMessages().isEmpty()) {
                return new ResponseEntity<>(room.getMessages(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("대화가 없습니다.", HttpStatus.CONTINUE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("/save/{roomId}")
    public ResponseEntity<?> saveMessages(@PathVariable("roomId") long roomId, @RequestBody ChatMessage message) {
        try {
            ChatRoom room = chatRoomRepository.findById(roomId);
            message.setChatRoom(room);
            ChatMessage chatMessage = chatMessageRepository.save(message);

            if (room.getMessages().isEmpty()) {
                room.setMessages(new ArrayList<>());
            }

            room.getMessages().add(chatMessage);
            return new ResponseEntity<>(chatMessage, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestPart(value = "files", required = false) MultipartFile[] files) {
        try {
            for (MultipartFile file : files) {
                String originName = file.getOriginalFilename();
                String extension = originName.substring(originName.lastIndexOf('.') + 1);
                String filename = UUID.randomUUID() + "_" + originName;

                ChatFile chatFile = new ChatFile(originName, filename, extension, uploadPath + filename);
                chatFileRepository.save(chatFile);

                Path path = Paths.get(uploadPath, filename + "." + extension);
                file.transferTo(path);
            }

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
