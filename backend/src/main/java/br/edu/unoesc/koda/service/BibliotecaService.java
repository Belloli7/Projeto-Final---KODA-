
package br.edu.unoesc.koda.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.BibliotecaRepository;

/**
 * Servico responsavel pelas regras de negocio
 * da biblioteca de jogos da plataforma KODA.
 *
 * Permite consultar os jogos digitais adquiridos
 * pelos clientes por meio de compras realizadas
 * e aprovadas no sistema.
 *
 * Realiza a validacao do identificador do usuario
 * antes de consultar os dados no PostgreSQL.
 *
 * Utiliza o BibliotecaRepository para recuperar
 * os jogos associados a cada cliente.
 *
 * A identificacao do usuario autenticado ocorre
 * na camada Controller, por meio do token JWT
 * validado pelo Spring Security.
 */
@Service
public class BibliotecaService {

    private final BibliotecaRepository repository;

    /**
     * Inicializa o servico da biblioteca.
     *
     * O repositorio e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param repository repositorio responsavel
     *                   pela consulta dos jogos
     *                   adquiridos pelos clientes
     */
    public BibliotecaService(
            BibliotecaRepository repository) {

        this.repository = repository;
    }

    /**
     * Consulta os jogos adquiridos por um cliente
     * da plataforma KODA.
     *
     * Inicialmente, verifica se o identificador
     * do usuario foi informado corretamente
     * e se apresenta um valor positivo.
     *
     * Em seguida, solicita ao repositorio
     * os jogos registrados na biblioteca
     * do cliente informado.
     *
     * A consulta retorna as informacoes
     * dos jogos, incluindo identificador,
     * titulo, descricao, preco, imagem
     * e categorias.
     *
     * O identificador do usuario deve ser
     * obtido do token JWT validado pelo
     * Spring Security na camada Controller.
     *
     * @param usuarioId identificador do cliente
     *                  autenticado na plataforma
     * @return lista de jogos adquiridos pelo
     *         cliente ou lista vazia quando
     *         nao houver jogos na biblioteca
     * @throws IllegalArgumentException quando
     *         o identificador do usuario for
     *         nulo ou menor ou igual a zero
     */
    public List<Jogo> listarJogos(Long usuarioId) {

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        return repository.listarPorUsuario(usuarioId);
    }
}
