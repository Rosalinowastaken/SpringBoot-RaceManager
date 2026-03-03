package com.example.demo.servicios;

import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.CarreraCorredor;
import com.example.demo.modelos.Corredor;
import com.example.demo.modelos.PuntoControl;

public interface ICarreraCorredorServicio {
	

	CorredorDTO obtenerPrimero(float km);

	Iterable<CarreraCorredor> findAll();
	

}
