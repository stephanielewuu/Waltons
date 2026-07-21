package za.ac.cput.waltons.service;

import java.util.List;
import java.util.Optional;

public interface IService<T, ID> {
    T create(T entity);
    Optional<T> getByID(ID id);
    List<T> getAll();
    T update (ID id, T entity);
    void delete(ID id);
}
