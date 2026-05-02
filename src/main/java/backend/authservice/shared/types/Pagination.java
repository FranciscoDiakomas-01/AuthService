package backend.authservice.shared.types;

import java.util.List;

public record Pagination<T>(
        List<T> data,
        int page,
        int limit,
        long total,
        long latPage
) {
}

