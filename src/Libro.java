public class Libro {
    private String titulo;
    private String autor;
    private String categoria;
    private int anio;
    private int cantidadEjemplares;

    //constructor por defecto
    public Libro() {
        titulo = "Java para ingebrios";
        autor = "Paulo Guerra";
        categoria = "Programacion";
        anio = 2014;
        cantidadEjemplares = 5;

    }

    public Libro(String t, String a, String c, int an, int can) {
        titulo = t;
        autor = a;
        categoria = c;
        anio = an;
        cantidadEjemplares = can;

    }

    public Libro(int cantidadEjemplares, String autor, String categoria, String titulo, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anio = anio;
        this.cantidadEjemplares = cantidadEjemplares;
    }


    public String mostrarInformacion() {
        String aux = "";
        aux = "Titulo: " + titulo + "\n";
        aux += "Autor: " + autor + "\n";
        aux += "Categoria: " + categoria + "\n";
        aux += "Año: " + anio + "\n";
        aux += "Cantidad: " + cantidadEjemplares + " ejemplar(es) \n";
        return aux;
    }

    public int prestar() {
        if (cantidadEjemplares > 0) {
            cantidadEjemplares--;
            return cantidadEjemplares;
        }
        return -1;//significa que no hay ejemplares
    }

    public int devolver(int cantidad) {
        if (cantidad > 0) {
            cantidadEjemplares += cantidad;
            return cantidadEjemplares;
        }
        return -1;
    }


    public void setTitulo(String titulo) {
        this.titulo = titulo;

    }

    public void setautor(String autorutor) {
        this.autor = autor;

    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setanio(int anio) {
        this.anio = anio;
    }

    public void setCantidadEjemplares(int cantidadEjemplares) {
        this.cantidadEjemplares = cantidadEjemplares;
    }
}

