package org.example.bffservices;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/users")
public class UserController {
    protected final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }


    @GetMapping("/{userId}")
    public UserDTO userByID(@PathVariable Long userId) {
        return userRepo.findByID(userId).orElseThrow();
    }


}
