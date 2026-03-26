package AgendaContactos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Agenda {
    private ArrayList<Contacto> listaContactos;

    public Agenda() {
        listaContactos = new ArrayList<>();
    }

    // 1. Agregar contacto
    public void agregarContacto(Contacto c) {
        listaContactos.add(c);
        System.out.println("Contacto agregado: " + c.getNombre());
    }

    // 2. Buscar por nombre
    public Contacto buscarPorNombre(String nombre) {
        for (Contacto c : listaContactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null; // No se encontró
    }

    // 3. Filtrar favoritos
    public List<Contacto> filtrarFavoritos() {
        List<Contacto> favoritos = new ArrayList<>();
        for (Contacto c : listaContactos) {
            if (c.isEsFavorito()) {
                favoritos.add(c);
            }
        }
        return favoritos;
    }

    // 4. Ordenar alfabéticamente
    public void ordenarAlfabeticamente() {
        Collections.sort(listaContactos); // Utiliza el compareTo que definimos en Contacto
        System.out.println("Agenda ordenada alfabéticamente.");
    }

    // 5. Detectar duplicados (asumimos que un duplicado tiene el mismo teléfono)
    public void detectarDuplicados() {
        System.out.println("Buscando duplicados (por número de teléfono)...");
        boolean hayDuplicados = false;
        for (int i = 0; i < listaContactos.size(); i++) {
            for (int j = i + 1; j < listaContactos.size(); j++) {
                if (listaContactos.get(i).getTelefono().equals(listaContactos.get(j).getTelefono())) {
                    System.out.println("¡Duplicado detectado!: " + listaContactos.get(i).getNombre() + " y " + listaContactos.get(j).getNombre());
                    hayDuplicados = true;
                }
            }
        }
        if (!hayDuplicados) System.out.println("No hay contactos duplicados.");
    }

    // 6. Exportar contactos (Simulado imprimiendo un reporte)
    public void exportarContactos() {
        System.out.println("\n--- EXPORTANDO AGENDA ---");
        for (Contacto c : listaContactos) {
            System.out.println(c.toString());
        }
        System.out.println("-------------------------\n");
    }
}