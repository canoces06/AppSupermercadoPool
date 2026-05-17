//creo la clase Cliente, que representa a un cliente con su nombre y una lista de productos que ha comprado

package appsupermercadopool;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nombre;
    private List<Producto> productosComprados;
    

    public Cliente(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.productosComprados = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Producto> getProductosComprados() {
        return productosComprados;
    }

    public void comprarProducto(Producto producto) {
        productosComprados.add(producto);
    }

    public int calcularTiempoTotal() {
        int tiempoTotal = 0;
        for (Producto producto : productosComprados) {
            tiempoTotal += producto.getTiempoProcesamiento();
        }
        return tiempoTotal;
    }
}