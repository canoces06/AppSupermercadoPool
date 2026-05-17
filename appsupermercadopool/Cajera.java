package appsupermercadopool;

public class Cajera implements Runnable {
    private String nombreCajera;
    private Cliente cliente;

    public Cajera(String nombreCajera, Cliente cliente) {
        this.nombreCajera = nombreCajera;
        this.cliente = cliente;
    }

    @Override
    public void run() {
        System.out.println("Cajera " + nombreCajera + " procesando a cliente " +  cliente.getNombre() + " - "+ cliente.getId());

        long tiempoTotalMs = 0;
        double costoTotal = 0;

        for (Producto p : cliente.getProductosComprados()) { 
            try { 
                Thread.sleep(p.getTiempoProcesamiento());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); 
            }

            tiempoTotalMs += p.getTiempoProcesamiento();
            costoTotal += p.getPrecio();

            System.out.println(cliente.getNombre() + "  Producto: " + p.getNombre()
                    + " | Precio: $" + p.getPrecio()
                    + " | Tiempo: " + p.getTiempoProcesamiento() + "ms");
        }

        System.out.println("Cajera " + nombreCajera + " terminó | Total: $"
                + costoTotal + " | Tiempo: " + tiempoTotalMs + "ms");
    }
}
