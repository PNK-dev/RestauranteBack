package sumatoria.backexamen.exception;

/**
 * Excepción personalizada para recursos no encontrados
 * Se lanza cuando no se encuentra una entidad en la base de datos
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Constructor con mensaje personalizado
     * @param message Mensaje descriptivo del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
