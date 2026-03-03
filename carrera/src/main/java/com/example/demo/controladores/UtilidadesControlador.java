package com.example.demo.controladores;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CarreraConPCDTO;
import com.example.demo.dtos.CarreraCorredorCompletoDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.dtos.PuntoControlDTO;
import com.example.demo.errores.RollBackException;
import com.example.demo.servicios.ICarreraCorredorServicio;
import com.example.demo.servicios.ICarreraServicio;
import com.example.demo.servicios.ICorredorServicio;
import com.example.demo.utilidades.DtoConverter;

@RestController
@RequestMapping("/carreras/utilidades")
public class UtilidadesControlador {
	
	@Autowired ICorredorServicio corredorServicio;
	@Autowired ICarreraServicio carreraServicio;
	@Autowired ICarreraCorredorServicio carreraCorredorServicio;
	
	@Autowired DtoConverter dtoConverter;

	
private static boolean datosCargados = false;
	
	@GetMapping ("/cargardatos")
	public ResponseEntity<String> cargarDatos ()
	{
		ResponseEntity<String> response;
		CorredorDTO c1,c2;
		CarreraConPCDTO ca1, ca2;
		CarreraCorredorCompletoDTO ccc1, ccc2,ccc3,ccc4;
		String mensaje = "datos cargados correctamente";

		
		if (!datosCargados)
		{
			datosCargados = true;
			
			c1 = CorredorDTO.builder().dni("001").nombre("c1").sexo(true).build();
			c2 = CorredorDTO.builder().dni("002").nombre("c2").sexo(false).build();
			
			// No hace falta lo inserta al inscribirse la primera vez
			// Lo hace el servicio de CarreraCorredor al insertar
			//corredorServicio.insertar(c1);
			//corredorServicio.insertar(c2);
			
			ca1 = CarreraConPCDTO.builder().
					nombre("ca1").
					cupo(10).
					fecha(LocalDate.now().minusYears(1)).
					pc(PuntoControlDTO.builder().juez("j1").km(1f).build()).
					pc(PuntoControlDTO.builder().juez("j2").km(5f).build()).
					build();
			
			ca2 = CarreraConPCDTO.builder().
					nombre("ca2").
					cupo(20).
					fecha(LocalDate.now()).
					pc(PuntoControlDTO.builder().juez("j3").km(2f).build()).
					pc(PuntoControlDTO.builder().juez("j4").km(15f).build()).
					build();
			
			carreraServicio.insertar(ca1);
			carreraServicio.insertar(ca2);
			
			System.out.println("listado de carreras creadas");
			carreraServicio.findAll().forEach(System.out::println);
			
			ccc1 = CarreraCorredorCompletoDTO.builder().
							corredor(c1).
							carreraNombre(ca1.getNombre()).
							build();
			ccc2 = CarreraCorredorCompletoDTO.builder().
					corredor(c1).
					carreraNombre(ca2.getNombre()).
					build();
			ccc3 = CarreraCorredorCompletoDTO.builder().
					corredor(c2).
					carreraNombre(ca1.getNombre()).
					build();
			ccc4 = CarreraCorredorCompletoDTO.builder().
					corredor(c2).
					carreraNombre(ca2.getNombre()).
					build();
			
			
			try { 
				corredorServicio.registrarCorredor(ccc1);
				corredorServicio.registrarCorredor(ccc2);
				corredorServicio.registrarCorredor(ccc3);
				corredorServicio.registrarCorredor(ccc4);
			
			}
			catch (RollBackException ex)
			{
				System.out.println(ex.getMensaje());
				mensaje = ex.getMensaje();
			}
			
			System.out.println("listado de corredores creados");
			corredorServicio.findAll().forEach(System.out::println);
			
			System.out.println("listado de corredores inscritos en carreras");
			carreraCorredorServicio.findAll().forEach(System.out::println);
			

			
			response = new ResponseEntity<>(mensaje,HttpStatus.OK);
		}
		else
			response = new ResponseEntity<>("datos cargados anteriormente",HttpStatus.OK);
		
		return response;
		
	}
	

}