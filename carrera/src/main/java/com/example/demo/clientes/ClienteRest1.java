package com.example.demo.clientes;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dtos.CarreraCorredorCompletoDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.errores.RollBackException;

import daw.com.Teclado;

public class ClienteRest1 {
	
	final static String URLBASE = "http://localhost:8080/carreras";
	public static void main(String[] args) {

		cargarDatos();
		int dorsal;
		CorredorDTO corredor = leerCorredor();
		Optional<CarreraDTO> carrera = leerCarrera(corredor);
		
		if(carrera.isPresent()) 
		{
			dorsal = inscribirCorredor(corredor, carrera.get());
			
			System.out.println(corredor.getNombre() + " fue isncirto en ala carrera " + carrera.get().getNombre() + " con el dorsal" + dorsal);
		}else {
			System.out.println("corredor no sicnrito");
		}
		
	}
	
	private static CorredorDTO leerCorredor() {
		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<CorredorDTO> respuesta;
		String URL = URLBASE + "/corredor/consultar/{dni}";
		CorredorDTO corredor;
		
		corredor = CorredorDTO.builder()
					.dni(Teclado.leerString("\ndni"))
					.build();
		
		try {
			respuesta = restTemplate.getForEntity(URL, CorredorDTO.class, corredor.getDni());
			corredor = respuesta.getBody();
		}catch (RestClientException e){
			System.out.println("No se encontro a nin gun corredor con ese dni, creando unbo nuevo..");
			corredor.setNombre(Teclado.leerString("\nNombre?"));
			corredor.setSexo(Teclado.leerString("\nHombre?").equalsIgnoreCase("s"));
		}
		
		return corredor;
		
	}
	
	private static Optional<CarreraDTO> leerCarrera(CorredorDTO corredor){
		Optional<CarreraDTO> carrera;
		CarreraDTO[] carreras;
		String nombre;
		int cual;
		
		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<CarreraDTO[]> respuesta;
		String URL = URLBASE + "/carrera/consultarCarrerasDisponibles/{dni}";

		
		try {
			respuesta = restTemplate.getForEntity(URL, CarreraDTO[].class, corredor.getDni());
			carreras = respuesta.getBody();
			if(carreras.length > 0) 
			{
				do
				{
					Arrays.stream(carreras).map(CarreraDTO::getNombre).forEach(System.out::println);
					nombre = Teclado.leerString("\nElegir una carrera");
					cual = Arrays.asList(carreras).indexOf(new CarreraDTO(nombre));
				}
				while (cual < 0); 
				
					carrera = Optional.of(carreras[cual]);
			}
			else 
			{
				System.out.println("No hay carreras disponibles");
				carrera = Optional.empty();
			}
		}
		catch (RestClientException ex){
			System.out.println("Error obteniendo lsita de carreras");
			carrera = Optional.empty();
		}
		
		return carrera;
		
	}
	
	private static int inscribirCorredor(CorredorDTO corredor , CarreraDTO carrera) {
		RestTemplate restTemplate = new RestTemplate();
		String URL = URLBASE + "/carrera/inscribirCorredor";
		
		Integer dorsal = 0;
		CarreraCorredorCompletoDTO carreraCorredor = CarreraCorredorCompletoDTO.builder()
														.carreraNombre(carrera.getNombre())
														.corredor(corredor)
														.build();
		
		try {
			dorsal = restTemplate.postForObject(URL, carreraCorredor, Integer.class);
		}
		catch (RestClientException ex)
		{
			System.out.println("Error isncribiendo corredor");
		}
		
		return dorsal;
	}
	
	private static void cargarDatos() {
	    RestTemplate restTemplate = new RestTemplate();
	    String url = URLBASE + "/utilidades/cargardatos";

	    try {
	        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
	        System.out.println("Respuesta del servidor: " + response.getBody());
	    } catch (RestClientException e) {
	        System.out.println("Error al cargar los datos iniciales: " + e.getMessage());
	    }
	}

	
	
	

}
