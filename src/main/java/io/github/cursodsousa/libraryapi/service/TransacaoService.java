package io.github.cursodsousa.libraryapi.service;

import io.github.cursodsousa.libraryapi.model.Autor;
import io.github.cursodsousa.libraryapi.model.GeneroLivro;
import io.github.cursodsousa.libraryapi.model.Livro;
import io.github.cursodsousa.libraryapi.repository.AutorRepository;
import io.github.cursodsousa.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    //Essa anotação abre uma transação para o método
    @Transactional
    public void atualizacaoSemAtualizar(){
        var livro = livroRepository
                .findById(UUID.fromString("0f686cfb-dcc3-4674-a955-cf425c39d364"))
                .orElse(null);
        livro.setDataPublicacao(LocalDate.of(2024, 06, 01));

        // enquanto a transacao estiver aberta, é possivel alterar e salvar dados.
        // Nesse caso não foi necessário utilizar o .save(), já que os dados estavam em Managed, ou seja
        // em uma transação aberta
    }



    @Transactional
    public void executar(){

        // salva o autor
        Autor autor = new Autor();
        autor.setNome("Bárbara");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1970, 01, 31));

        autorRepository.save(autor);


        // salva o livro
        Livro livro = new Livro();
        livro.setIsbn("90997-84874");
        livro.setPreco(BigDecimal.valueOf(250));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setTitulo("Joinville");
        livro.setDataPublicacao(LocalDate.of(2010, 1, 2));

        livro.setAutor(autor);

        livroRepository.save(livro);

        if(autor.getNome().equals("Bárbara")){
            throw new RuntimeException("Rollback!");
        }

        /*
        * caso utilize o .saveAndFlush,
        * ele salva e manda para o banco de dados,
        * ocorre o RuntimeException,
        * e causa um rollback
         */
    }

}
