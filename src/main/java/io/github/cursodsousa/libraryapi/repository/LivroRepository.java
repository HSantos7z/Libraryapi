package io.github.cursodsousa.libraryapi.repository;

import io.github.cursodsousa.libraryapi.model.Autor;
import io.github.cursodsousa.libraryapi.model.GeneroLivro;
import io.github.cursodsousa.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
    List<Livro> id(UUID id);

    // Query Method
    // select * from livro where id_autor = id
    List<Livro> findByAutor(Autor autor);

    // select * from livro where titulo = titulo
    List<Livro> findByTitulo(String titulo);

    // select * from livro where isbn = ?
    List<Livro> findByIsbn(String isbn);

    //select * from livro where titulo =? and preco =?
    List<Livro> findByTituloAndPreco(String titulo, BigDecimal preco);

    //select * from livro where titulo =? or isbn =?
    List<Livro> findByTituloOrIsbn(String titulo, String isbn);

    // select * from livro where data_publicacao between ? and ?
    List<Livro> findByDataPublicacaoBetween(LocalDate inicio, LocalDate fim);

    //JPQL -> referencia as entidades e as propriedadades
    // consulta os livros da tabela ordenados por titulo e preco
    @Query(" select l from Livro as l order by l.titulo, l.preco")
    List<Livro> listarTodosOrdenadoPorTituloAndPreco();

    // consulta os autores
    @Query(" select a from Livro l join l.autor a")
    List<Autor> listarAutoresDosLivros();

    // consulta os livros com nomes unicos
    @Query(" select distinct l.titulo from Livro l")
    List<String> listarNomeDiferentesLivros();

    //consulta os livros pelo genero quando os autores forem brasileiros
    // tres strings permite quebra de linha sem cocatenacao
    @Query("""
        select l.genero
        from Livro l
        join l.autor a
        where a.nacionalidade = 'Brasileira'
        order by l.genero
    """)
    List<String> listarGenerosAutoresBrasileiros();

    // Query com parametro - Named parameters
    // Anotacao(query :parametro) o ":" indica que ele vai pegar o parametro da anotacao
    @Query("select l from Livro l where l.genero = :genero order by :paramOrdenacao")
    List<Livro> findByGenero(
            @Param("genero") GeneroLivro generoLivro,
            @Param("paramOrdenacao") String nomePropriedade);

    // Query com parametro - Positional Parameters
    // Anotacao(query ?1) o "?n" indica que ele vai pegar o parametro
    @Query("select l from Livro l where l.genero = ?1 order by ?2")
    List<Livro> findByGeneroPositionalParameters(
            GeneroLivro generoLivro,
            String nomePropriedade);

    @Modifying // indica que a query vai modificar algo, e não apenas selecionar
    @Transactional // Abre uma transacao para executar update and delete
    @Query(" delete from Livro where genero = ?1")
    void deleteByGenero(GeneroLivro genero);

    // update sem where, apenas para fins educativos
    @Modifying
    @Transactional
    @Query( " update  Livro set dataPublicacao = ?1 " )
    void uptdateDataPublicacao(LocalDate novaData);

    boolean existsByAutor(Autor autor);
}
