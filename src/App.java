public class App {
    public static void main(String[] args) throws Exception {
        long num = 0;
        boolean correcto = false;
        do {
            num = Integer.parseInt(System.console().readLine("Introduzca un número entero: "));

            if (num <= 0)
                System.out.println("Introduce un numero mayor que 0");
            else
                correcto = true;

        } while (!correcto);
        System.out.print("Dígitos que aparecen en el número: ");
        boolean aparece = false;
        long aux = 0;
        for (int i = 0; i <= 9; i++) {
            aparece = false;
            aux = num;
            while (aux > 0) {
                if (i == aux % 10) {
                    aparece = true;
                }
                aux /= 10;
            }
            if (aparece == true) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.print("Dígitos que no aparecen: ");
        aparece = false;
        aux = 0;
        for (int i = 0; i <= 9; i++) {
            aparece = false;
            aux = num;
            while (aux > 0) {
                if (i == aux % 10) {
                    aparece = true;
                }
                aux /= 10;
            }
            if (aparece == false) {
                System.out.print(i + " ");
            }
        }

    }
}
