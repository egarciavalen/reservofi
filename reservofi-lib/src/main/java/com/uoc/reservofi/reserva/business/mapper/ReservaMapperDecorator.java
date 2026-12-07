package com.uoc.reservofi.reserva.business.mapper;

import com.uoc.reservofi.puesto.business.model.Puesto;
import com.uoc.reservofi.puesto.business.service.base.BasePuestoService;
import com.uoc.reservofi.reserva.business.dto.ReservaDTO;
import com.uoc.reservofi.reserva.business.model.Reserva;
import com.uoc.reservofi.usuario.business.model.Usuario;
import com.uoc.reservofi.usuario.business.service.base.BaseUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class ReservaMapperDecorator implements ReservaMapper {

	// Uso de @Autowired por problemas con el constructor por defecto

	@Autowired
	private ReservaMapper mapper;

	// Servicios de entidades asociadas
	@Autowired
	private BaseUsuarioService baseUsuarioService;

	@Autowired
	private BasePuestoService basePuestoService;

	@Override
	public Reserva DTOAentidad(ReservaDTO dto) {
		return this.gestionLogicaAdicionalEntidad(dto, null);
	}

	@Override
	public Reserva DTOAentidad(ReservaDTO dto, Reserva entidad) {
		return this.gestionLogicaAdicionalEntidad(dto, entidad);
	}


	private Reserva gestionLogicaAdicionalEntidad(ReservaDTO dto, Reserva entidad) {

		Reserva reservaRelacion;

		if (entidad == null) {
			reservaRelacion = mapper.DTOAentidad(dto);
		} else {
			reservaRelacion = mapper.DTOAentidad(dto, entidad);
		}

		// Usuario
		if (dto.getIdUsuario() != null) {
			Usuario usuario = baseUsuarioService.findById(dto.getIdUsuario());
			reservaRelacion.setUsuario(usuario);
		}

		// Puesto
		if (dto.getIdPuesto() != null) {
			Puesto puesto = basePuestoService.findById(dto.getIdPuesto());
			reservaRelacion.setPuesto(puesto);
		}
		return reservaRelacion;
	}

	@Override
	public ReservaDTO entidadADTO(Reserva reserva) {
		return this.gestionLogicaAdicionalDTO(reserva);
	}

	private ReservaDTO gestionLogicaAdicionalDTO(Reserva reserva) {

		// Mapeo de la información
		ReservaDTO reservaDTO = mapper.entidadADTO(reserva);

		// Se verifica si la reserva está activa en este momento

		LocalDateTime fechaActual = LocalDateTime.now();

		reservaDTO.setReservaActiva(fechaActual.isBefore(reservaDTO.getFechaFin())
				&& (fechaActual.isAfter(reservaDTO.getFechaInicio()) || fechaActual.isEqual(reservaDTO.getFechaInicio())));

		return reservaDTO;
	}

	@Override
	public List<ReservaDTO> entidadADTOList(List<Reserva> entidadList) {
		List<ReservaDTO> reservaDTOList = new ArrayList<>();
		for (Reserva reserva : entidadList) {
			reservaDTOList.add(this.entidadADTO(reserva));
		}
		return reservaDTOList;
	}

}
