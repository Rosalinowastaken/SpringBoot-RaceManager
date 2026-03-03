package com.example.demo.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modelos.PuntoControl;

@Repository
public interface PuntoControlRepostorio extends CrudRepository<PuntoControl, Float> {

}
