import java.util.Scanner;
public class SistemaTrabajadores{
    static final int MAX = 3; 
    static final int COLUMNAS = 4; 
    static String[][] trabajadores = new String[MAX][COLUMNAS];
    static int contador = 0;
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int opcion;

        do{
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    altaTrabajador(sc);
                    break;
                case 2:
                    consultaGeneral();
                    break;
                case 3:
                    consultaPorClave(sc);
                    break;
                case 4:
                    consultaPorNombre(sc);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema... ¡Gracias!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    static void mostrarMenu(){
        System.out.println("\n===== SISTEMA DE GESTIÓN DE TRABAJADORES =====");
        System.out.println("1. Alta de trabajadores");
        System.out.println("2. Consultas generales");
        System.out.println("3. Consultas por clave");
        System.out.println("4. Consultas por nombre");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    static void altaTrabajador(Scanner sc){
        if (contador >= MAX) {
            System.out.println("No se pueden registrar más trabajadores.");
            return;
        }

        System.out.println("\n--- Registro de trabajador #" + (contador + 1) + " ---");
        System.out.print("Nombre: ");
        trabajadores[contador][0] = sc.nextLine();
        System.out.print("Clave (número de empleado): ");
        trabajadores[contador][1] = sc.nextLine();
        System.out.print("Sueldo: ");
        trabajadores[contador][2] = sc.nextLine();
        System.out.print("Horas trabajadas: ");
        trabajadores[contador][3] = sc.nextLine();
        contador++;
        System.out.println("✔ Trabajador registrado correctamente.");
    }

    static void consultaGeneral(){
        if (contador == 0) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }

        System.out.println("\n=== CONSULTA GENERAL DE TRABAJADORES ===");

        for (int i = 0; i < contador; i++) {
            System.out.println("\nTrabajador #" + (i + 1));
            System.out.println("Nombre: " + trabajadores[i][0]);
            System.out.println("Clave: " + trabajadores[i][1]);
            System.out.println("Sueldo: " + trabajadores[i][2]);
            System.out.println("Horas: " + trabajadores[i][3]);
        }
    }

    static void consultaPorClave(Scanner sc){
        System.out.print("Ingrese la clave a buscar: ");
        String claveBuscada = sc.nextLine();

        for (int i = 0; i < contador; i++){
            if (trabajadores[i][1].equals(claveBuscada)){
                System.out.println("\n✔ Trabajador encontrado:");
                System.out.println("Nombre: " + trabajadores[i][0]);
                System.out.println("Clave: " + trabajadores[i][1]);
                System.out.println("Sueldo: " + trabajadores[i][2]);
                System.out.println("Horas: " + trabajadores[i][3]);
                return;
            }
        }

        System.out.println("No existe un trabajador con esa clave.");
    }

    static void consultaPorNombre(Scanner sc){
        System.out.print("Ingrese el nombre a buscar: ");
        String nombreBuscado = sc.nextLine();

        for (int i = 0; i < contador; i++) {
            if (trabajadores[i][0].equalsIgnoreCase(nombreBuscado)){
                System.out.println("\n✔ Trabajador encontrado:");
                System.out.println("Nombre: " + trabajadores[i][0]);
                System.out.println("Clave: " + trabajadores[i][1]);
                System.out.println("Sueldo: " + trabajadores[i][2]);
                System.out.println("Horas: " + trabajadores[i][3]);
                return;
            }
        }
        System.out.println("No existe un trabajador con ese nombre.");
    }

}
