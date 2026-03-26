package ejercicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Agenda {
    
    private static final Logger logger = Logger.getLogger(Agenda.class.getName());
    
    private ArrayList<Contacto> listaContactos;

    public Agenda() {
        listaContactos = new ArrayList<>();
    }

    // 1. Agregar contacto
    public void agregarContacto(Contacto c) {
        listaContactos.add(c);
        // SOLUCIÓN S2629: Usamos {0} como parámetro en lugar de concatenar con "+"
        logger.log(Level.INFO, "Contacto agregado: {0}", c.getNombre());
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
        Collections.sort(listaContactos); 
        logger.info("Agenda ordenada alfabéticamente.");
    }

    // 5. Detectar duplicados 
    public void detectarDuplicados() {
        logger.info("Buscando duplicados (por número de teléfono)...");
        boolean hayDuplicados = false;
        for (int i = 0; i < listaContactos.size(); i++) {
            for (int j = i + 1; j < listaContactos.size(); j++) {
                if (listaContactos.get(i).getTelefono().equals(listaContactos.get(j).getTelefono())) {
                    // SOLUCIÓN S2629: Usamos {0} y {1} para pasar múltiples parámetros
                    logger.log(Level.INFO, "¡Duplicado detectado!: {0} y {1}", 
                            new Object[]{listaContactos.get(i).getNombre(), listaContactos.get(j).getNombre()});
                    hayDuplicados = true;
                }
            }
        }
        if (!hayDuplicados) {
            logger.info("No hay contactos duplicados.");
        }
    }

// 6. Exportar contactos 
    public void exportarContactos() {
        logger.info("\n--- EXPORTANDO AGENDA ---");
        for (Contacto c : listaContactos) {
            // SOLUCIÓN S1612: Usamos una referencia de método en lugar de la flecha lambda
            logger.info(c::toString);
        }
        logger.info("-------------------------\n");
    }
}