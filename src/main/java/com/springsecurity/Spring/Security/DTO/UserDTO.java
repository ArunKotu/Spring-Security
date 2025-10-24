package com.springsecurity.Spring.Security.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@NoArgsConstructor
public class UserDTO {
    @Id
    private String id;
    private String username;
    private String role;
}
