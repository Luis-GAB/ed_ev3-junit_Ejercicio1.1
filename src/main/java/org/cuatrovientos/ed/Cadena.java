package org.cuatrovientos.ed;

public class Cadena {
	
	public int longitud(String cadena) {
		return cadena.length();
	}
	
	
	public int vocales(String cadena) {
		char letras[] = new char[cadena.length()];
				
		letras = cadena.toCharArray();
		
		int numVocales = 0;
		for (int i = 0; i < letras.length - 1; i++) {
			if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' || letras[i] == 'o' || letras[i] == 'u') {
				numVocales = numVocales + 1;
			}
		}

		return numVocales;
	}
	
	
	public String invertir(String cadena) {
		
		char letras[] = new char[cadena.length()];
		
		letras = cadena.toCharArray();
		
		String cadenaInversa = "";
		for (int i = 0; i <= letras.length - 1; i++) {
			cadenaInversa = cadenaInversa + letras[letras.length - 1 - i];
		}

		return cadenaInversa;
	}
	
	
	public int contarLetra(String cadena, char caracter) {
		char letras[] = new char[cadena.length()];
				
		letras = cadena.toCharArray();
		
		int numRepetido = 0;
		for (int i = 0; i < letras.length - 1; i++) {
			if (letras[i] == caracter) {
				numRepetido = numRepetido + 1;
			}
		}

		return numRepetido;
	}

}
