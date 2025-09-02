package ru.giv13.infocrm.site;

import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ru.giv13.infocrm.validation.Unique;

@Getter
@Setter
@GroupSequence({ SiteRequestDto.class, SiteRequestDto.FirstGroup.class, SiteRequestDto.SecondGroup.class })
public class SiteRequestDto {
    public interface FirstGroup {}
    public interface SecondGroup {}

    @NotBlank(groups = FirstGroup.class)
    @Size(max=50, groups = FirstGroup.class)
    @Unique(repository=SiteRepository.class, field="name", groups = SecondGroup.class)
    private String name;

    @NotBlank(groups = FirstGroup.class)
    @Size(max=50, groups = FirstGroup.class)
    @Unique(repository=SiteRepository.class, field="link", groups = SecondGroup.class)
    private String link;

    @Size(max=25, groups = FirstGroup.class)
    private String login;

    @Size(max=25, groups = FirstGroup.class)
    private String password;

    private String notes;

    @NotNull(groups = FirstGroup.class)
    private boolean isOwn;
}
