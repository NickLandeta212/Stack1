public class Publicacion {
    private String Titulo;
    private String Mensaje;

    public Publicacion(String titulo, String mensaje) {
        this.Titulo = titulo;
        this.Mensaje = mensaje;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        this.Titulo = titulo;
    }

    public String getMensaje() {
        return Mensaje;
    }

    public void setMensaje(String mensaje) {
        this.Mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Titulo='" + Titulo  + ", mensaje='" + Mensaje + '\n';
    }
}
