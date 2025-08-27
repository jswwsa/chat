package com.mogi.chat.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private long id;

    private String sender;

    private String content;

    private String roomId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private ChatRoom chatRoom;
}
