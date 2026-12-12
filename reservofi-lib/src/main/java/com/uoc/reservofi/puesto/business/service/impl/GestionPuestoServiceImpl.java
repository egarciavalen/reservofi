package com.uoc.reservofi.puesto.business.service.impl;

import com.uoc.reservofi.base.busines.exception.GestionException;
import com.uoc.reservofi.base.busines.service.impl.AbstractGestionEntidadServiceImpl;
import com.uoc.reservofi.puesto.business.dto.PuestoDTO;
import com.uoc.reservofi.puesto.business.mapper.PuestoMapper;
import com.uoc.reservofi.puesto.business.model.Puesto;
import com.uoc.reservofi.puesto.business.service.GestionPuestoService;
import com.uoc.reservofi.puesto.business.service.base.BasePuestoService;
import com.uoc.reservofi.reserva.business.service.GestionReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service(GestionPuestoService.BEAN_NAME)
@RequiredArgsConstructor
@Transactional(rollbackFor = GestionException.class)
public class GestionPuestoServiceImpl extends AbstractGestionEntidadServiceImpl<PuestoDTO> implements GestionPuestoService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GestionPuestoServiceImpl.class);

	private final BasePuestoService basePuestoService;
	private final PuestoMapper puestoMapper;
	private final GestionReservaService gestionReservaService;

	@Override
	public PuestoDTO insert(@Valid PuestoDTO dto) {
		// Validaciones adicionales sobre el puesto
		validatePuesto(dto);

		Puesto entidad = puestoMapper.DTOAentidad(dto);
		entidad = basePuestoService.insert(entidad);
		return puestoMapper.entidadADTO(entidad);
	}

	@Override
	public PuestoDTO update(@Valid PuestoDTO dto) {
		if (dto.getId() == null) {
			LOGGER.error("Ha ocurrido un error al actualizar el puesto en el sistema. Nombre del puesto: {}", dto.getNombre());
			throw new GestionException("No se ha podido procesar la actualización del elemento. Por favor, contacte con el administrador.");
		}

		Puesto entidadBD = basePuestoService.findById(dto.getId());

		if (entidadBD == null) {
			LOGGER.error("Se está intentando actualizar una entidad no existente. Identificador del puesto: {}", dto.getId());
			throw new GestionException("No se ha podido procesar la actualización del elemento. Por favor, contacte con el administrador.");
		}

		// Validaciones adicionales sobre el puesto
		validatePuesto(dto);

		Puesto entidad = puestoMapper.DTOAentidad(dto, entidadBD);
		entidad = basePuestoService.update(entidad);
		return puestoMapper.entidadADTO(entidad);
	}

	@Override
	public void deleteById(Long id) {
		// Previamente a borrar el puesto, hay que borrar las reservas asociadas
		this.gestionReservaService.deleteByPuestoId(id);
		basePuestoService.deleteById(id);
	}

	@Override
	public List<PuestoDTO> findAll() {
		List<Puesto> entidadList = basePuestoService.findAll();
		return puestoMapper.entidadADTOList(entidadList);
	}

	@Override
	public PuestoDTO findById(Long id) {
		Puesto entidad = basePuestoService.findById(id);

		if (entidad == null) {
			return null;
		}

		return puestoMapper.entidadADTO(entidad);
	}

	@Override
	public List<PuestoDTO> findAllById(List<Long> ids) {
		List<Puesto> entidadList = basePuestoService.findAllById(ids);
		return puestoMapper.entidadADTOList(entidadList);
	}

	@Override
	public boolean existsById(Long id) {
		return basePuestoService.existsById(id);
	}

	@Override
	public List<PuestoDTO> findByCreacionUsuario(String usuario) {
		List<Puesto> entidadList = basePuestoService.findByCreacionUsuario(usuario);
		return puestoMapper.entidadADTOList(entidadList);
	}

	@Override
	public List<PuestoDTO> findByActualizacionUsuario(String usuario) {
		List<Puesto> entidadList = basePuestoService.findByActualizacionUsuario(usuario);
		return puestoMapper.entidadADTOList(entidadList);
	}

	@Override
	public void deleteBySalaId(Long idSala) {
		// Se hace de esta forma para facilitar la depuración en caso de ser necesario
		// Si se quisiera ser más óptimo, bastaría con hacer una consulta deleteBySalaId directamente

		List<Puesto> puestoList = basePuestoService.findBySalaId(idSala);

		if (puestoList != null && !puestoList.isEmpty()) {
			for (Puesto puesto : puestoList) {
				// OJO -> se llama al servicio de gestión para poder eliminar las reservas asociadas
				this.deleteById(puesto.id);
			}
			LOGGER.debug("Se han borrado correctamente los puestos para la sala con identificador: {}", idSala);
		} else {
			LOGGER.debug("No se han encontrado puestos para borrar para la sala con identificador: {}", idSala);
		}
	}

	// *** VALIDACIONES ADICIONALES ***

	private void validatePuesto(PuestoDTO dto) {

		// Inclusión de validaciones adicionales para los puestos

		List<Puesto> puestoDTOList = this.basePuestoService.findBySalaId(dto.getIdSala());

		// Validaciones sobre si un puesot coincide sobre otro

		if (puestoDTOList != null && !puestoDTOList.isEmpty()) {
			validatePuestoCoincidentes(dto, puestoDTOList);
		}

	}

	public void validatePuestoCoincidentes(PuestoDTO dto, List<Puesto> puestoDTOList) {

		// Validación de que el puesto que se quiere introducir no coincida en coordenadas
		// con un puesto ya existente en el sistema

		boolean coincidePuesto = false;

		double dtoXInicial = dto.getCoordenadaX().doubleValue();
		double dtoXFinal = dto.getCoordenadaX().doubleValue() + dto.getAncho().doubleValue();
		double dtoYInicial = dto.getCoordenadaY().doubleValue();
		double dtoYFinal = dto.getCoordenadaY().doubleValue() + dto.getAlto().doubleValue();


		for (Puesto puesto : puestoDTOList) {

			// Comprobación previa por si se quiere actualizar un puesto sin cambiar coordenadas
			if (dto.getId() != null && dto.getId().equals(puesto.getId())
					&& dto.getCoordenadaX().doubleValue() == puesto.getCoordenadaX().doubleValue()
					&& dto.getCoordenadaY().doubleValue() == puesto.getCoordenadaY().doubleValue()
					&& dto.getAncho().doubleValue() == puesto.getAncho().doubleValue()
					&& dto.getAlto().doubleValue() == puesto.getAlto().doubleValue()) {
				continue;
			}

			double puestoXInicial = puesto.getCoordenadaX().doubleValue();
			double puestoXFinal = puesto.getCoordenadaX().doubleValue() + puesto.getAncho().doubleValue();
			double puestoYInicial = puesto.getCoordenadaY().doubleValue();
			double puestoYFinal = puesto.getCoordenadaY().doubleValue() + puesto.getAlto().doubleValue();


			// Las coordenadas x e y reflejan la esquina superior izquierda
			// Hay que revisar que las áreas no queden encajadas en algún punto

			// El planteamiento es revisar las intersecciones entre los ejes x e y; si
			// en ambos ejes hay solapamiento entre los puntos iniciales y finales entonces
			// se considera que se está intentando crear un puesto solapado; por ejemplo:
			//  |--------------| <- dto (intercambiable)
			//      |---------------| <- entidad (intercambiable)

			if (isInterseccionEje(dtoXInicial, dtoXFinal, puestoXInicial, puestoXFinal)
					&& isInterseccionEje(dtoYInicial, dtoYFinal, puestoYInicial, puestoYFinal)) {
				coincidePuesto = true;
				break;
			}
		}

		if (coincidePuesto) {
			throw new GestionException("No se puede crear un puesto encima de otro");
		}
	}

	private boolean isInterseccionEje(double dtoInicial, double dtoFinal, double puestoInicial, double puestoFinal) {
		return dtoInicial < puestoFinal && puestoInicial < dtoFinal;
	}
}
