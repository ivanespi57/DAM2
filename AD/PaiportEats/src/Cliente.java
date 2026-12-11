import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table (name = "cliente")
public class Cliente {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @Column (nullable = false, length = 150, unique = true)
    private String email;

    @Column (nullable = false, length = 20)
    private String telefono;
    
    @Column (nullable = false, length = 255)
    private String direccion;

    @OneToMany (mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Pedido> pedidos = new ArrayList<>();

    public Cliente() {}

    public Cliente(String nombre, String email, String telefono, String direccion){
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int getId() { 
        return id; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public String getEmail(){
        return email;
    }
    public String getTelefono(){
        return telefono;
    }
    public String getDireccion() { 
        return direccion; 
    }
    public List<Pedido> getPedidos() { 
        return pedidos;
     }

    public void setNombre(String nombre) { 
        this.nombre = nombre;
     }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
     }
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }

    public void addPedido(Pedido pedido) {
        pedidos.add(pedido);
        pedido.setCliente(this);
    }
} 