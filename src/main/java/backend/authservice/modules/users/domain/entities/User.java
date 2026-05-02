package backend.authservice.modules.users.domain.entities;

import backend.authservice.modules.users.domain.objectvalues.UserStatus;
import backend.authservice.shared.types.AuthProviders;

import java.util.ArrayList;
import java.util.List;

public interface User {
    String name = "";
    String email = "";
    boolean is2FAcive = false;
    String password = "";
    List<AuthProviders> authProviders = new ArrayList<>();
    UserStatus status = UserStatus.ACTIVE;
}
