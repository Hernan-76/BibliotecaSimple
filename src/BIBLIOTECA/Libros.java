package BIBLIOTECA;

import java.util.ArrayList;

public class Libros {
    protected String titulo;
    private Autores autorLibro;
    private String editorial;

    public Libros(String titulo, Autores autoLibro, String editorial) {
        setTitulo(titulo);
        setAutorLibro(autoLibro);
        setEditorial(editorial);
    }
    public Libros(){

    }

    //Titulo
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        String condicion1 = (titulo == null || titulo.isEmpty()) ? "Introduce el titulo debidamente" : titulo;
        this.titulo = condicion1;
    }
    //AutorLibro
    public Autores getAutorLibro() {
        return autorLibro;
    }
    public void setAutorLibro(Autores autorLibro) {
        this.autorLibro = autorLibro;
    }
    //Editorial
    public String getEditorial() {
        return editorial;
    }
    public void setEditorial(String editorial) {
        String condicion2 = (editorial == null || editorial.isEmpty()) ? "Introduce la editorial debidamente" : editorial;
        this.editorial = condicion2;
    }
    @Override
    public String toString() {
        return "%s. Autor:%s".formatted(titulo, autorLibro);
    }
}
class anadirLibro extends Libros {
    private final ArrayList<Libros> librosDisponibles;

    public anadirLibro() {
        this.librosDisponibles = new ArrayList<>();
    }

    //Anadir Libros
    public void agregarLibro(Libros libros) {
        librosDisponibles.add(libros);
    }
    //Mostrar Libros
    public void mostrarLibros(){
        for (int i = 0; i < this.librosDisponibles.size(); i++){
            System.out.print(i + 1 + ".");
            System.out.println(librosDisponibles.get(i));
        }
    }
}