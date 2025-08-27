package com.mogi.chat.entity;

import com.mogi.chat.entity.link.UserChatRoomLink;
import com.mogi.chat.type.Role;
import com.mogi.chat.type.RoleDept;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private long id;

    private String name;

    private String password;

    private String refreshToken;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private RoleDept roleDept;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<UserChatRoomLink> userChatRoomLinks;

}
