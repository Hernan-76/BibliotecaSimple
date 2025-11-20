package BIBLIOTECA;

import java.util.Scanner;

public class BIBLIOTECH {
    static void main() {
        /*var cosa1 = new Autores("Gerard", "Soto");
        var cosa2 = new Autores("Julia", "Garcia", "Espanola");
        //cosa1.datosAutores();
        var lib1 = new  Libros("Pepita la cerda", cosa1, "La costilla");
        var lib2 = new Libros("El puerco Ayala", cosa2, "Molinillo");
        //System.out.println(lib2);
        var usu1 = new Usuarios("Aitor", "Bartolo", "03130F");
        var usu2 = new Usuarios("Luis", "Pila");
        //System.out.println(usu2);
        var ana1 = new anadirLibro();
        ana1.agregarLibro(lib1);
        ana1.agregarLibro(lib2);
        ana1.mostrarLibros();
        var agreg = new anadirUsuarios();
        agreg.agrgarUsuarios(usu1);
        agreg.agrgarUsuarios(usu2);
        agreg.mostrarUsuarios();*/

        var consola = new Scanner(System.in);
        var salir = false;
        while (!salir) {
            System.out.println("""
                    ***SUPERULTRAMEGABIBLIOTECA***
                    \nElige una opcionión dependiendo de lo que quieras
                    \n1. Libros
                    2. Usuarios
                    3. Salir""");
            var opcion = Integer.parseInt(consola.nextLine());
            System.out.println("Haz elegido la opción " + opcion);
            switch (opcion) {
                case 1:
                    boolean salir1 = false;
                    //System.out.println("Estoy en el 1");
                    while (!salir1) {
                        System.out.println("1. Estado de un libro\n2. Pedir prestado un libro\n3. Devolver un libro\n4. Agregar un libro\n5. Salir\n");
                        var opcion1 = Integer.parseInt(consola.nextLine());
                        System.out.print("Caso 1\n");
                        switch (opcion1) {
                            case 1:
                                //System.out.println(". Estado del Elibro\n");
                                System.out.println("Caso 1.1");
                                break;
                            case 2:
                                //System.out.println(". Pestando un libro\n");
                                System.out.println("Caso 1.2");
                                break;
                            case 3:
                                //System.out.println(". Devolviendo un libro\n");
                                System.out.println("Caso 1.3");
                                break;
                            case 4:
                                //System.out.print(". Agregando un libro");
                                System.out.println("Caso 1.4");
                                break;
                            case 5:
                                salir1 = true;
                                break;
                        }
                    }
                    break;

                case  2:
                    //System.out.println("Estoy en el 2");
                    boolean salir2 = false;
                    while (!salir2) {
                        System.out.print("1. Buscar usuario\n2. Eliminar usuario\n3. Agregar usuario\n4. Salir\n");
                        var opcion2 = Integer.parseInt(consola.nextLine());
                        System.out.print("Caso2\n");
                        switch (opcion2) {
                            case 1:
                                //System.out.println("\nBuscando usuario");
                                System.out.println("Caso 2.1");
                                break;
                            case 2:
                                //System.out.println("Eliminando usuario");
                                System.out.println("Caso 2.2");
                                break;
                            case 3:
                                //System.out.println("Agregando usuario");
                                System.out.println("Caso 2.3");
                                break;
                            case 4:
                                System.out.println("Caso 2.4");
                                salir2 = true;
                                break;
                        }
                    }
                    break;
                case  3:
                    System.out.println("Caso 3\n");
                    salir = true;
                    break;
            }
        }

    }
}
