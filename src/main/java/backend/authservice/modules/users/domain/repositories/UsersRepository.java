package backend.authservice.modules.users.domain.repositories;

import backend.authservice.modules.users.domain.entities.User;
import backend.authservice.shared.types.IPaginationProps;
import backend.authservice.shared.types.Pagination;

public interface UsersRepository {
    User getUserByUnique(String unique);

    Pagination<User> getUsers(IPaginationProps props);

    void toggleUser(String userId);

    void updateUser(User data, String userId);
}