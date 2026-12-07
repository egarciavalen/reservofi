package com.uoc.reservofi.usuario.business.mapper;

import com.uoc.reservofi.usuario.business.dto.RestUsuarioRolDTO;
import com.uoc.reservofi.usuario.business.dto.UsuarioRolDTO;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RestUsuarioRolMapper {

	@Named("rolDTOArestRolDTO")
	@BeanMapping(ignoreByDefault = true)
	@Mapping(source = "id", target = "id")
	@Mapping(source = "nombre", target = "nombre")
	RestUsuarioRolDTO rolDTOArestRolDTO(UsuarioRolDTO dto);

	@Named("rolDTOArestRolDTOList")
	@IterableMapping(qualifiedByName = "rolDTOArestRolDTO")
	List<RestUsuarioRolDTO> rolDTOArestRolDTOList(List<UsuarioRolDTO> entidadList);

	@Named("restRolDTOArolDTO")
	@BeanMapping(ignoreByDefault = true)
	@Mapping(source = "id", target = "id")
	@Mapping(source = "nombre", target = "nombre")
	UsuarioRolDTO restRolDTOArolDTO(RestUsuarioRolDTO dto);

	@Named("restRolDTOArolDTOList")
	@IterableMapping(qualifiedByName = "restRolDTOArolDTO")
	List<UsuarioRolDTO> restRolDTOArolDTOList(List<RestUsuarioRolDTO> entidadList);

}