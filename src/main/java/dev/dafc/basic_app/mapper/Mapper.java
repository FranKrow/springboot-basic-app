package dev.dafc.basic_app.mapper;

import dev.dafc.basic_app.dto.UserDTO;
import dev.dafc.basic_app.model.User;

public class Mapper {

    public static UserDTO toDTO(User user) {
        return UserDTO.builder()
                .UserName(user.getName())
                .UserEmail(user.getEmail())
                .build();
    }

    public static User toEntity(UserDTO userDto) {
        return User.builder()
                .name(userDto.getUserName())
                .email(userDto.getUserEmail())
                .build();
    }
}
