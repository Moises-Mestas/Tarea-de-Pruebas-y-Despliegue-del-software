package ejercicio;

import java.util.Objects;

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
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Es exactamente el mismo objeto en memoria
        if (obj == null || getClass() != obj.getClass()) return false; // Tipos diferentes
        Contacto otro = (Contacto) obj;
        // Comparamos ignorando mayúsculas, igual que en compareTo
        return nombre.equalsIgnoreCase(otro.nombre); 
    }

    @Override
    public int hashCode() {
        // Genera un código único basado en el nombre (en minúsculas para mantener consistencia)
        return Objects.hash(nombre.toLowerCase());
    }
}