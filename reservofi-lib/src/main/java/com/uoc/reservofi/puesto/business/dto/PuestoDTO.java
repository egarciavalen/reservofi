package com.uoc.reservofi.puesto.business.dto;

import com.uoc.reservofi.base.busines.dto.GestionEntidadDTO;
import com.uoc.reservofi.reserva.business.dto.ReservaDTO;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class PuestoDTO extends GestionEntidadDTO {

	@NotNull(message = "puesto.sala.obligatorio")
	private Long idSala;

	@NotEmpty(message = "puesto.nombre.obligatorio")
	@Size(max = 100, message = "puesto.nombre.tamanio.maximo")
	private String nombre;

	@NotNull(message = "puesto.coordenadaX.obligatorio")
	@DecimalMax(value = "99999.99", message = "puesto.coordenadaX.tamanio.maximo")
	private BigDecimal coordenadaX;

	@NotNull(message = "puesto.coordenadaY.obligatorio")
	@DecimalMax(value = "99999.99", message = "puesto.coordenadaY.tamanio.maximo")
	private BigDecimal coordenadaY;

	@NotNull(message = "puesto.ancho.obligatorio")
	@DecimalMax(value = "99999.99", message = "puesto.ancho.tamanio.maximo")
	private BigDecimal ancho;

	@NotNull(message = "puesto.alto.obligatorio")
	@DecimalMax(value = "99999.99", message = "puesto.alto.tamanio.maximo")
	private BigDecimal alto;

	// Campos para mostrar en el listado
	private String nombreSala;
	private String rutaImagen;

	// Lista de reservas VIGENTES para el puesto
	private List<ReservaDTO> reservaVigenteDTOList;

}
