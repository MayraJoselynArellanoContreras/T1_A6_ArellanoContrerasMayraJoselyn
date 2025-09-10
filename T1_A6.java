import java.util.Scanner;

public class T1_A6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("============ Registros de fichas de nuevo ingreso =================");
        System.out.print("Hola! Cuantos alumnos van a sacar ficha de ingreso? ");
        int cantidad = entrada.nextInt();
        entrada.nextLine(); 
        String[] nombres = new String[cantidad];
        String[] primerAp = new String[cantidad];
        String[] segundoAp = new String[cantidad];
        int[] edades = new int[cantidad];
        String[] direcciones = new String[cantidad];
        String[] telefonos = new String[cantidad];
        String[] correos = new String[cantidad];
        String[] redes = new String[cantidad];
        String[] carreras = new String[cantidad];
        String[] escuelas = new String[cantidad];
        String[] bachilleratos = new String[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n=== Registrando al alumno #" + (i + 1) + " ===");

            System.out.print("Nombre completo: ");
            nombres[i] = entrada.nextLine();

            System.out.print("Primer apellido: ");
            primerAp[i] = entrada.nextLine();

            System.out.print("Segundo apellido: ");
            segundoAp[i] = entrada.nextLine();

            System.out.print("Edad (años): ");
            edades[i] = entrada.nextInt();
            entrada.nextLine();

            System.out.print("Direccion: ");
            direcciones[i] = entrada.nextLine();

            System.out.print("Telefono: ");
            telefonos[i] = entrada.nextLine();

            System.out.print("Correo electronico: ");
            correos[i] = entrada.nextLine();

            System.out.print("Redes sociales: ");
            redes[i] = entrada.nextLine();

            System.out.print("Carrera(s) de interes: ");
            carreras[i] = entrada.nextLine();

            System.out.print("Escuela de procedencia: ");
            escuelas[i] = entrada.nextLine();

            System.out.print("Bachillerato cursado: ");
            bachilleratos[i] = entrada.nextLine();

            System.out.println("Alumno registrado con exito! Si algo esta mal, verifica la informacion proporcionada :)");
        }

        System.out.println("\n===== LISTADO DE FICHAS DE INGRESO =====");
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nFicha de ingreso: " + String.format("%03d", i + 1));
            System.out.println("======================");
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Primer Apellido: " + primerAp[i]);
            System.out.println("Segundo Apellido: " + segundoAp[i]);
            System.out.println("Edad: " + edades[i] + " años");
            System.out.println("Direccion: " + direcciones[i]);
            System.out.println("Telefono: " + telefonos[i]);
            System.out.println("Correo electronico: " + correos[i]);
            System.out.println("Redes Sociales: " + redes[i]);
            System.out.println("Carrera(s) de interes: " + carreras[i]);
            System.out.println("Escuela de procedencia: " + escuelas[i]);
            System.out.println("Bachillerato cursado: " + bachilleratos[i]);
            System.out.println("=======================================");
        }

        System.out.println("\nGracias por usar el sistema de registro de fichas de nuevo ingreso, tenga un lindo dia!");
    }
}
