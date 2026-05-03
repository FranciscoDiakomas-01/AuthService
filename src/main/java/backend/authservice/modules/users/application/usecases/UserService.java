package backend.authservice.modules.users.application.usecases;

import backend.authservice.modules.users.application.dto.UserDto;
import backend.authservice.modules.users.application.exceptions.UserNotFoundError;
import backend.authservice.modules.users.domain.entities.User;
import backend.authservice.modules.users.domain.repositories.UserRepository;
import backend.authservice.shared.types.Pagination;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository UserRepository) {
        this.repository = UserRepository;
    }

    public Pagination<User> get(Pageable pageable) {
        Page<User> page = this.repository.findAll(pageable);
        List<User> users = page.getContent();
        int lastPage = page.getTotalPages() - 1;
        return new Pagination<>(users, pageable.getPageNumber(), pageable.getPageSize(), page.getNumberOfElements(), lastPage);
    }

    public Optional<User> getByEmail(String email) {
        return this.repository.getByEmail(email);
    }

    public Optional<User> getById(String id) {
        return Optional.of(this.repository.getReferenceById(id));
    }

    public User create(UserDto data) {
        final User user = new User();
        user.setEmail(data.email());
        // Encript fisrt || Att
        user.setPassword(data.password());
        user.setName(data.name());
        this.repository.save(user);
        return user;
    }

    @Transactional
    public void update(String id, UserDto data) throws UserNotFoundError {
        final User user = this.repository.findById(id).orElseThrow(() -> new UserNotFoundError(id));
        user.setName(data.name());
        user.setEmail(data.email());
    }

    public void delete(String id) {
        final User user = this.repository.findById(id).orElseThrow(() -> new UserNotFoundError(id));
        this.repository.deleteById(id);
    }
}
