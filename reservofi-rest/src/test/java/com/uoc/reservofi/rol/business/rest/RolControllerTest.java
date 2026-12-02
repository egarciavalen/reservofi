package com.uoc.reservofi.rol.business.rest;

import com.uoc.reservofi.base.business.controller.RestExceptionHandler;
import com.uoc.reservofi.rol.business.controller.RolController;
import com.uoc.reservofi.rol.business.mapper.RestRolMapperImpl;
import com.uoc.reservofi.rol.business.service.impl.RestRolServiceImpl;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;

// Anotación de springboot para las pruebas con controladores (autoconfiguración de MVC y ejecución más rápida)
@WebMvcTest()
// Indica la configuración a levantar en la ejecución de la prueba
@ContextConfiguration(classes = {RolController.class, RestRolMapperImpl.class, RestRolServiceImpl.class, RestExceptionHandler.class})
public class RolControllerTest {

	// Los roles por ahora no requieren ningún endpoint propio

}
