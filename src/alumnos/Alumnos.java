package alumnos;

class Alumno {
    protected String nombre;
    protected String numeroControl;
    protected String carrera;

    public Alumno(String nombre, String numeroControl, String carrera) {
        this.nombre = nombre;
        this.numeroControl = numeroControl;
        this.carrera = carrera;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Número de Control: " + numeroControl);
        System.out.println("Carrera: " + carrera);
    }
}

class Materia extends Alumno {
    private String materia;

    public Materia(String nombre, String numeroControl, String carrera, String materia) {
        super(nombre, numeroControl, carrera);
        this.materia = materia;
    }

    public void mostrarMateria() {
        super.mostrarDatos();
        System.out.println("Materia: " + materia);
    }
}

public class Alumnos {
    public static void main(String[] args) {
        Materia alumno = new Materia("Luz Arleth", "21620036", "Ingeniería en Sistemas", "Programación");
        alumno.mostrarMateria();
    }
}