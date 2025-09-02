package ru.giv13.infocrm.user;

import lombok.RequiredArgsConstructor;
import org.hibernate.ObjectNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь " + email + " не найден"));
    }

    @Transactional(readOnly = true)
    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User create(UserRequestDto userRequestDto) {
        userRequestDto.encodePassword(passwordEncoder);
        User user = mapper.map(userRequestDto, User.class);
        user.setRoles(new HashSet<>(roleRepository.findAllById(userRequestDto.getRoles())));
        return userRepository.save(user);
    }

    public User update(Integer id, UserRequestDto userRequestDto) {
        User user = userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException(id, "User"));
        user.setRoles(null);
        userRequestDto.encodePassword(passwordEncoder);
        mapper.map(userRequestDto, user);
        user.setRoles(new HashSet<>(roleRepository.findAllById(userRequestDto.getRoles())));
        return userRepository.save(user);
    }

    public User delete(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException(id, "User"));
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof User && ((User) principal).getId().equals(user.getId())) {
            throw new IllegalArgumentException("Вы не можете удалить самого себя");
        }
        userRepository.deleteById(user.getId());
        return user;
    }
}
