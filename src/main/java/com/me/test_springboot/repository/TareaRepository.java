package com.me.test_springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.me.test_springboot.entity.TareaEntity;
import com.me.test_springboot.entity.enums.EstadoEnum;

@Repository
public interface TareaRepository extends JpaRepository<TareaEntity, Long> {

    List<TareaEntity> findByEstado(EstadoEnum estado);

}
