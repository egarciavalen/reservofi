package com.uoc.reservofi.rol.business.service.impl;

import com.uoc.reservofi.base.business.service.impl.AbstractRestEntidadServiceImpl;
import com.uoc.reservofi.rol.business.dto.RestRolConsultaDTO;
import com.uoc.reservofi.rol.business.dto.RestRolGuardadoDTO;
import com.uoc.reservofi.rol.business.service.RestRolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service(RestRolService.BEAN_NAME)
@RequiredArgsConstructor
public class RestRolServiceImpl extends AbstractRestEntidadServiceImpl<RestRolConsultaDTO, RestRolGuardadoDTO> implements RestRolService {

	// Los roles por ahora no requieren ningún endpoint propio
}
