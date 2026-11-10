package br.edu.unoesc.koda.controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;

import javax.imageio.ImageIO;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import br.edu.unoesc.koda.service.PixDemonstrativoService;
import br.edu.unoesc.koda.service.PixDemonstrativoService.NovoPix;

/**
 * Exibe um QR Code escaneavel com link de confirmacao de compra ficticia.
 * Nao envolve infraestrutura PIX real, chaves, bancos ou dinheiro.
 */
@RestController
public class PixDemonstrativoController {

    private final PixDemonstrativoService service;

    /** @param service gerenciador temporario das simulacoes PIX. */
    public PixDemonstrativoController(PixDemonstrativoService service) {
        this.service = service;
    }

    /**
     * Cria QR escaneavel para pedido do cliente autenticado.
     * @param pedidoId pedido ainda aberto
     * @param jwt credenciais do comprador
     * @return URL e imagem PNG em base64 para exibicao pelo React
     */
    @PostMapping("/api/pedidos/{pedidoId}/pix-demo")
    public ResponseEntity<Map<String, Object>> criar(
            @PathVariable Long pedidoId, @AuthenticationPrincipal Jwt jwt) {
        NovoPix pix = service.criar(pedidoId, Long.valueOf(jwt.getSubject()));
        try {
            BitMatrix matriz = new QRCodeWriter().encode(
                    pix.url(), BarcodeFormat.QR_CODE, 320, 320,
                    Map.of(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M,
                           EncodeHintType.MARGIN, 3));
            BufferedImage imagem = new BufferedImage(
                    matriz.getWidth(), matriz.getHeight(), BufferedImage.TYPE_INT_RGB);
            for (int y = 0; y < matriz.getHeight(); y++) {
                for (int x = 0; x < matriz.getWidth(); x++) {
                    imagem.setRGB(x, y, matriz.get(x, y) ? 0x14101B : 0xFFFFFF);
                }
            }
            ByteArrayOutputStream dados = new ByteArrayOutputStream();
            ImageIO.write(imagem, "PNG", dados);
            return ResponseEntity.ok()
                    .cacheControl(CacheControl.noStore())
                    .body(Map.of(
                            "pedidoId", pix.token().isBlank() ? 0 : pedidoId,
                            "status", pix.status(),
                            "token", pix.token(),
                            "url", pix.url(),
                            "qrImagem", "data:image/png;base64,"
                                    + Base64.getEncoder().encodeToString(dados.toByteArray()),
                            "validadeSegundos", pix.validadeSegundos()));
        } catch (WriterException | IOException erro) {
            throw new IllegalStateException("Nao foi possivel gerar o QR demonstrativo.", erro);
        }
    }

    /**
     * Consulta se o celular ja confirmou a simulacao.
     * @param pedidoId identificador do pedido
     * @param token token do QR previamente emitido
     * @param jwt titular do pedido
     * @return status da simulacao
     */
    @GetMapping("/api/pedidos/{pedidoId}/pix-demo/{token}")
    public ResponseEntity<Map<String, String>> consultar(
            @PathVariable Long pedidoId,
            @PathVariable String token,
            @AuthenticationPrincipal Jwt jwt) {
        String status = service.status(pedidoId, Long.valueOf(jwt.getSubject()), token);
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(Map.of("status", status));
    }

    /**
     * Pagina publica de confirmacao aberta pelo leitor de QR do celular.
     * A navegacao GET nunca efetua a compra; o navegador executa um POST
     * independente com token descartavel enquanto exibe a pagina.
     *
     * @param token token aleatorio de 256 bits
     * @return pagina de sucesso e redirecionamento ao inicio do KODA
     */
    @GetMapping(value = "/pix-demo/{token}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> paginaCelular(@PathVariable String token) {
        if (!token.matches("[0-9a-f]{64}")) {
            return ResponseEntity.badRequest().contentType(MediaType.TEXT_PLAIN)
                    .body("QR demonstrativo invalido.");
        }
        String pagina = """
            <!doctype html>
            <html lang="pt-BR"><head>
              <meta charset="utf-8">
              <meta name="viewport" content="width=device-width,initial-scale=1">
              <meta name="referrer" content="no-referrer">
              <title>KODA | Confirmacao PIX demonstrativo</title>
              <style>
                body{background:#171620;color:#f3eaff;font:17px system-ui,Arial;
                  display:grid;place-items:center;min-height:100vh;margin:0;padding:20px;box-sizing:border-box}
                main{text-align:center;background:#272034;border:1px solid #7655aa;
                  border-radius:18px;padding:35px 24px;max-width:410px;width:100%}
                h1{font-size:34px;color:#c6aaff}p{line-height:1.55}
                #estado{font-size:30px;font-weight:800;color:#83ebc1}
                a{color:#d6baff}
              </style>
            </head><body><main>
              <h1>KODA</h1>
              <p>Pagamento PIX <strong>apenas demonstrativo</strong>.<br>
                Nenhum dinheiro e transferido.</p>
              <div id="estado" role="status" aria-live="polite">Confirmando...</div>
              <p id="detalhe">Validando o QR com o KODA.</p>
              <a href="/">Voltar ao inicio</a>
            </main><script>
              (async function () {
                const estado = document.getElementById('estado');
                const detalhe = document.getElementById('detalhe');
                try {
                  const resposta = await fetch('/api/pix-demo/__TOKEN__/confirmar', {
                    method:'POST', cache:'no-store',
                    headers:{'Accept':'application/json'}
                  });
                  if (!resposta.ok) throw new Error('QR expirado, cancelado ou ja utilizado.');
                  estado.textContent = 'OK ✓';
                  detalhe.textContent = 'PAGAMENTO SIMULADO REALIZADO. Voltando ao inicio...';
                  setTimeout(function () { window.location.replace('/'); }, 1500);
                } catch (erro) {
                  estado.textContent = 'Nao confirmado';
                  estado.style.color = '#ffadb7';
                  detalhe.textContent = erro.message || 'Nao foi possivel confirmar.';
                }
              })();
            </script></body></html>
            """.replace("__TOKEN__", token);
        return ResponseEntity.ok()
                .header(HttpHeaders.REFERRER_POLICY, "no-referrer")
                .cacheControl(CacheControl.noStore())
                .contentType(MediaType.parseMediaType("text/html; charset=UTF-8"))
                .body(pagina);
    }

    /**
     * Confirma pagamento ficticio com token curto, nao com credenciais do celular.
     * A posse do token gerado pelo cliente e a autorizacao limitada para o POST.
     * @param token token aleatorio vinculado ao pedido ABERTO
     * @return resultado REALIZADO
     */
    @PostMapping("/api/pix-demo/{token}/confirmar")
    public ResponseEntity<Map<String, String>> confirmar(@PathVariable String token) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(Map.of("status", service.confirmar(token)));
    }

    /** @param erro falha de validacao @return HTTP 400 sem detalhes internos. */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(IllegalArgumentException erro) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", erro.getMessage()));
    }
}
