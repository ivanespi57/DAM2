import jakarta.persistence.*;

@Entity
@Table(name = "ingrediente")
public class Ingrediente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(nullable = false)
    private boolean esVegetariano;

    public Ingrediente() {}
    public Ingrediente(String nombre, boolean esVegetariano) {
        this.nombre = nombre;
        this.esVegetariano = esVegetariano;
    }

    public int getId() { 
        return id; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public boolean isEsVegetariano() { 
        return esVegetariano; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public void setEsVegetariano(boolean v) { 
        this.esVegetariano = v; 
    }
}