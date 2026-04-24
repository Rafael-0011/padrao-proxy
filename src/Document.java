/**
 * Interface Document define o contrato para documentos.
 * Tanto a classe real quanto o proxy implementam esta interface.
 */
public interface Document {
    void open();
    void display();
    void close();
}

