package BIBLIOTECA;

public class Autores {
        //Datos del Autor
        private String nombre;
        private String apellido;
        private String nacionalidad;

        //Constructor 1
        public Autores(String nombre, String apellido, String nacionalidad) {
            setNombreAutor(nombre);
            setApellidoAutor(apellido);
            setNacionalidadAutor(nacionalidad);
        }
        //Constructor 2
        public Autores(String nombre, String apellido) {
            setNombreAutor(nombre);
            setApellidoAutor(apellido);
        }
        //Constructor
        public Autores() {

        }
        //Datos completos autor
        public void datosAutores(){
            System.out.printf("Info Autor\nNombre: %s\nApellidos: %s\nNacionalidad: %s\n", nombre, apellido, nacionalidad);
        }


        //Nombre
        public String getNombreAutor() {
            return nombre;
        }
        public void setNombreAutor(String nombreAutor) {
            String condicion1 = (nombreAutor == null || nombreAutor.isBlank()) ? "Error necesitas poner un nombre" : nombreAutor;
            this.nombre = condicion1;
        }
        //Apellido
        public String getApellidoAutor() {
            return apellido;
        }
        public void setApellidoAutor(String apellidoAutor) {
            String condicion2 = (apellidoAutor == null || apellidoAutor.isEmpty())? "Error necesitas poner apellido" : apellidoAutor;
            this.apellido = condicion2;
        }
        //Nacionalidad
        public String getNacionalidadAutor() {
            return nacionalidad;
        }
        public void setNacionalidadAutor(String nacionalidadAutor) {
            String condicion3 = (nacionalidadAutor == null || nacionalidadAutor.isEmpty())? "Error necesitas poner una nacionalidad" : nacionalidadAutor;
            this.nacionalidad = condicion3;
        }
        @Override
        public String toString() {
            if (this.nacionalidad == null) {
                return "%s %s".formatted(this.nombre, this.apellido);
            }
            else  {
                return "%s %s. Nacionalidad: %s".formatted(this.nombre, this.apellido, this.nacionalidad);
            }
        }
    }