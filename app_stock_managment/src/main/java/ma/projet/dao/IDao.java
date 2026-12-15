package ma.projet.dao;

import java.util.List;

public interface IDao<T> {
    void create(T obj);
    T findById(int id);
    List<T> findAll();
}
