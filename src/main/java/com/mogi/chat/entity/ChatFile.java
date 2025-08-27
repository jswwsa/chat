package com.mogi.chat.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ChatFile {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private long id;

    private String originFileName;

    private String createdFileName;

    private String extension;

    private String fileUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    private ChatRoom chatRoom;

    public ChatFile(String originFileName, String createdFileName, String extension, String fileUrl) {
        this.originFileName = originFileName;
        this.createdFileName = createdFileName;
        this.extension = extension;
        this.fileUrl = fileUrl;
    }
}
