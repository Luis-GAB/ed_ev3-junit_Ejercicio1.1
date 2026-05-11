package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CadenaTest {
	Cadena palabra;

	@BeforeEach
	void setUp() throws Exception {
		palabra = new Cadena();
	}

	@Test
	void testLongitud() {
		int expected = 4;
		int actual = palabra.longitud("Hola");
		assertEquals(expected, actual);
	}

	@Test
	void testLongitudNull() {
		int expected = 4;
		int actual = palabra.longitud("");
		assertEquals(expected, actual);
	}
	
	@Test
	void testVocales() {
		int expected = 2;
		int actual = palabra.vocales("Hola");
		assertEquals(expected, actual);
	}

	@Test
	void testVocalesNull() {
		int expected = 2;
		int actual = palabra.vocales("");
		assertEquals(expected, actual);
	}
	
	@Test
	void testInvertir() {
		String expected = "aloH";
		String actual = palabra.invertir("Hola");
		assertEquals(expected, actual);
	}

	@Test
	void testInvertirNull() {
		String expected = "aloH";
		String actual = palabra.invertir("");
		assertEquals(expected, actual);
	}

	@Test
	void testContarLetra() {
		int expected = 2;
		int actual = palabra.contarLetra("Buenas tardes", 'a');
		assertEquals(expected, actual);
	}

	@Test
	void testContarLetraNull() {
		int expected = 2;
		int actual = palabra.contarLetra("", ' ');
		assertEquals(expected, actual);
	}

}
