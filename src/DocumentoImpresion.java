public class DocumentoImpresion {
    //Atributos finales para garantizar que los datos del documento no se alteren una vez creado
    private final String id;
    private final String nombreDocumento;
    private final String sector;
    private final int paginas;
    //Constructor para inicializar el documento de impresión
    public DocumentoImpresion(String id, String nombreDocumento, String sector, int paginas){
        this.id = id;
        this.nombreDocumento = nombreDocumento;
        this.sector = sector;
        this.paginas = paginas;
    }
    //Metodos getters (Solo lectura)
    public String getId() {
        return id;
    }
    public String getNombreDocumento() {
        return nombreDocumento;
    }
    public String getSector() {
        return sector;
    }
    public int getPaginas() {
        return paginas;
    }
}