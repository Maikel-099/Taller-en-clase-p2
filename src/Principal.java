public class Principal {
    public static void main(String[] args) {
        Libro l1=new Libro("Pinocho","Carlo Collodi","Cuento",1881,3);
        Libro l2=new Libro();
        System.out.println("Libro 1: "+l1.mostrarInformacion());
        System.out.println("Prestando Libro...");
        if (l1.prestar()<0){
            System.out.println("No hay ejemplares");
        }else{
            System.out.println("Ejemplar prestado");
        }
        System.out.println("Prestando libro");
        if (l1.prestar()<0){
            System.out.println("No hay ejemplares");
        }else{
            System.out.println("Ejemplar prestado");
        }
        System.out.println("Libro 1: "+l1.mostrarInformacion());
        System.out.println("Libro 2: "+l2.mostrarInformacion());
        l1.setTitulo("Nuevo titulo");
        System.out.println("Libro 1: "+l1.mostrarInformacion());
        l1.setTitulo("El principito");
        System.out.println("Libro 1: " + l1.mostrarInformacion());

        l1.setautor("Johan Tipantiña");
        System.out.println("Autor nuevo: " + l1.mostrarInformacion());

        l1.setCategoria("Aventuras");
        System.out.println("Nueva categoria: " + l1.mostrarInformacion());

        l1.setanio(2005);
        System.out.println("Nuevo anio: " + l1.mostrarInformacion());

        l1.setCantidadEjemplares(10);
        System.out.println("Nueva cantidad de ejemplares: " + l1.mostrarInformacion());




    }
}