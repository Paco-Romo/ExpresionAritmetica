import java.util.Scanner;

void main() {
    Scanner input = new Scanner(System.in);
    int opcion;

    while (true) {

        System.out.println(
                "\n====================================\n" +
                        "   EVALUADOR DE EXPRESIONES ARITMETICAS\n" +
                        "====================================\n" +
                        "1.- Evaluar expresion aritmetica\n" +
                        "2.- Salir\n" +
                        "Seleccione una opcion:"
        );

        try {
            opcion = input.nextInt();
            input.nextLine();
        } catch (Exception e) {
            input.nextLine();
            System.out.println("Ingresa un numero valido");
            continue;
        }

        switch (opcion) {

            case 1: {

                System.out.println("\nIngresa una expresion aritmetica:");
                System.out.println("Ejemplo: (3+4)*2");

                String expresion = input.nextLine();

                ExpresionAritmetica operacion =
                        new ExpresionAritmetica(expresion);

                if (!operacion.validarExpresionAritmetica(expresion)) {
                    System.out.println("\nIngresa una expresion aritmetica correctamente");
                    espera();
                    continue;
                }

                try {

                    String postfija = operacion.toPostFija();

                    float resultado =
                            operacion.calcularExpresionAritmetica();

                    System.out.println("\n===== RESULTADOS =====");
                    System.out.println("Expresion infija: " + expresion);
                    System.out.println("Expresion postfija: " + postfija);
                    System.out.println("Resultado: " + resultado);

                } catch (Exception e) {

                    System.out.println("\nError al evaluar la expresion:");
                    System.out.println(e.getMessage());

                }

                espera();
                break;
            }

            case 2: {

                System.out.println("Gracias por utilizar el programa");
                System.out.println("Saliendo...");
                return;

            }

            default: {

                System.out.println("Ingresa una opcion valida");
                break;

            }
        }
    }
}

public static void espera() {

    Scanner input = new Scanner(System.in);

    System.out.println("\nPresione cualquier tecla para continuar");
    input.nextLine();

}
