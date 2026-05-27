package sistemagestionestudiantes;

import java.util.Scanner;

public class SistemaGestionEstudiantes {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        boolean banderaSalir = false;
        int totalEstudiantes = 0;

        String[] nombres = new String[100];
        int[] ids = new int[100];
        int[] edades = new int[100];
        
        while (!banderaSalir) {

    System.out.println("=======================");
    System.out.println(" SISTEMA DE ESTUDIANTES ");
    System.out.println("=======================");
    System.out.println("1. Agregar estudiante");
    System.out.println("2. Mostrar estudiantes");
    System.out.println("3. Buscar estudiante");
    System.out.println("4. Salir");

    opcion = entrada.nextInt();
    
    switch (opcion) {

    case 1:

        System.out.println("Ingrese ID:");
        ids[totalEstudiantes] = entrada.nextInt();

        entrada.nextLine();

        System.out.println("Ingrese nombre:");
        nombres[totalEstudiantes] = entrada.nextLine();

        System.out.println("Ingrese edad:");
        edades[totalEstudiantes] = entrada.nextInt();

        totalEstudiantes++;

        System.out.println("Estudiante agregado correctamente");

        break;
        
        case 2:

    if (totalEstudiantes == 0) {

        System.out.println("No hay estudiantes registrados");

    } else {

        for (int i = 0; i < totalEstudiantes; i++) {

            System.out.println("----------------");
            System.out.println("ID: " + ids[i]);
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Edad: " + edades[i]);

        }

    }

    break;
    
    case 3:

    System.out.println("Ingrese ID a buscar:");
    int idBuscar = entrada.nextInt();

    boolean encontrado = false;

    for (int i = 0; i < totalEstudiantes; i++) {

        if (ids[i] == idBuscar) {

            System.out.println("Estudiante encontrado");
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Edad: " + edades[i]);

            encontrado = true;

        }

    }

    if (!encontrado) {

        System.out.println("No se encontró el estudiante");

    }

    break;
    
    case 4:

    banderaSalir = true;

    System.out.println("Saliendo del sistema");

    break;

default:

    System.out.println("Opción inválida");

    break;

} 
    

}
  
    } 

}



        