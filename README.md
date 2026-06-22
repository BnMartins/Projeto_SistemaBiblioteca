# 📚 Sistema Biblioteca — Biblioteca Nacional Bn

Sistema de gerenciamento de biblioteca desenvolvido em **Java**, com interface de linha de comando (CLI). Permite cadastrar usuários e livros, realizar empréstimos, consultar disponibilidade e calcular multas por atraso na devolução.

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Pré-requisitos](#-pré-requisitos)
- [Como Executar](#-como-executar)
- [Menu Principal](#-menu-principal)
- [Regras de Negócio](#-regras-de-negócio)
- [Modelo de Dados](#-modelo-de-dados)
- [Exemplo de Uso](#-exemplo-de-uso)
- [Melhorias Futuras](#-melhorias-futuras)
- [Licença](#-licença)

---

## 📖 Sobre o Projeto

O **Sistema Biblioteca** foi desenvolvido como projeto acadêmico para simular o funcionamento de uma biblioteca pública. O sistema opera em memória (sem banco de dados), utilizando coleções `ArrayList` para armazenar usuários, livros e empréstimos durante a execução.

A aplicação segue uma arquitetura em camadas simples, separando **domínio** (entidades) de **serviço** (regras de negócio) e **apresentação** (menu interativo no terminal).

---

## ✨ Funcionalidades

| Opção | Descrição |
|-------|-----------|
| **1** | Cadastrar usuário (nome + telefone com 11 dígitos) |
| **2** | Cadastrar livro (título, autor e categoria) |
| **3** | Criar empréstimo (associar usuário a um livro disponível) |
| **4** | Listar livros emprestados e verificar multas |
| **5** | Listar livros disponíveis na biblioteca |
| **6** | Devolver livro emprestado |
| **0** | Encerrar o sistema |

---

## 🛠 Tecnologias Utilizadas

- **Java** (JDK 8+)
- **java.time** — manipulação de datas (`LocalDate`, `ChronoUnit`)
- **IntelliJ IDEA** — IDE de desenvolvimento
- **Collections Framework** — `ArrayList` para persistência em memória

---

## 🏗 Arquitetura

```
┌─────────────────────────────────────┐
│         SistemaBibliotecaMain       │  ← Camada de Apresentação (CLI)
│              (Main)                 │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   UsuarioService │ LivroService      │  ← Camada de Serviço
│         EmprestimoService           │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│  Usuario │ Livro │ Emprestimo        │  ← Camada de Domínio
│  Pessoa (abstrata) │ CategoriaLivro  │
└─────────────────────────────────────┘
```

### Padrões aplicados

- **Herança:** `Usuario` estende a classe abstrata `Pessoa`
- **Enum:** `CategoriaLivro` define as categorias disponíveis
- **Separação de responsabilidades:** cada `Service` gerencia uma entidade

---

## 📁 Estrutura de Pastas

```
Projeto_SistemaBiblioteca/
├── src/
│   ├── Main/
│   │   └── SistemaBibliotecaMain.java   # Ponto de entrada e menu interativo
│   ├── dominio/
│   │   ├── Pessoa.java                  # Classe abstrata base
│   │   ├── Usuario.java                 # Usuário da biblioteca
│   │   ├── Livro.java                   # Entidade livro
│   │   ├── Emprestimo.java              # Registro de empréstimo
│   │   └── CategoriaLivro.java          # Enum de categorias
│   └── servico/
│       ├── UsuarioService.java          # CRUD de usuários
│       ├── LivroService.java            # CRUD de livros
│       └── EmprestimoService.java       # Empréstimos, devoluções e multas
├── .gitignore
├── Projeto_SistemaBiblioteca.iml
└── README.md
```

---

## ⚙ Pré-requisitos

- [JDK 8](https://www.oracle.com/java/technologies/downloads/) ou superior instalado
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recomendado) ou qualquer IDE Java
- Terminal com suporte a UTF-8 para exibição correta de acentos

Verifique a instalação do Java:

```bash
java -version
javac -version
```

---

## 🚀 Como Executar

### Via IntelliJ IDEA

1. Clone o repositório:
   ```bash
   git clone https://github.com/BnMartins/Projeto_SistemaBiblioteca.git
   ```
2. Abra o projeto no IntelliJ IDEA (`File → Open → Projeto_SistemaBiblioteca.iml`)
3. Navegue até `src/Main/SistemaBibliotecaMain.java`
4. Clique com o botão direito → **Run 'SistemaBibliotecaMain.main()'**

### Via linha de comando

```bash
cd Projeto_SistemaBiblioteca/src

# Compilar
javac -encoding UTF-8 Main/SistemaBibliotecaMain.java dominio/*.java servico/*.java

# Executar
java -encoding UTF-8 Main.SistemaBibliotecaMain
```

> **Nota:** Use `-encoding UTF-8` para garantir que caracteres acentuados sejam compilados e exibidos corretamente.

---

## 🖥 Menu Principal

Ao iniciar, o sistema exibe:

```
============= Biblioteca Nacional Bn =============
1 - Cadastrar Usuario
2 - Cadastrar Livro
3 - Criar Emprestimo
4 - Livros Emprestados
5 - Livros Disponíveis
6 - Devolver Livro
0 - Sair
====================================================
Qual opção deseja realizar?
```

---

## 📐 Regras de Negócio

### Usuários
- Nome não pode ser vazio
- Telefone deve conter **exatamente 11 dígitos numéricos**
- Não é permitido cadastrar usuários com o mesmo ID ou telefone

### Livros
- Título e autor são obrigatórios
- Categorias disponíveis: **Romance**, **Ficção**, **Terror**, **Tecnologia**
- Não é permitido cadastrar livros com o mesmo título
- Todo livro inicia como **disponível**

### Empréstimos
- Só é possível emprestar livros **disponíveis**
- A data do empréstimo é registrada automaticamente (`LocalDate.now()`)
- Ao emprestar, o livro fica indisponível; ao devolver, volta a ficar disponível

### Multas
- Prazo padrão de devolução: **7 dias**
- Após o prazo, multa de **R$ 2,00 por dia** de atraso
- Fórmula: `multa = (dias_decorridos - 7) × 2.0`
- Multas podem ser consultadas na opção **4 — Livros Emprestados**

---

## 🗂 Modelo de Dados

### Pessoa (abstrata)
| Atributo | Tipo   | Descrição        |
|----------|--------|------------------|
| id       | int    | Identificador    |
| nome     | String | Nome da pessoa   |

### Usuario (extends Pessoa)
| Atributo  | Tipo   | Descrição                    |
|-----------|--------|------------------------------|
| telefone  | String | Telefone com 11 dígitos      |

### Livro
| Atributo    | Tipo            | Descrição              |
|-------------|-----------------|------------------------|
| id          | int             | Identificador          |
| titulo      | String          | Título do livro        |
| autor       | String          | Nome do autor          |
| categoria   | CategoriaLivro  | Categoria (enum)       |
| disponivel  | boolean         | Status de disponibilidade |

### Emprestimo
| Atributo        | Tipo        | Descrição                    |
|-----------------|-------------|------------------------------|
| id              | int         | Identificador                |
| usuario         | Usuario     | Usuário que pegou emprestado |
| livro           | Livro       | Livro emprestado             |
| dataEmprestimo  | LocalDate   | Data do empréstimo           |
| dataDevolucao   | LocalDate   | Data da devolução            |
| devolvido       | boolean     | Se já foi devolvido          |

### CategoriaLivro (enum)
`ROMANCE` · `FICCAO` · `TERROR` · `TECNOLOGIA`

---

## 💡 Exemplo de Uso

```
1. Cadastre um usuário:
   Nome: Maria Silva
   Telefone: 11987654321

2. Cadastre um livro:
   Título: Dom Casmurro
   Autor: Machado de Assis
   Categoria: 1 (Romance)

3. Crie um empréstimo:
   ID do Usuário: 1
   ID do Livro: 1

4. Consulte livros emprestados (opção 4)

5. Devolva o livro (opção 6)
```

---

## 🔮 Melhorias Futuras

- [ ] Persistência em arquivo ou banco de dados (MySQL, SQLite)
- [ ] Interface gráfica (JavaFX ou Swing)
- [ ] Validação de CPF para usuários
- [ ] Relatórios de empréstimos por período
- [ ] Limite de empréstimos simultâneos por usuário
- [ ] Testes unitários com JUnit
- [ ] API REST com Spring Boot

---

## 📄 Licença

Este projeto é de uso educacional. Sinta-se livre para estudar, modificar e distribuir.

---

<p align="center">
  Desenvolvido com ☕ Java — Projeto acadêmico CEV
</p>
