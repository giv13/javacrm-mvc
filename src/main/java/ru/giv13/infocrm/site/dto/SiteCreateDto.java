package ru.giv13.infocrm.site.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ru.giv13.infocrm.site.SiteRepository;
import ru.giv13.infocrm.system.Unique;

@Getter
@Setter
public class SiteCreateDto {
    @NotBlank
    @Size(max=50)
    @Unique(repository=SiteRepository.class, field="name")
    private String name;

    @NotBlank
    @Size(max=50)
    @Unique(repository=SiteRepository.class, field="link")
    private String link;

    @Size(max=25)
    private String login;

    @Size(max=25)
    private String password;

    private String notes;

    @NotNull
    private boolean isOwn;

    public boolean getIsOwn() {
        return isOwn;
    }

    public void setIsOwn(boolean isOwn) {
        this.isOwn = isOwn;
    }
}
