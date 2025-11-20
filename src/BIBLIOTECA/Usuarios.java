package BIBLIOTECA;

import java.util.ArrayList;

public class Usuarios {
    private String nombre;
    private String apellido;
    private String ID;

    //Constructor1
    public Usuarios(String nombre, String apellido, String ID) {
        setNombre(nombre);
        setApellido(apellido);
        this.ID = ID;
    }
    //Constructor2
    public Usuarios(String nombre, String apellido){
        setNombre(nombre);
        setApellido(apellido);
    }
    //Constructor
    public Usuarios(){

    }
    //Nombre
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        String condicion1 = (nombre == null || nombre.isEmpty()) ? "Debes poner tu nombre" : nombre;
        this.nombre = condicion1;
    }
    //Apellido
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        String condicion2 =  (apellido == null || apellido.isEmpty()) ? "Debes poner tu apellido" : apellido;
        this.apellido = condicion2;
    }
@Override
    public String toString() {
        if (ID == null) {
            return "Nombre: %s, Apellido: %s".formatted(nombre, apellido);
        }
        else {
            return "Nombre: %s, Apellido: %s, ID: %s".formatted(nombre, apellido,ID);
        }
    }
}

class anadirUsuarios extends Usuarios{
    private final ArrayList<Usuarios> usuariosRegistrados;

    public anadirUsuarios() {
        this.usuariosRegistrados = new ArrayList<>();
    }
    //Anadir Usuarios
    public void agrgarUsuarios(Usuarios usuario) {
        this.usuariosRegistrados.add(usuario);
    }
    //Mostrar Lista
    public  void mostrarUsuarios(){
        for(int i = 0; i < this.usuariosRegistrados.size(); i++){
            System.out.print(i + 1 + ".");
            System.out.println(this.usuariosRegistrados.get(i));
        }
    }

}