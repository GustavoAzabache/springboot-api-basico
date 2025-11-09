package com.me.test_springboot.service.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.me.test_springboot.entity.TareaEntity;
import com.me.test_springboot.entity.enums.EstadoEnum;
import com.me.test_springboot.exception.TareaNoEncontradaException;
import com.me.test_springboot.repository.TareaRepository;
import com.me.test_springboot.service.interfaces.TareaService;

@Service
public class TareaServiceImpl implements TareaService {

    @Autowired
    private TareaRepository tareaRepository; // inyeccion de dependencias

    @Override
    public List<TareaEntity> findAll() {
        return tareaRepository.findAll();
    }

    @Override
    public TareaEntity findById(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException("La tarea no ha sido encontrada"));
    }

    @Override
    public TareaEntity create(TareaEntity tareaEnviada) {
        return tareaRepository.save(tareaEnviada);
    }

    @Override
    public TareaEntity update(Long id, TareaEntity tareaEnviada) {
        TareaEntity tareaEncontrada = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException("La tarea no ha sido encontrada"));

        tareaEncontrada.setTitulo(tareaEnviada.getTitulo());
        tareaEncontrada.setDescripcion(tareaEnviada.getDescripcion());

        return tareaRepository.save(tareaEncontrada);
    }

    @Override
    public List<TareaEntity> filtrarTareas(EstadoEnum estado) {
        return tareaRepository.findByEstado(estado);
    }

    @Override
    public void delete(Long id) {
        TareaEntity tareaEncontrada = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException("La tarea no ha sido encontrada"));

        tareaRepository.delete(tareaEncontrada);
    }

}
