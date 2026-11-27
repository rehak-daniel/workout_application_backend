package workout.app.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.user.repository.UserRepository;

@Service
@RequiredArgsConstructor 
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

}
