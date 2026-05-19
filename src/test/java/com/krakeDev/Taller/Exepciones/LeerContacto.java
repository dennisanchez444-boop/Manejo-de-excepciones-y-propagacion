package com.krakeDev.Taller.Exepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeerContacto {

	private static final Logger log = LogManager.getLogger(LeerContacto.class);

	public static void leerContacto() {

		BufferedReader lector = null;

		try {

			FileReader archivo = new FileReader("contactos.txt");
			lector = new BufferedReader(archivo);

			for (String linea = lector.readLine(); linea != null; linea = lector.readLine()) {

				System.out.println(linea);
			}

			log.info("Archivo leído correctamente");

		} catch (FileNotFoundException e) {

			log.error("Archivo no encontrado", e);

		} catch (IOException e) {

			log.error("Error al leer archivo", e);

		} finally {

			try {

				if (lector != null) {
					lector.close();
				}

			} catch (IOException e) {

				log.error("Error al cerrar BufferedReader", e);
			}
		}
	}
}