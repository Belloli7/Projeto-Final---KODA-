export type Jogo = {
  id: number
  titulo: string
  descricao: string
  preco: number | string
  imagemUrl: string | null
  categorias: string
}

export type Pedido = {
  id: number
  usuarioId: number
  status: 'ABERTO' | 'PAGO' | 'CANCELADO'
  valorTotal: number | string
}

export type Perfil = {
  id: number
  nome: string
  email: string
  perfil: 'CLIENTE' | 'ADMIN'
  apelido: string | null
}

export type Sessao = {
  id: number
  nome: string
  email: string
  perfil: 'CLIENTE' | 'ADMIN'
  apelido: string | null
  token: string
  tipo: string
}

/**
 * Vite redireciona /api ao Spring Boot em 8080.
 * Quando compilado no Spring, /api ja fica na mesma origem.
 * O token JWT permanece apenas na memoria do navegador.
 */
export async function requisicao<T>(rota: string, opcoes: RequestInit = {}, token?: string): Promise<T> {
  const headers = new Headers(opcoes.headers)
  if (opcoes.body && !headers.has('Content-Type')) headers.set('Content-Type', 'application/json')
  if (token) headers.set('Authorization', 'Bearer ' + token)

  let resposta: Response
  try {
    resposta = await fetch('/api' + rota, { ...opcoes, headers })
  } catch {
    throw new Error('Falha de conexão com a API. Inicie o Spring Boot na porta 8080.')
  }
  const dados: unknown = await resposta.json().catch(() => null)
  if (!resposta.ok) {
    let erro = 'Erro HTTP ' + resposta.status + '.'
    if (resposta.status === 401) erro = 'Credenciais inválidas ou sessão expirada.'
    if (resposta.status === 403) erro = 'Sua conta não tem permissão para essa operação.'
    if (dados && typeof dados === 'object') {
      const corpo = dados as Record<string, unknown>
      const detalhe = corpo.erro ?? corpo.mensagem ?? corpo.error
      if (typeof detalhe === 'string' && detalhe) erro = detalhe
    }
    throw new Error(erro)
  }
  return dados as T
}
