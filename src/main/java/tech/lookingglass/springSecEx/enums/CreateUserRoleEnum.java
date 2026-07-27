package tech.lookingglass.springSecEx.enums;

import java.util.Set;

public enum CreateUserRoleEnum {
    USER(Set.of(Permissions.READ, Permissions.UPDATE)),
    ADMIN(Set.of(Permissions.READ, Permissions.WRITE, Permissions.UPDATE)),
    SUPER_ADMIN(Set.of(Permissions.READ, Permissions.WRITE, Permissions.UPDATE, Permissions.DELETE));

    private final Set<Permissions> permissions;

    CreateUserRoleEnum(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions(){
        return this.permissions;
    }
}
