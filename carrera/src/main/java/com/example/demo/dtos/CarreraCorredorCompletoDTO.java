package com.example.demo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class CarreraCorredorCompletoDTO {

	@NonNull
	
	private CorredorDTO corredor;
	
	private String carreraNombre;
	
	private int tiempo;
	private int dorsal;
}
