package com.example.demo.controladores;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CorredorDTO;
import com.example.demo.servicios.ICarreraServicio;
import com.example.demo.servicios.ICorredorServicio;

@RestController
@RequestMapping("/carreras/corredor")
public class CorredorControlador {

	@Autowired ICorredorServicio corredorServicio;
	
	@GetMapping("/consultar")
	public ResponseEntity<List<CorredorDTO>> obtenerTodosLosCorredores(){
		
		ResponseEntity<List<CorredorDTO>> respuesta;
		List<CorredorDTO> todos;
		
		todos = corredorServicio.findAllDTO();
		respuesta = new ResponseEntity<>(todos, HttpStatus.OK);
		
		return respuesta;
		
	}
	
	
	@GetMapping("consultar/{dni}")
	public ResponseEntity<CorredorDTO> obtenerCorredor (@PathVariable String dni)
	{
		ResponseEntity<CorredorDTO> respuesta;
		Optional<CorredorDTO> corredor;
		corredor = corredorServicio.findById(dni);
		
		if(corredor.isPresent())
			respuesta = new ResponseEntity<>(corredor.get(), HttpStatus.OK);
		else
			respuesta = new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
		return respuesta;
	}
	
}

