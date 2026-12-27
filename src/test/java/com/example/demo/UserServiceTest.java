// AI-assisted
package com.example.demo;

import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class UserServiceTest {
    private final UserMapper mapper = mock(UserMapper.class);
    private final UserService service = new UserService(mapper);

    @Test
    void findByIdThrowsWhenMissing() {
        assertThrows(ResponseStatusException.class, () -> service.findById(1L));
    }

    @Test
    void deleteThrowsWhenNothingDeleted() {
        assertThrows(ResponseStatusException.class, () -> service.delete(1L));
    }
}
