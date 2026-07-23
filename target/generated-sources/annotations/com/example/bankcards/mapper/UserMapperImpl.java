package com.example.bankcards.mapper;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.dto.UserResponse;
import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.UserEntity;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-23T16:09:47+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.20 (Microsoft)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserEntity toEntity(RegisterRequest request) {
        if ( request == null ) {
            return null;
        }

        UserEntity.UserEntityBuilder userEntity = UserEntity.builder();

        userEntity.username( request.username() );
        userEntity.email( request.email() );
        userEntity.password( request.password() );
        userEntity.fullName( request.fullName() );

        userEntity.role( Role.USER );
        userEntity.isActive( true );
        userEntity.createdAt( java.time.LocalDateTime.now() );
        userEntity.updatedAt( java.time.LocalDateTime.now() );

        return userEntity.build();
    }

    @Override
    public UserResponse toDto(UserEntity user) {
        if ( user == null ) {
            return null;
        }

        String username = null;
        String email = null;
        String fullName = null;
        Role role = null;
        boolean isActive = false;
        LocalDateTime createdAt = null;

        username = user.getUsername();
        email = user.getEmail();
        fullName = user.getFullName();
        role = user.getRole();
        if ( user.getIsActive() != null ) {
            isActive = user.getIsActive();
        }
        createdAt = user.getCreatedAt();

        Long userId = null;

        UserResponse userResponse = new UserResponse( userId, username, email, fullName, role, isActive, createdAt );

        return userResponse;
    }
}
