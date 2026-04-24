/**
 * RealDocument é a classe que representa um documento real.
 * Este é o objeto custoso que queremos proteger com um proxy.
 */
public class RealDocument implements Document {
    private String fileName;
    private String owner;
    
    public RealDocument(String fileName, String owner) {
        this.fileName = fileName;
        this.owner = owner;
        loadDocument();
    }
    
    // Simulando um carregamento custoso de documento (leitura de disco/rede)
    private void loadDocument() {
        System.out.println("⏳ Carregando documento: " + fileName + " (operação custosa)");
        try {
            Thread.sleep(1000); // Simula operação demorada
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("✓ Documento " + fileName + " carregado com sucesso!");
    }
    
    @Override
    public void open() {
        System.out.println("📂 Abrindo documento: " + fileName);
        System.out.println("   Proprietário: " + owner);
    }
    
    @Override
    public void display() {
        System.out.println("📄 Exibindo conteúdo do documento: " + fileName);
        System.out.println("   Este é um documento importante pertencente a " + owner);
    }
    
    @Override
    public void close() {
        System.out.println("📋 Fechando documento: " + fileName);
    }
}

