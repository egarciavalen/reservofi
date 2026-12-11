package com.uoc.reservofi.puesto.business.service;

import com.uoc.reservofi.base.busines.service.GestionEntidadService;
import com.uoc.reservofi.puesto.business.dto.PuestoDTO;
import com.uoc.reservofi.puesto.business.model.Puesto;

import java.util.List;

public interface GestionPuestoService extends GestionEntidadService<PuestoDTO> {

	String BEAN_NAME = "gestionPuestoService";

	void deleteBySalaId(Long idSala);

	// Validación pública para su revisión por pruebas unitarias
	void validatePuestoCoincidentes(PuestoDTO dto, List<Puesto> puestoDTOList);
}
