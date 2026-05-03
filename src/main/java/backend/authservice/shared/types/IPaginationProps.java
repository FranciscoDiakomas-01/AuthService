package backend.authservice.shared.types;

public interface IPaginationProps {
    int page = 1;
    int limit = 100;
    String serach = "";

    default int getPage() {
        return page;
    }

    default int getLimit() {
        return limit;
    }
}
