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

@Service
public class TrasansacoService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void executar(){

        // salva o autor
        Autor autor = new Autor();
        autor.setNome("Leonardo");
        autor.setNacionalidade("Brasileiro");
        autor.setData_nascimento(LocalDate.of(1970, 01, 31));

        autorRepository.save(autor);


        // salva o livro
        Livro livro = new Livro();
        livro.setIsbn("90557-84874");
        livro.setPreco(BigDecimal.valueOf(150));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setTitulo("Santa Catarina");
        livro.setDataPublicacao(LocalDate.of(2010, 1, 2));

        livro.setAutor(autor);

        livroRepository.save(livro);

        if(autor.getNome().equals("Leonardo")){
            throw new RuntimeException("Rollback!");
        }
    }

}
