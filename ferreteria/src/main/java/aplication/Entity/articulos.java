
package aplication.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "articulos")
public class articulos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombrearticulo")
    private String nombrearticulo;

    @Column(name = "precio")
    private Double precio;

    @Column(name = "existencia")
    private Integer existencia;

    // CONSTRUCTORES
    public articulos() {}

    public articulos(Long id, String nombrearticulo, Double precio, Integer existencia) {
        this.id = id;
        this.nombrearticulo = nombrearticulo;
        this.precio = precio;
        this.existencia = existencia;
    }

    // GETTERS Y SETTERS MANUALES
    public Long getId() {
        return this.id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombrearticulo() {
        return this.nombrearticulo;
    }
    
    public void setNombrearticulo(String nombrearticulo) {
        this.nombrearticulo = nombrearticulo;
    }
    
    public Double getPrecio() {
        return this.precio;
    }
    
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    
    public Integer getExistencia() {
        return this.existencia;
    }
    
    public void setExistencia(Integer existencia) {
        this.existencia = existencia;
    }
    
    @Override
    public String toString() {
        return "articulos [id=" + id + ", nombre=" + nombrearticulo + ", precio=" + precio + ", existencia=" + existencia + "]";
    }
}