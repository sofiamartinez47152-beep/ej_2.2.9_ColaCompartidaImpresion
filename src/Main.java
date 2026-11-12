import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        System.out.println("\nSIMULACIÓN CONCURRENTE DE IMPRESORA ADMINISTRATIVA.\n");
        //Obtenemos la única instancia
        GestorImpresion gestor = GestorImpresion.getInstance();
        //Configuramos un Pool de 10 hilos concurrentes
        int cantidadHilos = 10;
        ExecutorService executor = Executors.newFixedThreadPool(cantidadHilos);
        int totalDocumentos = 30;//Al menos 30 documentos en total
        String[] sectores = {"Recepción", "Facturación", "Archivo"};
        System.out.println("Enviando " +totalDocumentos+ " documentos concurrentes desde " +cantidadHilos+ " hilos...\n");
        //Lanzamos tareas paralelas para que los hilos envíen solicitudes al mismo tiempo
        for (int i = 1; i <= totalDocumentos; i++){
            final int idDoc = i;
            executor.submit(() -> {
                //Asignamos rotativamente los sectores de origen
                String sectorOrigen = sectores[(idDoc - 1) % sectores.length];
                String nombreDoc = "Tramite-Adm-" + idDoc;
                int paginas = (idDoc % 3) + 1; //Entre 1 y 3 páginas por documento
                //Creamos el documento y lo encolamos de forma segura
                DocumentoImpresion documento = new DocumentoImpresion("DOC-" + idDoc, nombreDoc, sectorOrigen, paginas);
                gestor.encolarDocumento(documento);
            });
        }
        //Cerramos el executor y esperamos a que terminen de encolar las peticiones
        executor.shutdown();
        executor.awaitTermination(3, TimeUnit.SECONDS);
        //Procesamos toda la cola de impresión de manera ordenada (FIFO)
        gestor.procesarColaImpresion();
        //Emitimos el informe final con el resumen de los trabajos impresos
        gestor.mostrarInforme();
    }
}