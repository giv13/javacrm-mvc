package ru.giv13.infocrm.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    @JsonIgnore
    private ERole name;

    @Column(length = 25)
    @JsonIgnore
    private String displayName;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "role_permission", joinColumns = @JoinColumn(name = "role_id"), inverseJoinColumns = @JoinColumn(name = "permission_id"))
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Set<Permission> permissions;

    @JsonIgnore
    public Set<GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + getName().name()));
        if (permissions != null) {
            authorities.addAll(permissions.stream().map(permission -> new SimpleGrantedAuthority(permission.getName().name())).collect(Collectors.toSet()));
        }
        return authorities;
    }
}
