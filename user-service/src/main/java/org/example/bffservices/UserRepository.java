package org.example.bffservices;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Optional;

@Repository
public class UserRepository {

    private final HashMap<Long, UserDTO> userRepo = new HashMap<>();

    public UserRepository() {
        UserDTO user = UserDTO.builder()
                .id(1L)
                .fullName("Test User Name")
                .email("testemail@mail.com")
                .phoneNumber("+1234567890")
                .deliveryAddress("Lenina st.")
                .build();
        userRepo.put(1L, user);
    }

    public Optional<UserDTO> findByID(Long id) {
        return Optional.ofNullable(userRepo.get(id));
    }
}
