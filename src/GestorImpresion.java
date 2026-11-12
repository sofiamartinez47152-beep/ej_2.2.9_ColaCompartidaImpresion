import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

public class GestorImpresion {
    //Instancia estática volátil para garantizar visibilidad segura entre hilos en la creación
    private static volatile GestorImpresion instanciaUnica;
    //Cola FIFO para encolar los documentos en orden de llegada
    private Queue<DocumentoImpresion> colaImpresion;
    //Lista para almacenar el historial de trabajos ya impresos (procesados exactamente una vez)
    private List<DocumentoImpresion> trabajosProcesados;
    //Constructor privado para evitar que usen 'new GestorImpresion()' desde afuera
    private GestorImpresion(){
        this.colaImpresion = new LinkedList<>();
        this.trabajosProcesados = new ArrayList<>();
        System.out.println("[Sistema] Gestor Compartido de Impresión inicializado.");
    }
    //Metodo estático de acceso público
    public static GestorImpresion getInstance(){
        //Si la instancia es única nadie la creó todavía
        if(instanciaUnica == null){
            synchronized (GestorImpresion.class){
                if (instanciaUnica == null){
                    //Se crea por primera vez
                    instanciaUnica = new GestorImpresion();
                }
            }
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para encolar documento: 'synchronized' evita que hilos concurrentes corrompan la cola
    public synchronized void encolarDocumento(DocumentoImpresion documento){
        colaImpresion.offer(documento);
        System.out.println("[" +documento.getSector()+ "] Encoló el documento: " +documento.getNombreDocumento()+ " (ID: " +documento.getId()+ ")");
    }
    //Metodo para procesar la cola: Extrae y simula la impresión uno a uno
    public synchronized void procesarColaImpresion() {
        System.out.println("\nINICIANDO PROCESAMIENTO DE LA COLA DE IMPRESIÓN...");
        if (colaImpresion.isEmpty()) {
            System.out.println("No hay documentos en espera.");
            return;
        }
        while(!colaImpresion.isEmpty()){
            //.poll() saca y remueve el primer elemento de la cola (Garantiza que se procese exactamente una vez)
            DocumentoImpresion docActual = colaImpresion.poll();
            //Simulamos la impresión mediante mensajes en consola (sin impresora real)
            System.out.println("Imprimiendo... [ID: " +docActual.getId()+ "] ➔ " +docActual.getNombreDocumento()+ " | Sector: " +docActual.getSector()+ " | Páginas: " +docActual.getPaginas());
            //Guardamos en el historial de procesados
            trabajosProcesados.add(docActual);
        }
    }
    //Meetooo para emitir informe detallado de los trabajos procesados
    public synchronized void mostrarInforme(){
        System.out.println("\nINFORME DE TRABAJOS DE IMPRESIÓN PROCESADOS:");
        if(trabajosProcesados.isEmpty()){
            System.out.println("No se registran trabajos procesados.");
        }else{
            int totalPaginas = 0;
            for(int i = 0; i < trabajosProcesados.size(); i++){
                DocumentoImpresion d = trabajosProcesados.get(i);
                System.out.println((i + 1) + "\n[ID: " + d.getId() + "] " +d.getNombreDocumento()+ " | Sector: " +d.getSector()+ " | " +d.getPaginas()+ " pág(s).");
                totalPaginas += d.getPaginas();
            }
            System.out.println("\n- Total de documentos impresos: " +trabajosProcesados.size());
            System.out.println("- Total acumulado de páginas: " +totalPaginas);
        }
    }
}