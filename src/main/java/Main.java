import java.util.Scanner;

import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        boolean salir = false;

        while (!salir) {
            System.out.println("\nMenú:");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Buscar usuario por nombre");
            System.out.println("4. Eliminar usuario por id");
            System.out.println("5. Actualizar Usuario");
            System.out.println("6. Salir");
            System.out.print("Elija una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            switch (opcion) {
                case 1:
                    //insertar usuario
                    System.out.println("Ingrese nombre: ");
                    String nombre =scanner.nextLine();

                    System.out.println("Ingrese edad: ");
                    Long edad= scanner.nextLong();
                    scanner.nextLine();

                   Usuario usuario= new Usuario(nombre, edad);
                   usuarioRepository.insertarUsuario(usuario);
                    break;
                case 2:
                //Listar usuarios
                System.out.println("Usuarios: ");
                for (Usuario u : usuarioRepository.listarUsuarios()) {
                    System.out.println("Id: "+u.getId()+
                    ", Nombre "+ u.getNombre()+
                    ", Edad: "+u.getEdad());
                }
                break;
                case 3:
                //Consultar Usuario por nombre
                System.out.println("Ingrese nombre del usuario a consultar: ");
                String nombreBuscar= scanner.nextLine();
                Usuario usuarioConsultado=usuarioRepository.consultarUsuario(nombreBuscar);
                if (usuarioConsultado != null) {
                    System.out.println("Usuario encontrado: ");
                    System.out.println("Id: "+ usuarioConsultado.getId()+
                    ", Nombre: "+usuarioConsultado.getNombre()+ 
                    ", Edad: "+ usuarioConsultado.getEdad());
                }else{
                    System.out.println("No se encontro usuario con nombre: "+nombreBuscar);
                }
                break;
                case 4:
                //eliminar usuario
                System.out.print("Ingrese Id de el usuario a eliminar: ");
                Integer idEliminar =scanner.nextInt();
                scanner.nextLine();//limpiar buffer
                boolean eliminado= usuarioRepository.eliminarUsuario(idEliminar);
                if (eliminado) {
                    System.out.println("Litsa de usuarios despues de eliminar: ");
                    for(Usuario u: usuarioRepository.listarUsuarios()){
                        System.out.println("Id: "+u.getId()+
                        (", Nombre: ")+u.getNombre()+
                        (", Edad: ")+u.getEdad()) ;
                    }
                }
                break;
                case 5:
                //actualizar usuario
                System.out.println("Lista de usuarios disponibles: ");
                for(Usuario u: usuarioRepository.listarUsuarios()){
                    System.out.println("Id: " + u.getId() +
                            ", Nombre: " + u.getNombre()+
                            ", Edad: " + u.getEdad());
                }
                 System.out.print("Ingrese el ID del usuario que desea actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine(); // limpiar buffer

                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Ingrese la nueva edad: ");
                    long nuevaEdad = scanner.nextLong();
                    scanner.nextLine(); // limpiar buffer

                    Usuario usuarioActualizado = new Usuario(idActualizar, nuevoNombre, nuevaEdad);
                    boolean actualizado = usuarioRepository.actualizarUsuario(usuarioActualizado);

                    if (actualizado) {
                        System.out.println("Usuario actualizado correctamente.");
                    } else {
                        System.out.println("No se encontró usuario con ese ID.");
                    }
                    break;
                     case 6:
                    salir = true;
                    break;
                default:System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}