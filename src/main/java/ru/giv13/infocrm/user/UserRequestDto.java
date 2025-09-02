package ru.giv13.infocrm.user;

import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ru.giv13.infocrm.validation.Password;
import ru.giv13.infocrm.validation.PasswordConfirmable;
import ru.giv13.infocrm.validation.PasswordConfirmation;
import ru.giv13.infocrm.validation.Unique;

import java.util.Set;

@Getter
@Setter
@GroupSequence({ UserRequestDto.class, UserRequestDto.FirstGroup.class, UserRequestDto.SecondGroup.class, UserRequestDto.ThirdGroup.class })
@PasswordConfirmation(groups = UserRequestDto.SecondGroup.class)
public class UserRequestDto implements PasswordConfirmable {
    public interface FirstGroup {}
    public interface SecondGroup {}
    public interface ThirdGroup {}

    @Size(max=50, groups = FirstGroup.class)
    private String name;

    @Size(max=50, groups = FirstGroup.class)
    private String post;

    @NotBlank(groups = FirstGroup.class)
    @Email(groups = FirstGroup.class)
    @Size(max=50, groups = FirstGroup.class)
    @Unique(repository=UserRepository.class, field="email", groups = ThirdGroup.class)
    private String email;

    @NotBlank(groups = FirstGroup.class)
    @Password(groups = SecondGroup.class)
    private String password;

    @NotBlank(groups = FirstGroup.class)
    private String passwordConfirmation;

    @NotEmpty(groups = FirstGroup.class)
    private Set<Integer> roles;
}
