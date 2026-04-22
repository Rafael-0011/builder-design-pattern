# 🏗️ Builder - Padrão de Projeto

Um exemplo prático e educativo do padrão de design **Builder** implementado em Java puro.

## 📚 O que é Builder?

O padrão **Builder** é um padrão de design criacional que permite construir objetos complexos passo a passo. Ele separa a construção de um objeto de sua representação, permitindo que o mesmo processo de construção crie diferentes representações.

Em outras palavras, em vez de criar um objeto com um construtor gigante com muitos parâmetros, você constrói o objeto chamando métodos de forma fluente e legível.

### 🎯 Problema que Resolve

Imagine que você quer criar uma classe `Computer` com muitos atributos (CPU, GPU, RAM, Storage, Monitor, Teclado, Mouse). Sem o padrão Builder, você teria:

```java
// ❌ Sem o padrão - Muitos construtores ou parâmetros
Computer computer = new Computer(
    "Intel i9", 
    "RTX 4090", 
    64, 
    2000, 
    "4K", 
    "Mecânico", 
    "Gaming"
);
// Qual é qual? Difícil de ler e manter!
```

**Com Builder, você constrói de forma legível:**

```java
// ✅ Com o padrão - Código legível e flexível
Computer computer = new Computer.Builder()
    .withCPU("Intel i9")
    .withGPU("RTX 4090")
    .withRAM(64)
    .withStorage(2000)
    .withMonitor("4K")
    .withKeyboard("Mecânico")
    .withMouse("Gaming")
    .build();
```

---

## 🏗️ Estrutura do Padrão

```
┌────────────────────────────────┐
│      Computer (Produto)        │
│  - cpu, gpu, ram, storage...   │
│  - Construtor privado          │
└────────────┬───────────────────┘
             │
             │ criado por
             ↓
┌────────────────────────────────┐
│   Computer.Builder (Builder)   │
│  - withCPU(): Builder          │
│  - withGPU(): Builder          │
│  - withRAM(): Builder          │
│  - build(): Computer           │
└────────────────────────────────┘
```

### 🔧 Componentes Principais

1. **Produto (Computer)**: A classe complexa a ser construída
2. **Builder (Computer.Builder)**: A classe responsável pela construção
3. **Métodos fluentes (with*)**: Retornam `this` para encadeamento
4. **build()**: Método final que retorna o objeto construído

---

## 💡 Quando Usar?

Use o padrão Builder quando:

✅ O objeto a ser criado tem muitos atributos opcionais  
✅ Você quer evitar um construtor com muitos parâmetros  
✅ Precisa de diferentes representações do mesmo objeto  
✅ Quer melhorar a legibilidade do código  
✅ Deseja construir objetos complexos passo a passo  

**Exemplos reais:**
- 🖥️ Configuração de computadores ou servidores
- 🏠 Construção de casas com diferentes opções
- 🍕 Configuração de pedidos (ex: Pizza com toppings)
- 📧 Construção de emails com múltiplos campos opcionais
- 🎮 Criação de personagens em jogos com vários atributos

---

## 🚀 Como Executar

### Requisitos
- Java 8 ou superior
- IDE (IntelliJ IDEA, Eclipse, Visual Studio Code com extensões Java)

### Passos

1. **Clone ou baixe o projeto**
```bash
git clone <seu-repositorio>
cd untitled
```

2. **Compile os arquivos Java**
```bash
javac src/*.java
```

3. **Execute a classe Main**
```bash
java -cp src Main
```

## 📤 Resultado Esperado

```
=== PADRÃO BUILDER ===

--- Computador Básico (com padrões) ---
Computer{cpu='Intel i5', gpu='Integrada', ram=8GB, storage=256GB, monitor='1080p', keyboard='Standard', mouse='Standard'}

--- Computador Gamer ---
Computer{cpu='Intel i9 12900K', gpu='NVIDIA RTX 4090', ram=64GB, storage=2000GB, monitor='4K 144Hz', keyboard='Mecânico RGB', mouse='Gaming Pro'}

--- Computador para Trabalho ---
Computer{cpu='Intel i7 12700', gpu='RTX 3060', ram=32GB, storage=512GB, monitor='2K UltraWide', keyboard='Ergonômico', mouse='Silencioso'}

--- Computador para Desenvolvimento ---
Computer{cpu='Intel i7 12700K', gpu='RTX 3070', ram=64GB, storage=1000GB, monitor='2K 27 polegadas', keyboard='Mecânico', mouse='Vertical'}

--- Computador Personalizado (parcialmente configurado) ---
Computer{cpu='AMD Ryzen 9 5950X', gpu='Integrada', ram=128GB, storage=256GB, monitor='1080p', keyboard='Standard', mouse='Standard'}

--- Vantagens do padrão Builder ---
✓ Código legível e fluente
✓ Fácil adicionar novos atributos
✓ Valores padrão automáticos
✓ Sem necessidade de múltiplos construtores
✓ Construção passo a passo
```

---

## 📁 Estrutura do Projeto

```
src/
├── Main.java                    # Demonstração do padrão
└── Computer.java               # Classe com Builder interno
```

---

## 🎓 Exemplo Prático no Código

```java
// 1. Criar um builder
Computer.Builder builder = new Computer.Builder();

// 2. Configurar os atributos (ordem não importa!)
builder.withCPU("Intel i9");
builder.withGPU("RTX 4090");
builder.withRAM(64);

// 3. Construir o objeto
Computer computer = builder.build();
```

**Ou de forma mais concisa (Method Chaining):**

```java
Computer computer = new Computer.Builder()
    .withCPU("Intel i9")
    .withGPU("RTX 4090")
    .withRAM(64)
    .withStorage(2000)
    .withMonitor("4K 144Hz")
    .build();
```

---

## ✨ Benefícios do Padrão

| Benefício | Descrição |
|-----------|-----------|
| 📖 **Legibilidade** | Código auto-explicativo e fácil de ler |
| 🔧 **Flexibilidade** | Construa apenas os atributos necessários |
| 🛡️ **Imutabilidade** | Objetos podem ser imutáveis após construção |
| 🚀 **Extensibilidade** | Fácil adicionar novos atributos opcionais |
| ✅ **Validação** | Validar no método build() antes de retornar |
| 🧪 **Testabilidade** | Fácil criar diferentes configurações para testes |

---

## 🔄 Fluxo de Execução

```
Main.java
  │
  ├─→ new Computer.Builder()
  │     └─→ Cria instância de Builder com valores padrão
  │
  ├─→ .withCPU("Intel i9")
  │     └─→ Define CPU e retorna this (Builder)
  │
  ├─→ .withGPU("RTX 4090")
  │     └─→ Define GPU e retorna this (Builder)
  │
  ├─→ .withRAM(64)
  │     └─→ Define RAM e retorna this (Builder)
  │
  └─→ .build()
        └─→ Cria new Computer(this) com valores configurados
```

---

## 🎁 Comparação: Antes e Depois

### ❌ Antes - Sem Builder

```java
// Múltiplos construtores - Code smell!
public class Computer {
    public Computer(String cpu) { ... }
    public Computer(String cpu, String gpu) { ... }
    public Computer(String cpu, String gpu, int ram) { ... }
    public Computer(String cpu, String gpu, int ram, int storage) { ... }
    // ... mais construtores!
}

// Uso confuso
Computer pc = new Computer("Intel i9", "RTX 4090", 64, 2000);
// Qual parâmetro é qual?
```

### ✅ Depois - Com Builder

```java
Computer pc = new Computer.Builder()
    .withCPU("Intel i9")
    .withGPU("RTX 4090")
    .withRAM(64)
    .withStorage(2000)
    .build();
// Código claro e auto-documentado!
```

---

## 📊 Comparação com Outros Padrões

| Padrão | Uso | Diferença |
|--------|-----|-----------|
| **Builder** | Construção de objetos complexos | Constrói UM objeto com múltiplas opções |
| **Factory Method** | Criação de um tipo de objeto | Cria UM tipo, sem muitas opções |
| **Abstract Factory** | Famílias de objetos relacionados | Cria FAMÍLIAS de produtos |
| **Singleton** | Instância única | Não lida com construção |

---

## 📝 Referências

- Gang of Four Design Patterns
- Refactoring Guru - Abstract Factory
- Design Patterns: Elements of Reusable Object-Oriented Software

---

## 👨‍💻 Tecnologias Utilizadas

- **Linguagem**: Java 8+
- **Paradigma**: Programação Orientada a Objetos
- **Padrão**: Builder (Creational Pattern)

---

## 📧 Feedback

Se este projeto foi útil para você, considere:
- ⭐ Dar uma estrela no GitHub
- 📢 Compartilhar no LinkedIn
- 💬 Deixar feedback e sugestões
- 🔄 Contribuir com melhorias

---

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

**Feito com ❤️ para aprender e ensinar Design Patterns**
