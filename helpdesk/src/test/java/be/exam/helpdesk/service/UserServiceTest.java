package be.exam.helpdesk.service;

import be.exam.helpdesk.entity.User;
import be.exam.helpdesk.exception.BadRequestException;
import be.exam.helpdesk.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Test
    void cannotCreateUserWithDuplicateEmail() {
        // GIVEN
        User user = new User();
        user.setEmail("test@test.com");

        when(userRepository.existsByEmail("test@test.com")).thenReturn(true);

        // THEN
        assertThrows(
                BadRequestException.class,
                () -> userService.create(user)
        );
    }
}
