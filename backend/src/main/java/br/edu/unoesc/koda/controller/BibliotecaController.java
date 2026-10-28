
package br.edu.unoesc.koda.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.service.BibliotecaService;

/**
 * Controlador REST responsavel pela biblioteca
 * de jogos digitais dos clientes do KODA.
 *
 * Disponibiliza uma rota para consultar
 * os jogos adquiridos pelo cliente autenticado.
 *
 * Utiliza o BibliotecaService para recuperar
 * os jogos registrados no PostgreSQL.
 *
 * A identidade do usuario e obtida diretamente
 * do token JWT validado pelo Spring Security.
 *
 * Dessa forma, cada cliente pode consultar
 * somente os jogos de sua propria biblioteca.
 *
 * As permissoes de acesso sao definidas
 * na configuracao de seguranca da aplicacao.
 */
@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {

    private final BibliotecaService service;

    /**
     * Inicializa o controlador da biblioteca.
     *
     * O servico e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param service servico responsavel
     *                pelas consultas a biblioteca
     */
    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }

    /**
     * Consulta a biblioteca do cliente autenticado.
     *
     * Endpoint: GET /api/biblioteca.
     *
     * O Spring Security valida o token JWT
     * antes de permitir o acesso a rota.
     *
     * O identificador do cliente e recuperado
     * do campo subject do token JWT.
     *
     * Em seguida, o BibliotecaService consulta
     * os jogos adquiridos pelo usuario
     * no banco de dados PostgreSQL.
     *
     * A resposta apresenta os jogos encontrados,
     * incluindo identificador, titulo, descricao,
     * preco, imagem e categorias.
     *
     * Caso o cliente nao possua jogos adquiridos,
     * a API retorna uma lista vazia.
     *
     * O acesso sem autenticacao e bloqueado
     * pelo Spring Security com HTTP 401.
     *
     * Usuarios sem o perfil CLIENTE recebem
     * HTTP 403 quando autenticados.
     *
     * @param jwt token do cliente autenticado
     *            e validado pelo Spring Security
     * @return HTTP 200 com a lista de jogos
     *         pertencentes a biblioteca do cliente
     */
    @GetMapping
    public ResponseEntity<List<Jogo>> minhaBiblioteca(
            @AuthenticationPrincipal Jwt jwt) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        List<Jogo> jogos = service.listarJogos(usuarioId);

        return ResponseEntity.ok(jogos);
    }
}
