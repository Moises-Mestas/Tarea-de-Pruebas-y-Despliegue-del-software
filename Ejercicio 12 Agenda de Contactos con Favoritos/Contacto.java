
package AgendaContactos;


public class Contacto implements Comparable<Contacto> {
    private String nombre;
    private String telefono;
    private String email;
    private boolean esFavorito;

    // Constructor
    public Contacto(String nombre, String telefono, String email, boolean esFavorito) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.esFavorito = esFavorito;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public boolean isEsFavorito() { return esFavorito; }

    // Implementación de Comparable (Ordenación natural por nombre)
    @Override
    public int compareTo(Contacto otro) {
        return this.nombre.compareToIgnoreCase(otro.getNombre());
    }

    // Para imprimir el contacto fácilmente
    @Override
    public String toString() {
        String fav = esFavorito ? "[★]" : "[ ]";
        return fav + " " + nombre + " - Tel: " + telefono + " - Email: " + email;
    }
}