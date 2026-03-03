package com.example.demo.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.CarreraCorredor;
import com.example.demo.modelos.Corredor;
import com.example.demo.modelos.PuntoControl;
import com.example.demo.repositorios.CarreraCorredorRepositorio;
import com.example.demo.repositorios.PuntoControlRepostorio;
import com.example.demo.utilidades.DtoConverter;

@Service
public class CarreraCorredorSevicioImpl implements ICarreraCorredorServicio {

	@Autowired
	PuntoControlRepostorio pcDAO;
	
	@Autowired CarreraCorredorRepositorio ccDAO;
	
	@Autowired DtoConverter dtoConverter;
	
	@Override
	public CorredorDTO obtenerPrimero(float km) {
	    PuntoControl puntoControl = pcDAO.findById(km)
	        .orElseThrow(() -> new RuntimeException("Punto de control con km " + km + " no encontrado"));

	    Corredor corredorPrimero = puntoControl.getPrimero();
	    
	    if (corredorPrimero == null) {
	        throw new RuntimeException("No hay corredor registrado como primero en el punto de control km " + km);
	    }
	    
	    return dtoConverter.map(corredorPrimero, CorredorDTO.class);
	}

	@Override
	public Iterable<CarreraCorredor> findAll() {
		// TODO Auto-generated method stub
		return ccDAO.findAll();
	}
	
	


}
