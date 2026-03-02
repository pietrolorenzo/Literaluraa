# Literalura

Literalura é uma aplicação Java/Spring Boot que consome dados de livros e autores da API **Gutendex** e os armazena em um banco de dados. O projeto trata casos de campos nulos, títulos desconhecidos e idiomas não informados, garantindo consistência nos dados.

---

## Funcionalidades

- Consumir livros e autores da API Gutendex.
- Persistir livros e autores no banco de dados.
- Tratar campos nulos, títulos ausentes e idiomas desconhecidos.
- Evitar duplicidade no banco (`existsByTituloAndAutor`).
- Contagem de downloads de cada livro.
- Suporte a múltiplos idiomas e temas de livros.

---

## Tecnologias

- Java 17+
- Spring Boot 3+
- Spring Data JPA
- Hibernate
- Banco de dados Postgres (ou outro de sua escolha)
- Jackson (para JSON)

---

## Estrutura do Projeto


src/main/java/br/com/alura/Literalura/
│
├── DTO/
│ ├── AuthorDTO.java # Dados do autor
│ ├── DadosBook.java # Dados do livro
│
├── model/
│ ├── Book.java # Entidade Book
│ └── Author.java # Entidade Author
│
├── repository/
│ ├── BookRepository.java # Interface JPA para Book
│ └── AuthorRepository.java # Interface JPA para Author
│
├── service/
│ └── LivroService.java # Lógica de persistência e tratamento
│
└── GutendexApplication.java # Classe principal Spring Boot


---

## Configuração

1. Clonar o repositório:

```bash
git clone <URL_DO_REPO>
cd literalura
```

Configurar o application.properties:

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true

Build e execução:

./mvnw clean install
./mvnw spring-boot:run
Tratamento de Campos Nulos

Título: se null, substituído por "Desconhecido".

Idioma: se não informado, substituído por "Desconhecido".

Autor: se a lista estiver vazia, ignora a persistência.

Contagem de downloads: se null, definida como 0.

Exemplo no DTO DadosBook:

book.setTitulo(bookDTO.getTitulo() != null ? bookDTO.getTitulo() : "Desconhecido");
book.setLinguagem(bookDTO.getLinguagem() != null && !bookDTO.getLinguagem().isEmpty() ?
        bookDTO.getLinguagem().get(0) : "Desconhecido");
book.setContagemDeDownloads(bookDTO.getContagemDeDownload() != null ?
        bookDTO.getContagemDeDownload() : 0);
Exemplo de Uso
DadosBook bookDTO = apiService.buscarLivroPorId(12345);

Author author = authorRepository.findByNome(bookDTO.getAutor().get(0).getName())
        .orElseGet(() -> {
            Author a = new Author();
            a.setNome(bookDTO.getAutor().get(0).getName());
            return authorRepository.save(a);
        });

if (!bookRepository.existsByTituloAndAutor(bookDTO.getTitulo(), author)) {
    Book book = new Book();
    book.setTitulo(bookDTO.getTitulo());
    book.setAutor(author);
    book.setLinguagem(bookDTO.getLinguagem() != null && !bookDTO.getLinguagem().isEmpty() ?
            bookDTO.getLinguagem().get(0) : "Desconhecido");
    book.setContagemDeDownloads(bookDTO.getContagemDeDownload() != null ?
            bookDTO.getContagemDeDownload() : 0);
    bookRepository.save(book);
}
Melhorias Futuras:

-Suporte a múltiplos autores por livro.
-Persistir todos os idiomas e temas.
-Criação de endpoints REST para consultar livros e autores.
-Integração com frontend para exibição de livros.
