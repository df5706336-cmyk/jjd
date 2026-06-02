package elsalvador.ues.fia;

import java.util.Scanner;

// Codigo de Laboratorio - Control de Planillas paralelo
public class SistemaPlanillaEstructurado {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.println("=== CONTROL DE PLANILLAS UES ===");
        
        int n = 0;
        while (n <= 0) {
            System.out.print("Ingrese cantidad de empleados: ");
            n = leer.nextInt();
            if (n <= 0) {
                System.out.println("Error: Debe ser mayor a 0.");
            }
        }
        leer.nextLine(); // Limpiar buffer
        
        // Arreglos paralelos
        String[] nombres = new String[n];
        double[] sueldos = new double[n];
        char[] sexos = new char[n];
        
        // Llamada a modulos
        leerPlanilla(nombres, sueldos, sexos, n, leer);
        buscarMenorSueldo(nombres, sueldos, n);
        analizarMasculinos(nombres, sueldos, sexos, n);
    }

    // Modulo para capturar y validar los datos de la planilla
    public static void leerPlanilla(String[] nombres, double[] sueldos, char[] sexos, int n, Scanner leer) {
        System.out.println("\n--- Registro de datos ---");
        
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmpleado #" + (i + 1));
            
            // Validar nombre
            String nom = "";
            while (nom.trim().isEmpty()) {
                System.out.print("Nombre: ");
                nom = leer.nextLine();
                if (nom.trim().isEmpty()) {
                    System.out.println("No puede quedar vacio.");
                }
            }
            nombres[i] = nom;
            
            // Validar sueldo
            double suel = 0;
            while (suel <= 0) {
                System.out.print("Sueldo ($): ");
                suel = leer.nextDouble();
                if (suel <= 0) {
                    System.out.println("El sueldo debe ser mayor a 0.");
                }
            }
            sueldos[i] = suel;
            
            // Validar sexo
            char sx = ' ';
            while (sx != 'M' && sx != 'F') {
                System.out.print("Sexo (M/F): ");
                sx = leer.next().toUpperCase().charAt(0);
                if (sx != 'M' && sx != 'F') {
                    System.out.println("Sexo invalido. Use M o F.");
                }
            }
            sexos[i] = sx;
            leer.nextLine(); // Limpiar buffer despues del char
        }
    }

    // Modulo para buscar el menor salario de todos
    public static void buscarMenorSueldo(String[] nombres, double[] sueldos, int n) {
        System.out.println("\n--- Menor Sueldo Detectado ---");
        
        double sueldoMenor = sueldos[0];
        String nombreMenor = nombres[0];
        int posMenor = 0;
        
        for (int i = 1; i < n; i++) {
            if (sueldos[i] < sueldoMenor) {
                sueldoMenor = sueldos[i];
                nombreMenor = nombres[i];
                posMenor = i;
            }
        }
        
        System.out.println("Nombre: " + nombreMenor);
        System.out.printf("Sueldo: $%.2f USD\n", sueldoMenor);
        System.out.println("Indice: " + posMenor);
        System.out.println("Registro en lista: #" + (posMenor + 1));
    }

    // Modulo para promediar hombres y listar los que superan la media
    public static void analizarMasculinos(String[] nombres, double[] sueldos, char[] sexos, int n) {
        System.out.println("\n--- Estadisticas de Hombres ---");
        
        double sumaSueldos = 0;
        int cantHombres = 0;
        
        // Primer ciclo: Promedio
        for (int i = 0; i < n; i++) {
            if (sexos[i] == 'M') {
                sumaSueldos += sueldos[i];
                cantHombres++;
            }
        }
        
        if (cantHombres == 0) {
            System.out.println("No se registraron hombres.");
            return;
        }
        
        double promedio = sumaSueldos / cantHombres;
        System.out.printf("Sueldo promedio de hombres: $%.2f USD\n", promedio);
        
        System.out.println("\nHombres que ganan mas que el promedio de su grupo:");
        int encont = 0;
        
        // Segundo ciclo: Filtrado
        for (int i = 0; i < n; i++) {
            if (sexos[i] == 'M' && sueldos[i] > promedio) {
                System.out.printf(" -> %s | Sueldo: $%.2f USD\n", nombres[i], sueldos[i]);
                encont++;
            }
        }
        
        if (encont == 0) {
            System.out.println("Ninguno supera el promedio.");
        }
    }
}