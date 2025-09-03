package com.app.forever_learn.domain.valueobject;

import com.app.forever_learn.domain.enums.RoleType;
import lombok.Getter;

import java.util.EnumMap;
import java.util.Map;


@Getter
public class RoleId {

    private static final Map<RoleType, Long> MAPPING = new EnumMap<>(RoleType.class);

    static {
        MAPPING.put(RoleType.ADMIN, 1L);
        MAPPING.put(RoleType.TEACHER, 2L);
        MAPPING.put(RoleType.STUDENT, 3L);
    }

    private final RoleType roleType;
    private final Long value;

    public RoleId(RoleType roleType) {
        if (!MAPPING.containsKey(roleType)) {
            throw new IllegalArgumentException("Invalid RoleType: " + roleType);
        }
        this.roleType = roleType;
        this.value = MAPPING.get(roleType);
    }
}
