
package br.edu.unoesc.koda.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.BibliotecaRepository;

/** Consulta a biblioteca de jogos pertencentes a cada cliente. */
@Service
public class BibliotecaService {

    private final BibliotecaRepository repository;

    public BibliotecaService(
            BibliotecaRepository repository) {

        this.repository = repository;
    }

    /** Retorna apenas as compras do usuário identificado pelo JWT. */
    public List<Jogo> listarJogos(Long usuarioId) {

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        return repository.listarPorUsuario(usuarioId);
    }
}
