

import java.util.ArrayList;

public class Usuario {
    private String id;
    private String nombre;
    private String apellido;
    ArrayList<Telefono> telefonos= new ArrayList<>();


    public Usuario(String id, String nombre,
                   String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }
    public Usuario() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String correo) {
        this.apellido = correo;
    }

    public ArrayList<Telefono> getTelefonos() {
        return telefonos;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                '}';
    }
}
