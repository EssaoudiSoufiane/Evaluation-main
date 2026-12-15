package ma.projet.dao;

import java.util.List;

public interface IDao<T> {
    void create(T o);
    T findById(Long id);
    List<T> findAll();
    void update(T o);
    void delete(T o);
}
