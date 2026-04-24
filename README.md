# Padrão Proxy - Design Patterns em Java ☑️

## 📌 Visão Geral

Este é um projeto educacional que demonstra a implementação do **Padrão Structural Design Pattern - Proxy** em Java. O projeto usa um exemplo prático e realista de um sistema de controle de acesso a documentos, mostrando como o padrão Proxy pode ser aplicado para adicionar camadas de segurança, auditoria e lazy loading.

## 🎯 O que é o Padrão Proxy?

O padrão **Proxy** é um padrão de design estrutural que fornece um **substituto ou marcador de posição** para outro objeto, permitindo controlar o acesso a ele. Em outras palavras, o proxy atua como intermediário entre o cliente e o objeto real.

### Casos de Uso Comuns:
- ✅ **Lazy Loading**: Criar o objeto real apenas quando necessário
- ✅ **Controle de Acesso**: Verificar permissões antes de acessar
- ✅ **Logging/Auditoria**: Registrar tentativas de acesso
- ✅ **Cache**: Armazenar resultados para acessos futuros
- ✅ **Acesso Remoto**: Acessar objetos em outros servidores

## 📁 Estrutura do Projeto

```
untitled/
├── src/
│   ├── Document.java          # Interface que define o contrato
│   ├── RealDocument.java      # Classe real (objeto custoso)
│   ├── DocumentProxy.java     # Proxy com controle de acesso
│   └── Main.java              # Classe principal com exemplos
├── README.md                  # Este arquivo
└── linkedin_post.txt          # Post para LinkedIn
```

## 📋 Componentes do Projeto

### 1. **Document.java** (Interface)
Define o contrato que será implementado tanto pelo documento real quanto pelo proxy:
```java
public interface Document {
    void open();
    void display();
    void close();
}
```

### 2. **RealDocument.java** (Objeto Real)
Representa um documento custoso (simula leitura de disco/rede):
- Carregamento demorado (1 segundo)
- Operações de manipulação do documento
- Não possui lógica de segurança

### 3. **DocumentProxy.java** (Proxy)
Intermediário que controla o acesso ao RealDocument:
- **Lazy Loading**: Cria o documento apenas quando necessário
- **Controle de Acesso**: Verifica permissões do usuário
- **Auditoria**: Registra timestamp, usuário e tipo de ação
- **Contador de Acessos**: Mantém estatísticas de uso
- **Método Adicional**: `exibirEstatisticas()` só existe no proxy

### 4. **Main.java** (Demonstração)
Executa 3 cenários práticos:

#### Cenário 1: Usuário Autorizado ✅
```
Usuário: joao.silva
Resultado: Acesso concedido com registro de auditoria
```

#### Cenário 2: Usuário Não Autorizado ❌
```
Usuário: (vazio)
Resultado: Acesso negado, documento não é carregado
```

#### Cenário 3: Múltiplos Documentos
```
Dois documentos diferentes com rastreamento independente
```

## 🚀 Como Executar

### Pré-requisitos
- Java 8 ou superior
- Terminal/Prompt de Comando

### Passos para Compilar e Executar

1. **Navegue até o diretório src:**
```bash
cd src
```

2. **Compile todos os arquivos Java:**
```bash
javac *.java
```

3. **Execute a classe Main:**
```bash
java Main
```

### Saída Esperada
O programa exibirá:
- 🎯 Demonstração com usuário autorizado
- ❌ Demonstração com usuário negado
- 📄 Demonstração com múltiplos documentos
- 📊 Estatísticas de acesso e resumo do padrão

## 💡 Benefícios do Padrão Proxy

| Benefício | Descrição |
|-----------|-----------|
| **Lazy Loading** | Documentos carregam apenas quando necessário (economiza memória) |
| **Controle de Acesso** | Verifica permissões antes de permitir qualquer operação |
| **Auditoria** | Registra automaticamente todas as tentativas de acesso |
| **Transparência** | Cliente usa a mesma interface (Document) |
| **Separação de Responsabilidades** | RealDocument não precisa saber de segurança |
| **Funcionalidades Adicionais** | Proxy pode adicionar métodos sem modificar o objeto real |

## 🔄 Fluxo de Execução

```
Cliente cria DocumentProxy
         ↓
Cliente chama open()
         ↓
Proxy verifica permissões
         ↓
Se autorizado:
  - Registra auditoria
  - Carrega RealDocument (primeira vez)
  - Chama open() no RealDocument
         ↓
Se não autorizado:
  - Registra tentativa negada
  - RealDocument nunca é criado
```

## 📊 Exemplo Prático de Saída

```
🎯 CENÁRIO 1: Acesso com usuário AUTORIZADO

Tentativa 1: Abrindo documento...
🔐 [AUDITORIA] 14:30:45 - Ação: ABRIR | Usuário: joao.silva | Acesso #1
⚠️  Documento ainda não foi carregado. Iniciando carregamento...
⏳ Carregando documento: relatorio_financeiro_2026.pdf (operação custosa)
✓ Documento relatorio_financeiro_2026.pdf carregado com sucesso!
📂 Abrindo documento: relatorio_financeiro_2026.pdf
   Proprietário: Gerente de Projetos

Tentativa 2: Exibindo conteúdo...
🔐 [AUDITORIA] 14:30:46 - Ação: EXIBIR | Usuário: joao.silva | Acesso #2
📄 Exibindo conteúdo do documento: relatorio_financeiro_2026.pdf
   Este é um documento importante pertencente a Gerente de Projetos

...
```

## 🎓 Conceitos Aprendidos

1. **Padrão Proxy**: Como implementar um intermediário
2. **Lazy Loading**: Criar objetos sob demanda
3. **Controle de Acesso**: Verificar permissões
4. **Logging/Auditoria**: Registrar eventos
5. **Interfaces**: Implementação consistente de contratos
6. **Encapsulamento**: Proteger a implementação real

## 📝 Diferença: Com vs Sem Proxy

### SEM PROXY:
```java
// Documento carregado imediatamente (custoso!)
Document doc = new RealDocument("arquivo.pdf", "Gerente");
// Sem controle de acesso
// Sem auditoria
// Sem lazy loading
```

### COM PROXY:
```java
// Documento carregado apenas quando necessário
Document doc = new DocumentProxy("arquivo.pdf", "Gerente", "joao.silva");
// Com controle de acesso ✅
// Com auditoria ✅
// Com lazy loading ✅
```

## 🔒 Segurança

Este projeto é apenas educacional e demonstra o conceito. Em um sistema real:
- Permissões viriam de um banco de dados
- Auditoria seria persistida
- Comunicação seria criptografada
- Logs seriam centralizados

## 📚 Recursos Adicionais

- **Gang of Four (GoF)**: "Design Patterns - Elements of Reusable Object-Oriented Software"
- **Refactoring Guru**: https://refactoring.guru/design-patterns/proxy
- **Head First Design Patterns**: Livro didático recomendado

## ✨ Características

- ✅ Código Java puro (sem frameworks)
- ✅ Comentários explicativos detalhados
- ✅ Exemplos práticos e realistas
- ✅ Demonstração clara do padrão
- ✅ Fácil de entender e expandir

## 🔧 Possíveis Extensões

1. Adicionar diferentes tipos de proxies (caching, logging, validação)
2. Implementar sistema de permissões mais complexo
3. Adicionar persistência de auditoria
4. Criar proxy para acesso remoto (RMI)
5. Implementar proxy com sincronização (thread-safe)

## 📄 Licença

Este projeto é de código aberto e pode ser usado livremente para fins educacionais.

## 👨‍💻 Autor

Projeto criado para fins educacionais de Design Patterns em Java.

---

**Aprenda com o Padrão Proxy e aplique em seus projetos reais!** 🚀

