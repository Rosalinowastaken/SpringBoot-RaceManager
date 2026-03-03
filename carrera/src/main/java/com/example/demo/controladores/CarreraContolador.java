package com.example.demo.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CarreraCorredorCompletoDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.errores.RollBackException;
import com.example.demo.servicios.ICarreraCorredorServicio;
import com.example.demo.servicios.ICarreraServicio;
import com.example.demo.servicios.ICorredorServicio;

@RestController
@RequestMapping("/carreras/carrera")
public class CarreraContolador {
	
	@Autowired ICorredorServicio corredorServicio;
	@Autowired ICarreraServicio carreraServicio;
	@Autowired ICarreraCorredorServicio ccServicio;
	
	@GetMapping("/mostrarTodo")
	public ResponseEntity<List<CarreraDTO>> obtenerTodasCarreras(){
		return ResponseEntity.ok(carreraServicio.findAllDTO());
	}
	
	@GetMapping("/consultar/{nombre}")
	public ResponseEntity<CarreraDTO> obtenerCarrera(@PathVariable String nombre)
	{
		return ResponseEntity.of(carreraServicio.findRaceByNombre(nombre));
	}
	
	@GetMapping("/consultarCorredores/{nombre}")
	public ResponseEntity<List<CorredorDTO>> obtenerCorredores(@PathVariable String nombre)
	{
		return ResponseEntity.of(carreraServicio.findRaceByNombre(nombre)
				.map(c -> carreraServicio.listarCorredoresPorTIempo()));
	}
	
	@PostMapping("/inscribirCorredor")
	public ResponseEntity<Integer> inscribirCorredor(@RequestBody CarreraCorredorCompletoDTO cccDTO)
	{
		HttpStatus status = HttpStatus.BAD_REQUEST;
		int dorsal = 0;
		
		try {
			dorsal = corredorServicio.registrarCorredor(cccDTO);
			if(dorsal > 0)
				status = HttpStatus.CREATED;
		}catch(RollBackException ex) {
			System.out.println(ex.getMensaje());
		}
		return new ResponseEntity<>(dorsal, status);
	}
	
	@GetMapping ("/consultarCarrerasDisponibles/{dni}")
	public ResponseEntity<List<CarreraDTO>> carrerasDisponiblesPorCorredor (@PathVariable String dni)
	{
			
		return ResponseEntity.ok(carreraServicio.carrerasDisponiblesPorCorredor(dni));
	}
	
	
	
	
	
	

}
