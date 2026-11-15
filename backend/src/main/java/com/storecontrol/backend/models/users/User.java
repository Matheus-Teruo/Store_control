package com.storecontrol.backend.models.users;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.storecontrol.backend.models.enumerate.UserRole;
import com.storecontrol.backend.models.users.request.SignupUserRequest;
import com.storecontrol.backend.models.users.request.UpdateUserRequest;
import com.storecontrol.backend.utils.RandomString;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails{

    @Id @GeneratedValue(generator = "UUID")
    private UUID id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String fullname;

    @Column(name = "user_role", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    @Column(nullable = false)
    private boolean valid;


    public User(SignupUserRequest request, String password) {
        this.username = request.username();
        this.password = password;
        this.fullname = request.fullname();
        this.userRole = UserRole.ROLE_USER;
        this.valid = true;
    }

    public User(String username, String password, String fullname) {
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.userRole = UserRole.ROLE_ADMIN;
        this.valid = true;
    }

    public void update(UpdateUserRequest request, String password, boolean passwordFlag) {
        if (request.username() != null) {
            this.username = request.username();
        }
        if (passwordFlag) {
            this.password = password;
        }
        if (request.fullname() != null) {
            this.fullname = request.fullname();
        }
    }

    public void updatePassword(String newPassword) {
        this.password = newPassword;
    }

    public void updateRole(UserRole userRole) {
        this.userRole = userRole;
    }
    
    public void delete() {
        this.username = this.username + "_deleted_" + RandomString.length3();
        this.fullname = this.fullname + "_deleted_" + RandomString.length3();
        this.valid = false;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of((GrantedAuthority) () -> userRole.name());
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
