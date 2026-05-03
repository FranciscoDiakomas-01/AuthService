package backend.authservice.modules.users.application.exceptions;

public class UserNotFoundError extends RuntimeException {

    public UserNotFoundError(String data) {
        super("Usuário não encontrado" + data);
    }
}
