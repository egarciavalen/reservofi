package com.uoc.reservofi.puesto.business.gestion;

import com.uoc.reservofi.base.busines.exception.GestionException;
import com.uoc.reservofi.base.business.AbstractTest;
import com.uoc.reservofi.puesto.business.dto.PuestoDTO;
import com.uoc.reservofi.puesto.business.model.Puesto;
import com.uoc.reservofi.puesto.business.service.GestionPuestoService;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class GestionPuestoServiceTest extends AbstractTest {

	@Autowired
	private GestionPuestoService gestionPuestoService;

	@Test
	void insertTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		PuestoDTO insertado = gestionPuestoService.insert(puestoDTO);
		assertNotNull(insertado);
		assertNotNull(insertado.getId());
		assertEquals("PuestoDTO prueba", insertado.getNombre());
		assertEquals(BigDecimal.valueOf(11.14), insertado.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(22.25), insertado.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(33.36), insertado.getAncho());
		assertEquals(BigDecimal.valueOf(44.47), insertado.getAlto());
		assertEquals(1L, insertado.getIdSala());
		assertEquals("Sala 1", insertado.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", insertado.getRutaImagen());
		// Puesto que se acaba de insertar -> no tiene reservas vigentes asociadas
		assertEquals(0, insertado.getReservaVigenteDTOList().size());
	}

	@Test
	void validateSalaTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Sala nula
		puestoDTO.setIdSala(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.idSala: puesto.sala.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void validateNombreTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Nombre nulo
		puestoDTO.setNombre(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.nombre: puesto.nombre.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Nombre vacío
		puestoDTO.setNombre("");
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.nombre: puesto.nombre.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Nombre tamanio maximo alcanzado
		puestoDTO.setNombre("1234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890a");
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.nombre: puesto.nombre.tamanio.maximo", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void validateCoordenadaXTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Coordenada X nula
		puestoDTO.setCoordenadaX(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.coordenadaX: puesto.coordenadaX.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Coordenada X tamanio maximo
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(1000000));
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.coordenadaX: puesto.coordenadaX.tamanio.maximo", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void validateCoordenadaYTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Coordenada Y nula
		puestoDTO.setCoordenadaY(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.coordenadaY: puesto.coordenadaY.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Coordenada X tamanio maximo
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(1000000));
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.coordenadaY: puesto.coordenadaY.tamanio.maximo", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void validateAnchoTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Ancho nulo
		puestoDTO.setAncho(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.ancho: puesto.ancho.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Ancho tamanio maximo
		puestoDTO.setAncho(BigDecimal.valueOf(1000000));
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.ancho: puesto.ancho.tamanio.maximo", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void validateAltoTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(11.14));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(22.25));
		puestoDTO.setAncho(BigDecimal.valueOf(33.36));
		puestoDTO.setAlto(BigDecimal.valueOf(44.47));
		puestoDTO.setIdSala(1L);

		// Alto nulo
		puestoDTO.setAlto(null);
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.alto: puesto.alto.obligatorio", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}

		// Alto tamanio maximo
		puestoDTO.setAlto(BigDecimal.valueOf(1000000));
		try {
			gestionPuestoService.insert(puestoDTO);
			fail("Se esperaba una ConstraintViolationException");
		} catch (ConstraintViolationException e) {
			assertEquals("insert.entidad.alto: puesto.alto.tamanio.maximo", e.getMessage());

		} catch (Exception e) {
			fail("Se esperaba una ConstraintViolationException");
		}
	}

	@Test
	void updateTest() {
		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setId(1L); // ID existente
		puestoDTO.setNombre("PuestoDTO prueba");
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(13.55));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(23.22));
		puestoDTO.setAncho(BigDecimal.valueOf(11.42));
		puestoDTO.setAlto(BigDecimal.valueOf(21.64));
		puestoDTO.setIdSala(1L);

		PuestoDTO actualizado = gestionPuestoService.update(puestoDTO);
		assertNotNull(actualizado);
		assertEquals(1L, actualizado.getId());
		assertEquals("PuestoDTO prueba", actualizado.getNombre());
		assertEquals(BigDecimal.valueOf(13.55), actualizado.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(23.22), actualizado.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(11.42), actualizado.getAncho());
		assertEquals(BigDecimal.valueOf(21.64), actualizado.getAlto());
		assertEquals(1L, actualizado.getIdSala());
		assertEquals("Sala 1", actualizado.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", actualizado.getRutaImagen());
		assertEquals(1, actualizado.getReservaVigenteDTOList().size()); // Puesto con ID 1 tiene 1 reserva vigente
		assertEquals(2, actualizado.getReservaVigenteDTOList().getFirst().getId());
	}

	@Test
	void deleteByIdTest() {
		try {
			gestionPuestoService.deleteById(3L);
		} catch (Exception e) {
			fail("No se esperaba error");
		}
	}

	@Test
	void deleteByIdWithFKTest() {
		// Registro asociado a la tabla RESERVA, se borraría la FK correspondiente
		try {
			gestionPuestoService.deleteById(1L);
		} catch (DataIntegrityViolationException e) {
			fail("No se esperaba una excepción DataIntegrityViolationException");
		} catch (Exception e) {
			fail("Se esperaba una excepción genérica");
		}
	}

	@Test
	void findByIdTest() {
		PuestoDTO puestoDTO = gestionPuestoService.findById(1L);
		assertNotNull(puestoDTO);
		assertEquals(1, puestoDTO.getId());
		assertEquals("Puesto 1", puestoDTO.getNombre());
		assertEquals(BigDecimal.valueOf(55.55), puestoDTO.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(43.22), puestoDTO.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(31.42), puestoDTO.getAncho());
		assertEquals(BigDecimal.valueOf(11.64), puestoDTO.getAlto());
		assertEquals(1L, puestoDTO.getIdSala());
		assertEquals("Sala 1", puestoDTO.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO.getRutaImagen());
		assertEquals(1, puestoDTO.getReservaVigenteDTOList().size()); // Puesto con ID 1 tiene 1 reserva vigente
		assertEquals(2, puestoDTO.getReservaVigenteDTOList().getFirst().getId());
	}

	@Test
	void findAllTest() {
		List<PuestoDTO> puestosDTO = gestionPuestoService.findAll();
		assertNotNull(puestosDTO);
		assertEquals(3, puestosDTO.size());

		PuestoDTO puestoDTO1 = puestosDTO.getFirst();
		assertEquals(1, puestoDTO1.getId());
		assertEquals("Puesto 1", puestoDTO1.getNombre());
		assertEquals(BigDecimal.valueOf(55.55), puestoDTO1.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(43.22), puestoDTO1.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(31.42), puestoDTO1.getAncho());
		assertEquals(BigDecimal.valueOf(11.64), puestoDTO1.getAlto());
		assertEquals(1L, puestoDTO1.getIdSala());
		assertEquals("Sala 1", puestoDTO1.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO1.getRutaImagen());
		assertEquals(1, puestoDTO1.getReservaVigenteDTOList().size()); // Puesto con ID 1 tiene 1 reserva vigente
		assertEquals(2, puestoDTO1.getReservaVigenteDTOList().getFirst().getId());

		PuestoDTO puestoDTO2 = puestosDTO.get(1);
		assertEquals(2, puestoDTO2.getId());
		assertEquals("Puesto 2", puestoDTO2.getNombre());
		assertEquals(BigDecimal.valueOf(32.12), puestoDTO2.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(87.93), puestoDTO2.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(42.53), puestoDTO2.getAncho());
		assertEquals(BigDecimal.valueOf(22.75), puestoDTO2.getAlto());
		assertEquals(2L, puestoDTO2.getIdSala());
		assertEquals("Sala 2", puestoDTO2.getNombreSala());
		assertEquals("src/main/resources/static/images/img2.png", puestoDTO2.getRutaImagen());
		assertEquals(2, puestoDTO2.getReservaVigenteDTOList().size()); // Puesto con ID 2 tiene 2 reservas vigentes
		assertEquals(3, puestoDTO2.getReservaVigenteDTOList().getFirst().getId());
		assertEquals(4, puestoDTO2.getReservaVigenteDTOList().get(1).getId());

		PuestoDTO puestoDTO3 = puestosDTO.get(2);
		assertEquals(3, puestoDTO3.getId());
		assertEquals("Puesto 3", puestoDTO3.getNombre());
		assertEquals(BigDecimal.valueOf(78.98), puestoDTO3.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(15.32), puestoDTO3.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(53.64), puestoDTO3.getAncho());
		assertEquals(BigDecimal.valueOf(33.86), puestoDTO3.getAlto());
		assertEquals(1L, puestoDTO3.getIdSala());
		assertEquals("Sala 1", puestoDTO3.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO3.getRutaImagen());
		assertEquals(0, puestoDTO3.getReservaVigenteDTOList().size()); // Puesto con ID 3 tiene 0 reservas vigentes
	}

	@Test
	void findAllByIdTest() {
		List<Long> idsList = new ArrayList<>();
		idsList.add(1L);
		idsList.add(2L);

		List<PuestoDTO> puestosDTO = gestionPuestoService.findAllById(idsList);
		assertNotNull(puestosDTO);
		assertEquals(2, puestosDTO.size());

		PuestoDTO puestoDTO1 = puestosDTO.getFirst();
		assertEquals(1, puestoDTO1.getId());
		assertEquals("Puesto 1", puestoDTO1.getNombre());
		assertEquals(BigDecimal.valueOf(55.55), puestoDTO1.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(43.22), puestoDTO1.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(31.42), puestoDTO1.getAncho());
		assertEquals(BigDecimal.valueOf(11.64), puestoDTO1.getAlto());
		assertEquals(1L, puestoDTO1.getIdSala());
		assertEquals("Sala 1", puestoDTO1.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO1.getRutaImagen());
		assertEquals(1, puestoDTO1.getReservaVigenteDTOList().size()); // Puesto con ID 1 tiene 1 reserva vigente
		assertEquals(2, puestoDTO1.getReservaVigenteDTOList().getFirst().getId());

		PuestoDTO puestoDTO2 = puestosDTO.get(1);
		assertEquals(2, puestoDTO2.getId());
		assertEquals("Puesto 2", puestoDTO2.getNombre());
		assertEquals(BigDecimal.valueOf(32.12), puestoDTO2.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(87.93), puestoDTO2.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(42.53), puestoDTO2.getAncho());
		assertEquals(BigDecimal.valueOf(22.75), puestoDTO2.getAlto());
		assertEquals(2L, puestoDTO2.getIdSala());
		assertEquals("Sala 2", puestoDTO2.getNombreSala());
		assertEquals("src/main/resources/static/images/img2.png", puestoDTO2.getRutaImagen());
		assertEquals(2, puestoDTO2.getReservaVigenteDTOList().size()); // Puesto con ID 2 tiene 2 reservas vigentes
		assertEquals(3, puestoDTO2.getReservaVigenteDTOList().getFirst().getId());
		assertEquals(4, puestoDTO2.getReservaVigenteDTOList().get(1).getId());
	}

	@Test
	void existsById() {
		boolean exists = gestionPuestoService.existsById(1L);
		assertTrue(exists);

		boolean notExists = gestionPuestoService.existsById(99L);
		assertFalse(notExists);
	}

	@Test
	void findByCreacionUsuarioTest() {
		List<PuestoDTO> puestosDTO = gestionPuestoService.findByCreacionUsuario("admin");
		assertNotNull(puestosDTO);
		assertEquals(3, puestosDTO.size());

		PuestoDTO puestoDTO1 = puestosDTO.getFirst();
		assertEquals(1, puestoDTO1.getId());
		assertEquals("Puesto 1", puestoDTO1.getNombre());
		assertEquals(BigDecimal.valueOf(55.55), puestoDTO1.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(43.22), puestoDTO1.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(31.42), puestoDTO1.getAncho());
		assertEquals(BigDecimal.valueOf(11.64), puestoDTO1.getAlto());
		assertEquals(1L, puestoDTO1.getIdSala());
		assertEquals("Sala 1", puestoDTO1.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO1.getRutaImagen());
		assertEquals(1, puestoDTO1.getReservaVigenteDTOList().size()); // Puesto con ID 1 tiene 1 reserva vigente
		assertEquals(2, puestoDTO1.getReservaVigenteDTOList().getFirst().getId());

		PuestoDTO puestoDTO2 = puestosDTO.get(1);
		assertEquals(2, puestoDTO2.getId());
		assertEquals("Puesto 2", puestoDTO2.getNombre());
		assertEquals(BigDecimal.valueOf(32.12), puestoDTO2.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(87.93), puestoDTO2.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(42.53), puestoDTO2.getAncho());
		assertEquals(BigDecimal.valueOf(22.75), puestoDTO2.getAlto());
		assertEquals(2L, puestoDTO2.getIdSala());
		assertEquals("Sala 2", puestoDTO2.getNombreSala());
		assertEquals("src/main/resources/static/images/img2.png", puestoDTO2.getRutaImagen());
		assertEquals(2, puestoDTO2.getReservaVigenteDTOList().size()); // Puesto con ID 2 tiene 2 reservas vigentes
		assertEquals(3, puestoDTO2.getReservaVigenteDTOList().getFirst().getId());
		assertEquals(4, puestoDTO2.getReservaVigenteDTOList().get(1).getId());

		PuestoDTO puestoDTO3 = puestosDTO.get(2);
		assertEquals(3, puestoDTO3.getId());
		assertEquals("Puesto 3", puestoDTO3.getNombre());
		assertEquals(BigDecimal.valueOf(78.98), puestoDTO3.getCoordenadaX());
		assertEquals(BigDecimal.valueOf(15.32), puestoDTO3.getCoordenadaY());
		assertEquals(BigDecimal.valueOf(53.64), puestoDTO3.getAncho());
		assertEquals(BigDecimal.valueOf(33.86), puestoDTO3.getAlto());
		assertEquals(1L, puestoDTO3.getIdSala());
		assertEquals("Sala 1", puestoDTO3.getNombreSala());
		assertEquals("src/main/resources/static/images/img1.png", puestoDTO3.getRutaImagen());
		assertEquals(0, puestoDTO3.getReservaVigenteDTOList().size()); // Puesto con ID 3 tiene 0 reservas vigentes
	}

	@Test
	void findByActualizacionUsuarioTest() {
		List<PuestoDTO> puestosDTO = gestionPuestoService.findByActualizacionUsuario("admin_update");
		assertNotNull(puestosDTO);
		assertEquals(1, puestosDTO.size());

		PuestoDTO puestoDTO = puestosDTO.getFirst();
		assertEquals(2, puestoDTO.getId());
		assertEquals("Puesto 2", puestoDTO.getNombre());
		assertEquals(BigDecimal.valueOf(42.53), puestoDTO.getAncho());
		assertEquals(BigDecimal.valueOf(22.75), puestoDTO.getAlto());
		assertEquals(2L, puestoDTO.getIdSala());
		assertEquals("Sala 2", puestoDTO.getNombreSala());
		assertEquals("src/main/resources/static/images/img2.png", puestoDTO.getRutaImagen());
		assertEquals(2, puestoDTO.getReservaVigenteDTOList().size()); // Puesto con ID 2 tiene 2 reservas vigentes
		assertEquals(3, puestoDTO.getReservaVigenteDTOList().getFirst().getId());
		assertEquals(4, puestoDTO.getReservaVigenteDTOList().get(1).getId());
	}

	@Test
	void validatePuestoCoincidentesOKTest() {

		// Hay más campos obligatorios de Puesto y PuestoDTO, pero se omiten para centrarse en la validación

		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));

		Puesto puesto = new Puesto();
		puesto.setCoordenadaX(BigDecimal.valueOf(80.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(80.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		// Los puestos NO tienen intersección en los ejes X/Y
		// dtoInicial < puestoFinal && puestoInicial < dtoFinal

		try {
			gestionPuestoService.validatePuestoCoincidentes(puestoDTO, List.of(puesto));
		} catch (GestionException e) {
			fail("No se esperaba una GestionException");
		} catch (Exception e) {
			fail("No se esperaba una Exception");
		}
	}

	@Test
	void validatePuestoCoincidentesMismoPuestoTest() {

		// Hay más campos obligatorios de Puesto y PuestoDTO, pero se omiten para centrarse en la validación

		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));

		Puesto puesto = new Puesto();
		puesto.setCoordenadaX(BigDecimal.valueOf(80.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(80.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		// Es una actualización de un puesto sin cambiar las coordenadas, no debería saltar excepción
		puestoDTO.setId(99L);
		puesto.setId(99L);

		try {
			gestionPuestoService.validatePuestoCoincidentes(puestoDTO, List.of(puesto));
		} catch (GestionException e) {
			fail("No se esperaba una GestionException");
		} catch (Exception e) {
			fail("No se esperaba una Exception");
		}
	}

	@Test
	void validatePuestoCoincidentesNoYTest() {

		// Hay más campos obligatorios de Puesto y PuestoDTO, pero se omiten para centrarse en la validación

		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));

		Puesto puesto = new Puesto();
		puesto.setCoordenadaX(BigDecimal.valueOf(80.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(80.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		// Los puestos pasan a tener intersección en el eje X, pero NO en el eje Y
		// dtoInicial < puestoFinal && puestoInicial < dtoFinal

		// DTO
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		// Entidad
		puesto.setCoordenadaX(BigDecimal.valueOf(5.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));

		try {
			gestionPuestoService.validatePuestoCoincidentes(puestoDTO, List.of(puesto));
		} catch (GestionException e) {
			fail("No se esperaba una GestionException");
		} catch (Exception e) {
			fail("No se esperaba una Exception");
		}
	}

	@Test
	void validatePuestoCoincidentesNoXTest() {

		// Hay más campos obligatorios de Puesto y PuestoDTO, pero se omiten para centrarse en la validación

		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));

		Puesto puesto = new Puesto();
		puesto.setCoordenadaX(BigDecimal.valueOf(80.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(80.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		// Los puestos pasan a tener intersección en el eje Y, pero NO en el eje X
		// dtoInicial < puestoFinal && puestoInicial < dtoFinal

		// DTO
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));
		// Entidad
		puesto.setCoordenadaY(BigDecimal.valueOf(5.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		try {
			gestionPuestoService.validatePuestoCoincidentes(puestoDTO, List.of(puesto));
		} catch (GestionException e) {
			fail("No se esperaba una GestionException");
		} catch (Exception e) {
			fail("No se esperaba una Exception");
		}
	}

	@Test
	void validatePuestoCoincidentesErrorTest() {

		// Hay más campos obligatorios de Puesto y PuestoDTO, pero se omiten para centrarse en la validación

		PuestoDTO puestoDTO = new PuestoDTO();
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));

		Puesto puesto = new Puesto();
		puesto.setCoordenadaX(BigDecimal.valueOf(80.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(80.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		// Los puestos pasan a tener intersección en el eje X e Y
		// dtoInicial < puestoFinal && puestoInicial < dtoFinal

		// DTO
		puestoDTO.setCoordenadaX(BigDecimal.valueOf(10.00));
		puestoDTO.setAncho(BigDecimal.valueOf(10.00));
		puestoDTO.setCoordenadaY(BigDecimal.valueOf(10.00));
		puestoDTO.setAlto(BigDecimal.valueOf(10.00));
		// Entidad
		puesto.setCoordenadaX(BigDecimal.valueOf(5.00));
		puesto.setAncho(BigDecimal.valueOf(10.00));
		puesto.setCoordenadaY(BigDecimal.valueOf(5.00));
		puesto.setAlto(BigDecimal.valueOf(10.00));

		try {
			gestionPuestoService.validatePuestoCoincidentes(puestoDTO, List.of(puesto));
			fail("Se esperaba una GestionException");
		} catch (GestionException e) {
			assertEquals("No se puede crear un puesto encima de otro", e.getMessage());
		} catch (Exception e) {
			fail("Se esperaba una GestionException");
		}
	}
}
