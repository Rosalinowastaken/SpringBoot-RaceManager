package com.example.demo.dtos;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Singular;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class CarreraConPCDTO {
	@NonNull
	@EqualsAndHashCode.Include
	private String nombre;
	private int cupo;
	private LocalDate fecha;
	
	@Singular
	private List<PuntoControlDTO> pcs;

}
