package com.krakeDev.Taller.Exepciones;

import java.io.FileWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuardarContacto {

	private static final Logger log = LogManager.getLogger(GuardarContacto.class);

	public static void guardarContacto(String nombre, String apellido, String telefono) {

		FileWriter escritor = null;

		try {

			escritor = new FileWriter("contactos.txt", true);

			escritor.write("Nombre: " + nombre + "\n");
			escritor.write("Apellido: " + apellido + "\n");
			escritor.write("Telefono: " + telefono + "\n");

			log.info("Contacto guardado correctamente");

		} catch (IOException e) {

			log.error("Error al guardar contacto", e);

		} finally {

			try {

				if (escritor != null) {
					escritor.close();
				}

			} catch (IOException e) {

				log.error("Error al cerrar archivo", e);
			}
		}
	}
}