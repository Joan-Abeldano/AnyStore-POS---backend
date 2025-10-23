package com.joan.AnyStore.POS_backend.mappers;

import java.util.List;

public interface BaseMapper<D, R, E> {
    E toEntity(R dto);
    D toDto(E entity);
    List<D> toDtos(List<E> entities);
    void updateEntity(R request, E entity);
}
