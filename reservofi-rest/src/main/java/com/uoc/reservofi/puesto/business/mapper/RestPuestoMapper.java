package com.uoc.reservofi.puesto.business.mapper;

import com.uoc.reservofi.puesto.business.dto.PuestoDTO;
import com.uoc.reservofi.puesto.business.dto.RestPuestoConsultaDTO;
import com.uoc.reservofi.puesto.business.dto.RestPuestoGuardadoDTO;
import com.uoc.reservofi.reserva.business.mapper.RestReservaMapper;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = RestReservaMapper.class) // componentModel para inyección de dependencias
public interface RestPuestoMapper {

	@Named("restDTOADTO")
	@BeanMapping(ignoreByDefault = true)
	@Mapping(source = "id", target = "id")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "coordenadaX", target = "coordenadaX")
	@Mapping(source = "coordenadaY", target = "coordenadaY")
	@Mapping(source = "ancho", target = "ancho")
	@Mapping(source = "alto", target = "alto")
	@Mapping(source = "idSala", target = "idSala")
	PuestoDTO restDTOADTO(RestPuestoGuardadoDTO restDTO);

	@Named("DTOArestDTO")
	@BeanMapping(ignoreByDefault = true)
	@Mapping(source = "id", target = "id")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "coordenadaX", target = "coordenadaX")
	@Mapping(source = "coordenadaY", target = "coordenadaY")
	@Mapping(source = "ancho", target = "ancho")
	@Mapping(source = "alto", target = "alto")
	@Mapping(source = "idSala", target = "idSala")
	@Mapping(source = "nombreSala", target = "nombreSala")
	@Mapping(source = "rutaImagen", target = "rutaImagen")
	@Mapping(source = "reservaVigenteDTOList", target = "reservaConsultaDTOList", qualifiedByName = "reservaDTOArestDTOList")
	RestPuestoConsultaDTO DTOArestDTO(PuestoDTO dto);

	@IterableMapping(qualifiedByName = "DTOArestDTO")
	List<RestPuestoConsultaDTO> DTOArestDTOList(List<PuestoDTO> entidadList);
}