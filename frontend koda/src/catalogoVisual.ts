import type { Jogo } from './api'

/**
 * O PostgreSQL é a fonte dos títulos, descrições, categorias, preços e capas.
 * Não substituir dados editados pelo ADMIN por textos locais fixos.
 */
export function personalizarJogo(jogo: Jogo): Jogo {
  return jogo
}

export function capaDoJogo(jogo: Jogo): string | null {
  return jogo.imagemUrl
}
