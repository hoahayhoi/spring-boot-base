package com.app.forever_learn.domain.model.auth;

import com.app.forever_learn.domain.enums.RoleType;
import com.app.forever_learn.domain.valueobject.RoleId;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoleType name;

    @Transient
    public RoleId getRoleId() {
        return new RoleId(name);
    }

    public Role(RoleType roleType) {
        this.id = new RoleId(roleType).getValue();
        this.name = roleType;
    }
}
