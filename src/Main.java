import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Usuario u = new Usuario("123", "Juan Pablo", "Blanco");
        Usuario u2 = new Usuario("302", "Samuel", "Giraldo");

        Telefono jp1 = new Telefono("3105000119", u);
        Telefono jp2 = new Telefono("3225032518", u);
        Telefono jp3 = new Telefono("3154097262", u);
        Telefono sg1 = new Telefono("3168215230", u2);

        for(Telefono telefono : u.getTelefonos()){
            System.out.println(telefono.getNumero());
        }

        System.out.println(u.toString());

        for(Telefono telefono : u2.getTelefonos()){
            System.out.println(telefono.getNumero());
        }

    }
}