package appsupermercadopool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // Creo algunos productos
        Producto producto1 = new Producto("Leche", 1.5, 2);
        Producto producto2 = new Producto("Pan", 0.8, 1);
        Producto producto3 = new Producto("Huevos", 2.0, 3);
        Producto producto4 = new Producto("Queso", 3.0, 1);

        // a diferencia del otro ejercicio, aquí creo una lista de clientes para recorrerla
        //además, no necesito crear los hilos(cajeras) manualmente, sino que el pool se encarga de eso, asignando a cada cliente una


        Cliente cliente1 = new Cliente(25, "Camilo");
        cliente1.comprarProducto(producto1);
        cliente1.comprarProducto(producto2);

        Cliente cliente2 = new Cliente(35, "María");
        cliente2.comprarProducto(producto3);
        cliente2.comprarProducto(producto4);

        Cliente cliente3 = new Cliente(30, "Pedro");
        cliente3.comprarProducto(producto1);
        cliente3.comprarProducto(producto3);

        Cliente cliente4 = new Cliente(30, "Pedro");
        cliente4.comprarProducto(producto3);
        cliente4.comprarProducto(producto3);
        cliente4.comprarProducto(producto1);

        List<Cliente> clientes = new ArrayList<>();
        clientes.add(cliente1);
        clientes.add(cliente2);
        clientes.add(cliente3);
        clientes.add(cliente4);

        int numCajeras = 4; //aquí puedo poner el número de cajeras que quiera, y el programa se adaptará a esa cantidad, procesando a los clientes en paralelo según la cantidad de cajeras disponibles

        ExecutorService pool = Executors.newFixedThreadPool(numCajeras);

        System.out.println("Cajeras disponibles: " + numCajeras + " " + "Clientes en la fila: " + clientes.size());

        long inicio = System.currentTimeMillis();

        int inicializadorCajera = 1;

        for (Cliente cliente : clientes) {
            String nombreCajera = "Cajera - " + inicializadorCajera++;
            pool.submit(new Cajera(nombreCajera, cliente));
        }

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);
        

        long fin = System.currentTimeMillis();
        long tiempoTotal = fin - inicio;

        System.out.println("Tiempo total de procesamiento: " + tiempoTotal + " ms");

      
    }

 
}
