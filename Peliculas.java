import java.util.Scanner;

public class Peliculas {

    static Scanner sc = new Scanner(System.in);

    static void ordenarPeliculas(String[] titulo, int[] anio, String[] genero, int n) {

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                if (anio[j] > anio[j + 1]) {

                    int auxAnio = anio[j];
                    anio[j] = anio[j + 1];
                    anio[j + 1] = auxAnio;

                    String auxTitulo = titulo[j];
                    titulo[j] = titulo[j + 1];
                    titulo[j + 1] = auxTitulo;

                    String auxGenero = genero[j];
                    genero[j] = genero[j + 1];
                    genero[j + 1] = auxGenero;

                }
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("ORDENAR PELÍCULAS");

        System.out.print("¿Cuántas películas desea ingresar?: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] titulo = new String[n];
        int[] anio = new int[n];
        String[] genero = new String[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nPelícula " + (i + 1));

            System.out.print("Título: ");
            titulo[i] = sc.nextLine();

            System.out.print("Año de lanzamiento: ");
            anio[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Género: ");
            genero[i] = sc.nextLine();

        }

        ordenarPeliculas(titulo, anio, genero, n);

        System.out.println("PELÍCULAS ORDENADAS");

        for (int i = 0; i < n; i++) {
            System.out.println(anio[i] + " - " + titulo[i] + " - " + genero[i]);
        }

    }

}