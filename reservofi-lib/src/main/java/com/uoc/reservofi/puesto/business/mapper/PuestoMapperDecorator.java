package com.uoc.reservofi.puesto.business.mapper;

import com.uoc.reservofi.puesto.business.dto.PuestoDTO;
import com.uoc.reservofi.puesto.business.model.Puesto;
import com.uoc.reservofi.reserva.business.dto.ReservaDTO;
import com.uoc.reservofi.reserva.business.service.GestionReservaService;
import com.uoc.reservofi.sala.business.model.Sala;
import com.uoc.reservofi.sala.business.service.base.BaseSalaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public abstract class PuestoMapperDecorator implements PuestoMapper {

	// Uso de @Autowired por problemas con el constructor por defecto

	@Autowired
	private PuestoMapper mapper;

	// Servicios de entidades asociadas
	@Autowired
	private BaseSalaService baseSalaService;

	// Servicios de entidades asociadas
	@Autowired
	private GestionReservaService gestionReservaService;

	@Override
	public Puesto DTOAentidad(PuestoDTO dto) {
		return this.gestionLogicaAdicionalEntidad(dto, null);
	}

	@Override
	public Puesto DTOAentidad(PuestoDTO dto, Puesto entidad) {
		return this.gestionLogicaAdicionalEntidad(dto, entidad);
	}

	private Puesto gestionLogicaAdicionalEntidad(PuestoDTO dto, Puesto entidad) {

		Puesto puestoRelacion;

		if (entidad == null) {
			puestoRelacion = mapper.DTOAentidad(dto);
		} else {
			puestoRelacion = mapper.DTOAentidad(dto, entidad);
		}

		// Sala
		if (dto.getIdSala() != null) {
			Sala sala = baseSalaService.findById(dto.getIdSala());
			puestoRelacion.setSala(sala);
		}
		return puestoRelacion;
	}


	@Override
	public PuestoDTO entidadADTO(Puesto puesto) {
		return this.gestionLogicaAdicionalDTO(puesto);
	}

	private PuestoDTO gestionLogicaAdicionalDTO(Puesto puesto) {

		// Mapeo de la información
		PuestoDTO puestoDTO = mapper.entidadADTO(puesto);

		// Se asigna la lista de reservas vigentes
		List<ReservaDTO> reservaVigenteDTOList = this.gestionReservaService.findReservaVigenteByPuestoId(puesto.getId());
		puestoDTO.setReservaVigenteDTOList(reservaVigenteDTOList);
		return puestoDTO;
	}

	@Override
	public List<PuestoDTO> entidadADTOList(List<Puesto> entidadList) {
		List<PuestoDTO> puestoDTOList = new ArrayList<>();
		for (Puesto puesto : entidadList) {
			puestoDTOList.add(this.entidadADTO(puesto));
		}
		return puestoDTOList;
	}

}
