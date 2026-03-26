package ejercicio;

import java.util.logging.Logger;

public class Main {
    // 1. Creamos el Logger para esta clase
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Agenda miAgenda = new Agenda();

        Contacto c1 = new Contacto("Carlos Lopez", "555-1234", "carlos@mail.com", false);
        Contacto c2 = new Contacto("Ana Gomez", "555-9876", "ana@mail.com", true);
        Contacto c3 = new Contacto("Beatriz Rojas", "555-5555", "bea@mail.com", true);
        Contacto c4 = new Contacto("Carlos Duplicado", "555-1234", "fake@mail.com", false);

        miAgenda.agregarContacto(c1);
        miAgenda.agregarContacto(c2);
        miAgenda.agregarContacto(c3);
        miAgenda.agregarContacto(c4);

        miAgenda.exportarContactos();
        miAgenda.ordenarAlfabeticamente();
        miAgenda.exportarContactos();

        logger.info("Buscando a 'Ana Gomez':");
        Contacto encontrado = miAgenda.buscarPorNombre("Ana Gomez");
        
        if(encontrado != null) {
            // SOLUCIÓN S2629: Cambiado de encontrado.toString() a encontrado::toString
            logger.info(encontrado::toString);
        } else {
            logger.info("No existe");
        }

        logger.info("\nLista de Favoritos:");
        for (Contacto fav : miAgenda.filtrarFavoritos()) {
            // SOLUCIÓN S2629: Cambiado de fav.toString() a fav::toString
            logger.info(fav::toString);
        }

        miAgenda.detectarDuplicados();
    }
}