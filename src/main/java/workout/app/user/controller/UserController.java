package workout.app.user.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.user.service.UserService;

@RestController
@RequiredArgsConstructor 
public class UserController {

    private final UserService userService;

}
