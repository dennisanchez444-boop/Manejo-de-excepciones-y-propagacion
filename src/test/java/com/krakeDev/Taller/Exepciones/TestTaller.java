package com.krakeDev.Taller.Exepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestTaller {

	private static final Logger log = LogManager.getLogger(Test.class);

	public static void main(String[] args) {

		String telefono = "0981234567";

		try {

			ValidarContacto.validarTelefono(telefono);

			GuardarContacto.guardarContacto("Dennis", "Sánchez", telefono);

			LeerContacto.leerContacto();

			log.info("Proceso ejecutado correctamente");

		} catch (IllegalArgumentException e) {

			log.error("Telefono invalido", e);
		}
	}
}