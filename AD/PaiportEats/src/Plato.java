import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;

@Entity
@Table(name = "plato")
public class Plato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private boolean disponible;

    @ManyToMany
    @JoinTable(
        name = "plato_ingrediente",
        joinColumns = @JoinColumn(name = "plato_id"),
        inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private Set<Ingrediente> ingredientes = new HashSet<>();

    public Plato() {}
    public Plato(String nombre, String descripcion, BigDecimal precio, boolean disponible) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponible;
    }

    public int getId() { 
        return id; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public String getDescripcion() { 
        return descripcion; 
    }
    public BigDecimal getPrecio() { 
        return precio; 
    }
    public boolean isDisponible() { 
        return disponible; 
    }
    public Set<Ingrediente> getIngredientes() { 
        return ingredientes; 
    }

    public void setNombre(String nombre) {
        this.nombre = nombre; 
    }
    public void setDescripcion(String d) { 
        this.descripcion = d; 
    }
    public void setPrecio(BigDecimal precio) { 
        this.precio = precio; 
    }
    public void setDisponible(boolean disponible) { 
        this.disponible = disponible; 
    }
}