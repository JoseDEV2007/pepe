package com.mitocode.service;

import java.util.List;

public interface ICRUD<T, ID> {
    T crear(T t);
    List<T> listar();
    T actualizar(T t);
    void eliminar(ID id);
}
