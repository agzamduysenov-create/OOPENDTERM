package repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {

    void create(T entity);

    Optional<T> findById(ID id);

    List<T> findAll();

    void update(ID id, T entity);

    void delete(ID id);

    default boolean exists(ID id) {
        return findById(id).isPresent();
    }

    default long count() {
        return findAll().size();
    }
}