/**
 * Classe Main que demonstra o padrão Proxy
 *
 * O padrão Proxy fornece um substituto para outro objeto para controlar o acesso a ele.
 *
 * Benefícios:
 * 1. Lazy Loading: o documento real é criado apenas quando necessário
 * 2. Controle de Acesso: o proxy verifica permissões antes de acessar
 * 3. Auditoria: registra todos os acessos
 * 4. Separação de Responsabilidades: o documento não precisa saber sobre segurança
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   DEMONSTRAÇÃO DO PADRÃO PROXY - Design Pattern      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        // ===== CENÁRIO 1: Usuário autorizado =====
        System.out.println("🎯 CENÁRIO 1: Acesso com usuário AUTORIZADO\n");

        Document documentoAutorizado = new DocumentProxy(
            "relatorio_financeiro_2026.pdf",
            "Gerente de Projetos",
            "joao.silva"
        );

        System.out.println("Tentativa 1: Abrindo documento...");
        documentoAutorizado.open();

        System.out.println("\nTentativa 2: Exibindo conteúdo...");
        documentoAutorizado.display();

        System.out.println("\nTentativa 3: Exibindo novamente (já está carregado, sem delay)...");
        documentoAutorizado.display();

        System.out.println("\nTentativa 4: Fechando documento...");
        documentoAutorizado.close();

        // Exibir estatísticas
        ((DocumentProxy) documentoAutorizado).exibirEstatisticas();


        // ===== CENÁRIO 2: Usuário não autorizado =====
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║         CENÁRIO 2: Acesso com usuário NÃO AUTORIZADO   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        Document documentoNaoAutorizado = new DocumentProxy(
            "senha_banco_dados.txt",
            "Administrador",
            "" // Usuário vazio = não autorizado
        );

        System.out.println("Tentativa 1: Abrindo documento...");
        documentoNaoAutorizado.open();

        System.out.println("\nTentativa 2: Exibindo conteúdo...");
        documentoNaoAutorizado.display();

        System.out.println("\nTentativa 3: Fechando documento...");
        documentoNaoAutorizado.close();

        // Exibir estatísticas
        ((DocumentProxy) documentoNaoAutorizado).exibirEstatisticas();


        // ===== CENÁRIO 3: Múltiplos documentos =====
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║      CENÁRIO 3: Múltiplos documentos com Proxy        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        Document contrato = new DocumentProxy(
            "contrato_cliente_xyz.docx",
            "Diretor Legal",
            "maria.oliveira"
        );

        Document planEstrategico = new DocumentProxy(
            "plano_estrategico_2026.pptx",
            "CEO",
            "maria.oliveira"
        );

        System.out.println("Acessando primeiro documento:");
        contrato.open();
        contrato.display();

        System.out.println("\nAcessando segundo documento:");
        planEstrategico.open();
        planEstrategico.display();

        System.out.println("\nFechando documentos:");
        contrato.close();
        planEstrategico.close();

        ((DocumentProxy) contrato).exibirEstatisticas();
        ((DocumentProxy) planEstrategico).exibirEstatisticas();


        // ===== RESUMO DO PADRÃO =====
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           RESUMO: O PADRÃO PROXY NA PRÁTICA            ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        System.out.println("✅ O padrão Proxy forneceu:");
        System.out.println("   1. LAZY LOADING: Documentos carregam apenas quando necessário");
        System.out.println("   2. CONTROLE DE ACESSO: Verifica permissões antes de acessar");
        System.out.println("   3. AUDITORIA: Registra todas as tentativas de acesso");
        System.out.println("   4. TRANSPARÊNCIA: Cliente usa a mesma interface (Document)");
        System.out.println("   5. FUNCIONALIDADES ADICIONAIS: Estatísticas sem modificar RealDocument");
        System.out.println("\n✅ Sem o Proxy, o RealDocument seria criado imediatamente");
        System.out.println("   e não haveria controle de acesso ou auditoria!");
    }
}

