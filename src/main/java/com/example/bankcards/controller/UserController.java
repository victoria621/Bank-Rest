    package com.example.bankcards.controller;

    import com.example.bankcards.dto.RegisterRequest;
    import com.example.bankcards.dto.UserResponse;
    import com.example.bankcards.service.UserService;
    import io.swagger.v3.oas.annotations.security.SecurityRequirement;
    import io.swagger.v3.oas.annotations.tags.Tag;
    import lombok.RequiredArgsConstructor;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.web.bind.annotation.*;


    @PreAuthorize("hasRole('ADMIN')")
    @RestController
    @RequiredArgsConstructor
    @RequestMapping("/api/admin/users")
    @Tag(name = "Admin Users", description = "Управление пользователями (только для ADMIN)")
    @SecurityRequirement(name = "bearerAuth")
    public class UserController {
        private final UserService userService;
        private static final Logger logger = LoggerFactory.getLogger(UserController.class);

        @PostMapping
        public ResponseEntity<UserResponse> createUser(@RequestBody RegisterRequest registerRequest) {
            logger.info("Creating user: {}", registerRequest.username());
            return ResponseEntity.ok(userService.createUser(registerRequest));
        }

        @GetMapping("/{userId}")
        public ResponseEntity<UserResponse> getUserById(@PathVariable("userId") Long userId) {
            logger.info("getUserById");
            return ResponseEntity.ok(userService.getUserById(userId));
        }

        @GetMapping
        public ResponseEntity<Page<UserResponse>> getAllUsers(Pageable pageable) {
            logger.info("getAllUsers");
            Page<UserResponse> userResponsePage = userService.getAllUsers(pageable);
            return ResponseEntity.ok(userService.getAllUsers(pageable));
        }

        @PatchMapping("/{userId}/block")
        public ResponseEntity<Void> blockUser(@PathVariable Long userId) {
            logger.info("Block user with: {}", userId);
            userService.blockUser(userId);
            return ResponseEntity.noContent().build();
        }

        @PatchMapping("/{userId}/activate")
        public ResponseEntity<Void> activateUser(
                @PathVariable Long userId
        ){
            logger.info("Activate user");
            userService.activateUser(userId);
            return ResponseEntity.noContent().build();
        }

        @DeleteMapping("/{userId}")
        public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
            logger.info("Delete user: {}", userId);
            userService.deleteUser(userId);
            return ResponseEntity.noContent().build();
        }
    }
