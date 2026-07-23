package com.example.bankcards.service;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.dto.UserResponse;
import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.mapper.UserMapper;
import com.example.bankcards.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private RegisterRequest registerRequest;
    private UserEntity userEntity;
    private UserResponse userResponse;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest(
                "testuser",
                "password123",
                "test@mail.com",
                "Test User"
        );

        userEntity = UserEntity.builder()
                .id(1L)
                .username("testuser")
                .email("test@mail.com")
                .password("encodedPassword")
                .fullName("Test User")
                .role(Role.USER)
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .build();

        userResponse = new UserResponse(
                1L,
                "testuser",
                "test@mail.com",
                "Test User",
                Role.USER,
                true,
                LocalDateTime.now()
        );
    }

    @Test
    void createUser_shouldReturnUserResponse_whenUserCreated() {
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByUsername(anyString())).thenReturn(false);
        when(userMapper.toEntity(any(RegisterRequest.class))).thenReturn(userEntity);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(userMapper.toDto(any(UserEntity.class))).thenReturn(userResponse);

        UserResponse response = userService.createUser(registerRequest);

        assertThat(response).isNotNull();
        assertThat(response.username()).isEqualTo("testuser");
        assertThat(response.email()).isEqualTo("test@mail.com");
        verify(userRepository, times(1)).save(any(UserEntity.class));
    }

    @Test
    void createUser_shouldThrowException_whenEmailExists() {
        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> userService.createUser(registerRequest));
        verify(userRepository, never()).save(any(UserEntity.class));
    }

    @Test
    void createUser_shouldThrowException_whenUsernameExists() {
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByUsername(anyString())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> userService.createUser(registerRequest));
        verify(userRepository, never()).save(any(UserEntity.class));
    }

    @Test
    void getUserById_shouldReturnUserResponse_whenUserExists() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(userEntity));
        when(userMapper.toDto(any(UserEntity.class))).thenReturn(userResponse);

        UserResponse response = userService.getUserById(1L);

        assertThat(response).isNotNull();
        assertThat(response.username()).isEqualTo("testuser");
    }

    @Test
    void getUserById_shouldThrowException_whenUserNotFound() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.getUserById(1L));
    }

    @Test
    void getAllUsers_shouldReturnPageOfUsers() {
        Pageable pageable = mock(Pageable.class);
        Page<UserEntity> userPage = new PageImpl<>(List.of(userEntity));

        when(userRepository.findAll(any(Pageable.class))).thenReturn(userPage);
        when(userMapper.toDto(any(UserEntity.class))).thenReturn(userResponse);

        Page<UserResponse> response = userService.getAllUsers(pageable);

        assertThat(response).isNotNull();
        assertThat(response.getContent()).hasSize(1);
        assertThat(response.getContent().get(0).username()).isEqualTo("testuser");
    }

    @Test
    void blockUser_shouldSetActiveFalse_whenUserExists() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(userEntity));

        userService.blockUser(1L);

        assertThat(userEntity.getIsActive()).isFalse();
        verify(userRepository, times(1)).save(userEntity);
    }

    @Test
    void blockUser_shouldThrowException_whenUserNotFound() {
        when(userRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.blockUser(1L));
        verify(userRepository, never()).save(any(UserEntity.class));
    }

    @Test
    void activateUser_shouldSetActiveTrue_whenUserExists() {
        userEntity.setIsActive(false);
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(userEntity));

        userService.activateUser(1L);

        assertThat(userEntity.getIsActive()).isTrue();
        verify(userRepository, times(1)).save(userEntity);
    }

    @Test
    void deleteUser_shouldDelete_whenUserExists() {
        when(userRepository.existsById(anyLong())).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteUser_shouldThrowException_whenUserNotFound() {
        when(userRepository.existsById(anyLong())).thenReturn(false);

        assertThrows(RuntimeException.class, () -> userService.deleteUser(1L));
        verify(userRepository, never()).deleteById(anyLong());
    }
}