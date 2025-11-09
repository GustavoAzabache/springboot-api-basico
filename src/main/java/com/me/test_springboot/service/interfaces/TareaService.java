package com.me.test_springboot.service.interfaces;

import java.util.List;

import com.me.test_springboot.entity.TareaEntity;
import com.me.test_springboot.entity.enums.EstadoEnum;

public interface TareaService {

    List<TareaEntity> findAll();

    TareaEntity findById(Long id);

    TareaEntity create(TareaEntity tareaEntity);

    TareaEntity update(Long id, TareaEntity tareaEntity);

    void delete(Long id);

    List<TareaEntity> filtrarTareas(EstadoEnum estado);

}
