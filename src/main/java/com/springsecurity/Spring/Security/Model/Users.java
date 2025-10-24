package com.springsecurity.Spring.Security.Model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user")
@Setter
@NoArgsConstructor
@Getter
public class Users {
    @Id
    private String id;
    private String username;
    private String password;
    private String role;
}
