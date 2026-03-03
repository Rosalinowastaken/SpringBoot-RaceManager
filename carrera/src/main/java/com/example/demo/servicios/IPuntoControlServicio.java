package com.example.demo.servicios;

import java.util.Optional;

import com.example.demo.dtos.PuntoControlDTO;
import com.example.demo.modelos.PuntoControl;

public interface IPuntoControlServicio {
    boolean crearPC(PuntoControlDTO pcDTO);  
    Optional<PuntoControlDTO> obtenerPorKm(Float km);  
}
