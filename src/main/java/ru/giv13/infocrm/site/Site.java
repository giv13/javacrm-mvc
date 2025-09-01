package ru.giv13.infocrm.site;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;
import ru.giv13.infocrm.system.JsonConvertible;

@Entity
@Data
public class Site implements JsonConvertible {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Integer id;

    @Column(length = 50, nullable = false, unique = true)
    private String name;

    @Column(length = 50, nullable = false, unique = true)
    private String link;

    @Column(length = 25)
    private String login;

    @Column(length = 25)
    private String password;

    @Column(columnDefinition = "text")
    private String notes;

    @Column(nullable = false)
    @ColumnDefault("false")
    private boolean isOwn;
}
