package com.mogi.chat.controller;

import com.dtcenter.dtlab.entity.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessageSendingOperations template;

    @MessageMapping("/chat.send") // 클라이언트에서 /pub/chat.send 로 보냄
    public void sendMessage(@Payload ChatMessage message) {
        String destination = "/sub/chatroom/" + message.getRoomId();
        template.convertAndSend(destination, message);
    }
}
