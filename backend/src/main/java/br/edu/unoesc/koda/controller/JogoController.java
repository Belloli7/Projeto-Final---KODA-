
package br.edu.unoesc.koda.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.service.JogoService;

/**
 * Controlador REST responsavel pelo catalogo
 * de jogos digitais da plataforma KODA.
 *
 * Disponibiliza endpoints para verificar
 * o funcionamento da API, listar jogos ativos
 * e consultar jogos pelo identificador.
 *
 * Utiliza o JogoService para realizar
 * as consultas ao catalogo armazenado
 * no banco de dados PostgreSQL.
 *
 * As rotas de consulta do catalogo sao publicas,
 * conforme as regras definidas no Spring Security.
 *
 * O sistema tambem possui funcionalidades
 * de autenticacao JWT, compras, pagamentos
 * simulados e biblioteca de jogos, implementadas
 * em outros controladores.
 *
 * O acesso CORS e permitido para os enderecos
 * locais utilizados nos testes do frontend.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
})
public class JogoController {

    private final JogoService service;

    /**
     * Inicializa o controlador de jogos.
     *
     * O servico e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param service servico responsavel
     *                pelas consultas ao catalogo
     */
    public JogoController(JogoService service) {
        this.service = service;
    }

    /**
     * Verifica se a API KODA esta respondendo.
     *
     * Endpoint: GET /api/health.
     *
     * Retorna informacoes simples para confirmar
     * que a aplicacao esta em funcionamento.
     *
     * A resposta apresenta o status ok
     * e o nome do sistema KODA.
     *
     * Este metodo nao verifica diretamente
     * a disponibilidade do banco de dados.
     *
     * @return mapa contendo o status da API
     *         e o nome da plataforma
     */
    @GetMapping("/health")
    public Map<String, String> health() {

        return Map.of(
                "status", "ok",
                "sistema", "KODA"
        );
    }

    /**
     * Lista os jogos ativos do catalogo KODA.
     *
     * Endpoint: GET /api/jogos.
     *
     * Utiliza o JogoService para recuperar
     * os jogos cadastrados no PostgreSQL.
     *
     * Os jogos sao apresentados em ordem
     * alfabetica pelo titulo.
     *
     * A resposta inclui identificador,
     * titulo, descricao, preco, imagem
     * e categorias de cada jogo.
     *
     * @return lista de jogos ativos do catalogo
     *         ou lista vazia quando nao houver jogos
     */
    @GetMapping("/jogos")
    public List<Jogo> listarJogos() {

        return service.listar();
    }

    /**
     * Consulta um jogo ativo pelo identificador.
     *
     * Endpoint: GET /api/jogos/{id}.
     *
     * Recebe o identificador informado na URL
     * e solicita ao JogoService a consulta
     * do jogo correspondente.
     *
     * Quando o jogo e encontrado,
     * retorna HTTP 200 com seus dados.
     *
     * Quando o jogo nao existe ou esta inativo,
     * retorna HTTP 404.
     *
     * @param id identificador do jogo consultado
     * @return HTTP 200 com os dados do jogo
     *         ou HTTP 404 quando nao encontrado
     */
    @GetMapping("/jogos/{id}")
    public ResponseEntity<Jogo> buscarJogo(
            @PathVariable long id) {

        return ResponseEntity.of(
                service.buscarPorId(id)
        );
    }
}
