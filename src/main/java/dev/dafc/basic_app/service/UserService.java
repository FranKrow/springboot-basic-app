package dev.dafc.basic_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import dev.dafc.basic_app.dto.UserDTO;
import dev.dafc.basic_app.mapper.Mapper;
import dev.dafc.basic_app.model.User;
import dev.dafc.basic_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;

    public List<UserDTO> getAll() {
        return userRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    public UserDTO create(UserDTO userDTO) {
        User user = Mapper.toEntity(userDTO);

        return Mapper.toDTO(userRepo.save(user));
    }

}
