package com.example.demo.dtos;

import com.example.demo.modelos.Carrera;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class CarreraCorredorDTO {
	
	@NonNull
	@EqualsAndHashCode.Include
	public String dni;
	
	@NonNull
	@EqualsAndHashCode.Include
	public Carrera carrera;
	
	public int tiempo;
	public int dorsal;
}
