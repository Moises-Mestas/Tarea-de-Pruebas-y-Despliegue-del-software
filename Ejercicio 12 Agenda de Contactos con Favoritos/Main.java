package AgendaContactos;
public class Main {
    public static void main(String[] args) {
        Agenda miAgenda = new Agenda();

        // Crear contactos (El último tema del encabezado, Herencia, se podría aplicar si creáramos un ContactoVIP que herede de Contacto)
        Contacto c1 = new Contacto("Carlos Lopez", "555-1234", "carlos@mail.com", false);
        Contacto c2 = new Contacto("Ana Gomez", "555-9876", "ana@mail.com", true);
        Contacto c3 = new Contacto("Beatriz Rojas", "555-5555", "bea@mail.com", true);
        Contacto c4 = new Contacto("Carlos Duplicado", "555-1234", "fake@mail.com", false); // Mismo teléfono que c1

        // Probando: Agregar
        miAgenda.agregarContacto(c1);
        miAgenda.agregarContacto(c2);
        miAgenda.agregarContacto(c3);
        miAgenda.agregarContacto(c4);

        // Probando: Exportar (Ver lista inicial)
        miAgenda.exportarContactos();

        // Probando: Ordenar
        miAgenda.ordenarAlfabeticamente();
        miAgenda.exportarContactos();

        // Probando: Buscar
        System.out.println("Buscando a 'Ana Gomez':");
        Contacto encontrado = miAgenda.buscarPorNombre("Ana Gomez");
        System.out.println(encontrado != null ? encontrado : "No existe");

        // Probando: Favoritos
        System.out.println("\nLista de Favoritos:");
        for (Contacto fav : miAgenda.filtrarFavoritos()) {
            System.out.println(fav);
        }

        // Probando: Duplicados
        System.out.println("");
        miAgenda.detectarDuplicados();
    }
}