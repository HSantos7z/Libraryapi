package io.github.cursodsousa.libraryapi.repository;

import io.github.cursodsousa.libraryapi.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TransacoesTest {

    @Autowired
    TransacaoService transacaoService;
    /**
     * Commit -> confirmar as alterações
     * Rollback -> desfazer as alterações
     */

    @Test
    void transacoesTest(){
        transacaoService.executar();
    }

    @Test
    void transacoesEstadoManaged(){
        transacaoService.atualizacaoSemAtualizar();
    }
}
