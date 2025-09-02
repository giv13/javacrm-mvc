package ru.giv13.infocrm.user;

import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.giv13.infocrm.validation.Password;
import ru.giv13.infocrm.validation.PasswordConfirmable;
import ru.giv13.infocrm.validation.PasswordConfirmation;
import ru.giv13.infocrm.validation.Unique;

import java.util.Set;

@Getter
@Setter
@PasswordConfirmation(groups = UserRequestDto.SecondGroup.class)
public class UserRequestDto implements PasswordConfirmable {
    @GroupSequence({ UserRequestDto.FirstGroupCreate.class, UserRequestDto.SecondGroup.class, UserRequestDto.ThirdGroup.class })
    public interface create {}
    @GroupSequence({ UserRequestDto.FirstGroupUpdate.class, UserRequestDto.SecondGroup.class, UserRequestDto.ThirdGroup.class })
    public interface update {}

    public interface FirstGroupCreate extends FirstGroupUpdate {}
    public interface FirstGroupUpdate {}
    public interface SecondGroup {}
    public interface ThirdGroup {}

    @Size(max=50, groups = FirstGroupUpdate.class)
    private String name;

    @Size(max=50, groups = FirstGroupUpdate.class)
    private String post;

    @NotBlank(groups = FirstGroupUpdate.class)
    @Email(groups = FirstGroupUpdate.class)
    @Size(max=50, groups = FirstGroupUpdate.class)
    @Unique(repository=UserRepository.class, field="email", groups = ThirdGroup.class)
    private String email;

    @NotBlank(groups = FirstGroupCreate.class)
    @Password(groups = SecondGroup.class)
    private String password;

    @NotBlank(groups = FirstGroupCreate.class)
    private String passwordConfirmation;

    @NotEmpty(groups = FirstGroupUpdate.class)
    private Set<Integer> roles;

    public void encodePassword(PasswordEncoder passwordEncoder) {
        password = password != null && !password.isBlank() ? passwordEncoder.encode(password) : null;
    }
}
