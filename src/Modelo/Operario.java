
package Modelo;


public class Operario {
    private int id;
    private String nombre;
    private String cargo;

    public Operario(int id, String nombre, String cargo) {
        this.id = id;
        setNombre(nombre);
        this.cargo = cargo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("No debe estar vacio");
        }
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

   @Override
    public String toString() {
        return nombre + " - " + cargo;
    }
    
    
}
