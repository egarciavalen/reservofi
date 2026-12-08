package com.uoc.reservofi.usuario.business.dto;

import com.uoc.reservofi.base.business.dto.RestEntidadGuardadoDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RestUsuarioGuardadoDTO extends RestEntidadGuardadoDTO {

	@NotEmpty(message = "usuario.nombre.obligatorio")
	@Size(max = 100, message = "usuario.nombre.tamanio.maximo")
	private String nombre;

	@NotEmpty(message = "usuario.primerApellido.obligatorio")
	@Size(max = 100, message = "usuario.primerApellido.tamanio.maximo")
	private String primerApellido;

	@NotEmpty(message = "usuario.segundoApellido.obligatorio")
	@Size(max = 100, message = "usuario.segundoApellido.tamanio.maximo")
	private String segundoApellido;

	@Size(max = 255, message = "usuario.contrasenia.tamanio.maximo")
	private String contrasenia;

	@NotEmpty(message = "usuario.correoCorporativo.obligatorio")
	@Size(max = 100, message = "usuario.correoCorporativo.tamanio.maximo")
	private String correoCorporativo;

	@NotNull(message = "usuario.activo.obligatorio")
	private Boolean activo;

	// Los roles asignados al usuario que guardar
	private List<RestUsuarioRolDTO> roles;

	// Campos adicionales en caso de que el usuario quiera actualizar su contraseña
	private String contraseniaNueva;
	private String contraseniaNuevaRepetida;
}
