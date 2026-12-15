package org.example.dao;

import java.util.List;

public interface IDao<T> {
    void create(T obj);
    T findById(Long id);
    List<T> findAll();
}
