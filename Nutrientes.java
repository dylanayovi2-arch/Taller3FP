import java.util.Scanner;

public class Nutrientes {

    static Scanner sc = new Scanner(System.in);

    static void mostrarResultado(double proteina, double grasa, double carbohidrato, double caloria) {

        System.out.println("RESUMEN ");
        System.out.println("Proteínas: " + proteina + " g");
        System.out.println("Grasas: " + grasa + " g");
        System.out.println("Carbohidratos: " + carbohidrato + " g");
        System.out.println("Calorías: " + caloria + " g");

        if (proteina >= 20 && grasa <= 30 && carbohidrato <= 80) {
            System.out.println("\nValor nutricional: ACEPTABLE");
        } else {
            System.out.println("\nValor nutricional: NO ACEPTABLE");
        }
    }

    public static void main(String[] args) {

        int n;

        System.out.println("SISTEMA DE NUTRIENTES");
        System.out.print("¿Cuántos ingredientes desea ingresar?: ");
        n = sc.nextInt();
        sc.nextLine();

        String[] nombre = new String[n];
        String[] grupo = new String[n];
        double[] gramos = new double[n];

        double proteina = 0;
        double grasa = 0;
        double carbohidrato = 0;
        double caloria = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nIngrediente " + (i + 1));

            System.out.print("Nombre: ");
            nombre[i] = sc.nextLine();

            System.out.print("Gramos: ");
            gramos[i] = sc.nextDouble();
            sc.nextLine();

            System.out.print("Grupo (caloria, proteina, grasa, carbohidrato): ");
            grupo[i] = sc.nextLine().toLowerCase();

            if (grupo[i].equals("proteina")) {
                proteina += gramos[i];
            } else if (grupo[i].equals("grasa")) {
                grasa += gramos[i];
            } else if (grupo[i].equals("carbohidrato")) {
                carbohidrato += gramos[i];
            } else if (grupo[i].equals("caloria")) {
                caloria += gramos[i];
            }

        }

        mostrarResultado(proteina, grasa, carbohidrato, caloria);

    }

}