
package br.edu.unoesc.koda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;

/**
 * Servico responsavel pelas consultas ao catalogo
 * de jogos digitais da plataforma KODA.
 *
 * Integra a camada de controle da aplicacao
 * com o repositorio de jogos.
 *
 * Permite listar os jogos ativos cadastrados
 * no PostgreSQL e consultar um jogo especifico
 * por meio de seu identificador.
 *
 * A classe utiliza a anotacao Service do Spring
 * para disponibilizar suas funcionalidades
 * por meio da injecao de dependencias.
 */
@Service
public class JogoService {

    private final JogoRepository repository;

    /**
     * Inicializa o servico de jogos.
     *
     * O repositorio e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param repository repositorio responsavel
     *                   pelas consultas ao catalogo
     */
    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    /**
     * Lista os jogos ativos disponiveis no catalogo.
     *
     * Solicita ao repositorio os jogos cadastrados
     * no PostgreSQL que possuem status ativo.
     *
     * Os resultados sao organizados em ordem
     * alfabetica pelo titulo do jogo.
     *
     * @return lista de jogos ativos do catalogo
     *         ou lista vazia caso nao existam jogos
     */
    public List<Jogo> listar() {
        return repository.listarAtivos();
    }

    /**
     * Busca um jogo ativo pelo identificador.
     *
     * Solicita ao repositorio a consulta do jogo
     * correspondente ao identificador informado.
     *
     * Caso o jogo nao exista ou esteja inativo,
     * o repositorio retorna um Optional vazio.
     *
     * @param id identificador do jogo consultado
     * @return Optional contendo o jogo encontrado
     *         ou Optional vazio quando nao existir
     */
    public Optional<Jogo> buscarPorId(long id) {
        return repository.buscarAtivoPorId(id);
    }
}
