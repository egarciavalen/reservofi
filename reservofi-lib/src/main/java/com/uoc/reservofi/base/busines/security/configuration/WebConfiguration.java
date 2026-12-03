package com.uoc.reservofi.base.busines.security.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {

	// Para poder obtener las imágenes por URL
	// Sin esto, va a dar un error 500 al intentar recuperarlas

	@Value("${reservofi.images.routes}")
	private String reservofiImageRoute;

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {

		registry
				.addResourceHandler(reservofiImageRoute + "**") // Ubicación de las imágenes
				.addResourceLocations("file:./" + reservofiImageRoute); // Se busca desde el sistema de archivos, en el directorio de trabajo
	}
}