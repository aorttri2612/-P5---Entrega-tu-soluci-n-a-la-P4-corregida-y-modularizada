package tema2_debug;

import java.util.Scanner;

public class MediaNotas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double suma = 0;

		System.out.print("Introduce el número de alumnos: ");
		int numAlumnos = sc.nextInt();

		// 🔁 Bucle que recorre exactamente numAlumnos alumnos
		for (int contador = 1; contador <= numAlumnos; contador++) {
			double nota;

			// ⚠️ Validación: repetir mientras la nota no sea válida
			do {
				System.out.print("Introduce la nota del alumno " + contador + ": ");
				nota = sc.nextDouble();

				if (nota < 0 || nota > 10) {
					System.out.println("Error: la nota debe estar entre 0 y 10. Intenta de nuevo.");
				}

			} while (nota < 0 || nota > 10); // se repite hasta que la nota sea válida

			// ✅ Añadimos la nota válida a la suma
			suma = suma + nota;
		}

		// 📊 Calcular la media correctamente
		double media = suma / numAlumnos;
		System.out.println("La media del grupo es: " + media);

		sc.close();
	}
}