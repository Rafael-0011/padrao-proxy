import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * DocumentProxy é o proxy que controla o acesso a um RealDocument.
 * 
 * Responsabilidades do proxy:
 * 1. Controlar o acesso baseado em permissões (usuário autorizado)
 * 2. Fazer lazy loading do documento (carrega apenas quando necessário)
 * 3. Registrar auditoria de acesso
 * 4. Adicionar funcionalidades extras sem modificar o documento real
 */
public class DocumentProxy implements Document {
    private RealDocument realDocument;
    private String fileName;
    private String owner;
    private String userAutorizado;
    private int acessCount = 0;
    
    public DocumentProxy(String fileName, String owner, String userAutorizado) {
        this.fileName = fileName;
        this.owner = owner;
        this.userAutorizado = userAutorizado;
        // Lazy loading: o documento real não é criado até ser necessário
        this.realDocument = null;
    }
    
    /**
     * Registra o acesso no log de auditoria
     */
    private void registrarAcesso(String acao) {
        acessCount++;
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("🔐 [AUDITORIA] " + timestamp + " - Ação: " + acao + 
                         " | Usuário: " + userAutorizado + " | Acesso #" + acessCount);
    }
    
    /**
     * Verifica se o usuário tem permissão de acesso
     */
    private boolean temPermissao() {
        // Simples verificação de permissão
        // Em um sistema real, isso consultaria um banco de dados ou serviço de autenticação
        if (userAutorizado == null || userAutorizado.isEmpty()) {
            System.out.println("❌ ACESSO NEGADO: Usuário não autorizado!");
            registrarAcesso("ACESSO NEGADO");
            return false;
        }
        return true;
    }
    
    /**
     * Lazy loading: cria o documento real apenas quando necessário
     */
    private void garantirDocumentoCarregado() {
        if (realDocument == null) {
            System.out.println("⚠️  Documento ainda não foi carregado. Iniciando carregamento...");
            realDocument = new RealDocument(fileName, owner);
        }
    }
    
    @Override
    public void open() {
        if (!temPermissao()) {
            return;
        }
        
        registrarAcesso("ABRIR");
        garantirDocumentoCarregado();
        realDocument.open();
    }
    
    @Override
    public void display() {
        if (!temPermissao()) {
            return;
        }
        
        registrarAcesso("EXIBIR");
        garantirDocumentoCarregado();
        realDocument.display();
    }
    
    @Override
    public void close() {
        if (!temPermissao()) {
            return;
        }
        
        registrarAcesso("FECHAR");
        if (realDocument != null) {
            realDocument.close();
        }
    }
    
    /**
     * Método adicional do proxy: obter estatísticas
     */
    public void exibirEstatisticas() {
        System.out.println("\n📊 === ESTATÍSTICAS DE ACESSO ===");
        System.out.println("Documento: " + fileName);
        System.out.println("Proprietário: " + owner);
        System.out.println("Total de acessos: " + acessCount);
        System.out.println("Documento carregado na memória: " + (realDocument != null ? "Sim" : "Não"));
        System.out.println("================================\n");
    }
}

