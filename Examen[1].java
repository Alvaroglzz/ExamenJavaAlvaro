package examen;

import java.util.Scanner;

public class Examen {
    
    // Objeto Scanner para leer entrada del usuario
    static Scanner scanner = new Scanner(System.in);
    
    // Función para validar que el usuario ingrese un número positivo (mayor que 0)
    static double validarNumero(String mensaje) {
        while (true) {
            try { // Esta función try - catch sirve para almacenar errores por si el usuario es tan imbecil que introduce un valor inválido (como palabras o número negativos o superiores al 5).
                System.out.print(mensaje); 
                double valor = scanner.nextDouble();
                if (valor <= 0) { // Si el valor es menor o igual a 0, el programa fallará y se le indicara al usuario que introducza un valor válido.
                    System.out.println("Error: Debe ser un numero positivo ameba (no vale el 0)"); // Salida por consola del error
                    continue;
                }
                return valor; // Si el usuario ha introducido un valor correcto, se le devuelve ese valor (1-5). 
            } catch (Exception error) { // En el caso de qeue el usuario introduce algo no válido (como una palabra o un número que no este entre el 1 y el 5). 
                System.out.println("Error: Ingresa un numero valido idiota (no vale el 0)"); // En el caso que el usuario sea idiota e introduzca un número negativo, el programa le avisará de que tiene que poner un número válido
                scanner.nextLine(); // Limpia valores incorrectos (como números invalidos o palabras/letras inválidas).
            }
        }
    }
    
    // Función principal
    public static void main(String[] args) {
        while (true) {
            // Menú principal
            System.out.println("=".repeat(25)); // Esto es estético, para que al desplegarse el menú, el título aparezca entre "="
            System.out.println("CALCULADORA DE VOLUMENES");
            System.out.println("=".repeat(25)); // Estético
            System.out.println("1. Cubo");
            System.out.println("2. Cilindro");
            System.out.println("3. Esfera");
            System.out.println("4. Prisma rectangular");
            System.out.println("5. Salir");
            System.out.println("6. ???????");
            System.out.println("=".repeat(25)); // Estético
            
            // Pedimos que el usuario seleccione una opción.
            System.out.print("Selecciona una opcion (1-6): ");
            String opcion = scanner.next();
            
            // Según la opción que escoja el usuario, el scanner entrará en una opción u otra.
            switch (opcion) {
                case "1":
                    // Operación para calcular volumen del cubo
                    System.out.println("== CUBO ==");
                    double lado = validarNumero("Ingresa el lado: "); // Pedimos al usuario que introduzca el lado del cubo
                    double volumen = lado * lado * lado; // Formula cubo (se usa double para que el usuario tenga la posibilidad de introducir número decimales).
                    System.out.println("Volumen: " + volumen); // Resultado
                    break;
                    
                case "2":
                    // Función para calcular volumen del cilindro
                    System.out.println("== CILINDRO ==");
                    double radio = validarNumero("Ingresa el radio: "); // Pedimos al usuario que introduzca el radio del cilindro
                    double altura = validarNumero("Ingresa la altura: "); // Pedimos al usuario que introduzca la altura del cilindro
                    double volumen2 = Math.PI * radio * radio * altura; // Formula cilindro (se usa double para que el usuario tenga la posibilidad de introducir número decimales).
                    System.out.println("Volumen: " + volumen2); // Resultado
                    break;
                    
                case "3":
                    // Función para calcular volumen de la esfera
                    System.out.println("== ESFERA ==");
                    double radio2 = validarNumero("Ingresa el radio: "); // Pedimos al usuario que introduzca el radio de la esfera
                    double volumen3 = (4.0 / 3.0) * Math.PI * radio2 * radio2 * radio2; // Formula esfera (se usa double para que el usuario tenga la posibilidad de introducir número decimales).
                    System.out.println("Volumen: " + volumen3); // Resultado
                    break;
                    
                case "4":
                    // Función para calcular volumen del prisma rectangular
                    System.out.println("== PRISMA RECTANGULAR ==");
                    double largo = validarNumero("Ingresa la longitud: "); // Pedimos al usuario que introduzca el largo del prisma
                    double ancho = validarNumero("Ingresa el ancho: "); // Pedimos al usuario que introduzca el ancho del prisma
                    double altura2 = validarNumero("Ingresa la altura: "); // Pedimos al usuario que introduzca la altura del prisma
                    double volumen4 = largo * ancho * altura2; // Formula prisma (se usa double para que el usuario tenga la posibilidad de introducir número decimales).
                    System.out.println("Volumen: " + volumen4); // Resultado
                    break;
                    
                case "5":
                    System.out.println("Hasta luego, espero que te haya gustado");
                    scanner.close();
                    return;
                    
                case "6":
                    System.out.println("Aqui no hay nada subnormal jajajaj");
                break;
                    
                default:
                    System.out.println("Opcion invalida. Intentalo de nuevo."); // Aquí le estoy diciendo al programa que si el número no está entre el 1 y 5, le diga al usuario que la opción no es válida
            }
        }
    }
}

// Hecho por Álvaro González de Paz ;)