public class Telefono {
    private String numero;
    private Usuario usuario;

    public Telefono(String numero, Usuario usuario) {
        this.numero = numero;
        this.usuario = usuario;
        this.usuario.telefonos.add(this);
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
