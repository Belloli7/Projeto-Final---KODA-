import { useEffect, useState } from 'react'
import type { FormEvent } from 'react'
import { requisicao } from './api'
import type { Jogo, Pedido, Sessao, Perfil } from './api'
import { capaDoJogo, personalizarJogo } from './catalogoVisual'
import './App.css'

type Pagina = 'inicio' | 'catalogo' | 'carrinho' | 'pedidos' | 'biblioteca' | 'admin' | 'perfil'
type ModoConta = 'login' | 'cadastro'
type CategoriaAdmin = { id: number; nome: string }
type PixDemonstrativo = {
  pedidoId: number
  token: string
  url: string
  qrImagem: string
  status: 'PENDENTE' | 'REALIZADO'
  validadeSegundos: number
  valor: number | string
}
type BoletoDemonstrativo = {
  pedidoId: number
  valor: number | string
  vencimento: string
  referencia: string
}

/** Documento ilustrativo, sem linha digitavel ou codigo de barras bancario. */
function criarBoletoDemonstrativo(pedido: Pedido): BoletoDemonstrativo {
  const vencimento = new Date()
  vencimento.setDate(vencimento.getDate() + 3)
  return {
    pedidoId: pedido.id,
    valor: pedido.valorTotal,
    vencimento: vencimento.toLocaleDateString('pt-BR'),
    referencia: 'KODA-DEMO-' + String(pedido.id).padStart(6, '0'),
  }
}
/** O QR Code escaneavel e gerado pelo backend com ZXing e um link temporario. */
const capa = capaDoJogo
const dinheiro = (v: string | number) => Number(v).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })
const mensagem = (e: unknown) => e instanceof Error ? e.message : 'Ocorreu um erro inesperado.'

function App() {
  const [pagina, setPagina] = useState<Pagina>('inicio')
  const [jogos, setJogos] = useState<Jogo[]>([])
  const [busca, setBusca] = useState('')
  const [genero, setGenero] = useState('Todos')
  const [carregando, setCarregando] = useState(true)
  const [erroCatalogo, setErroCatalogo] = useState('')
  const [carrinho, setCarrinho] = useState<Jogo[]>([])
  const [sessao, setSessao] = useState<Sessao | null>(null)
  const [modalConta, setModalConta] = useState<ModoConta | null>(null)
  const [nome, setNome] = useState('')
  const [email, setEmail] = useState('')
  const [senha, setSenha] = useState('')
  const [confirmacao, setConfirmacao] = useState('')
  const [erroConta, setErroConta] = useState('')
  const [enviando, setEnviando] = useState(false)
  const [aviso, setAviso] = useState('')
  const [pedidos, setPedidos] = useState<Pedido[]>([])
  const [biblioteca, setBiblioteca] = useState<Jogo[]>([])
  const [carregandoDados, setCarregandoDados] = useState(false)
  const [erroDados, setErroDados] = useState('')
  const [operacao, setOperacao] = useState('')
  const [detalhe, setDetalhe] = useState<Jogo | null>(null)
  const [abrindoDetalhe, setAbrindoDetalhe] = useState(false)
  const [erroDetalhe, setErroDetalhe] = useState('')
  const [modalDetalhe, setModalDetalhe] = useState(false)
  const [detalheComprado, setDetalheComprado] = useState(false)
  const [adminStatus, setAdminStatus] = useState('')
  const [nomeEditado, setNomeEditado] = useState('')
  const [apelidoEditado, setApelidoEditado] = useState('')
  const [salvandoPerfil, setSalvandoPerfil] = useState(false)
  const [erroPerfil, setErroPerfil] = useState('')
  const [boleto, setBoleto] = useState<BoletoDemonstrativo | null>(null)
  const [pix, setPix] = useState<PixDemonstrativo | null>(null)
  const [pixConfirmado, setPixConfirmado] = useState(false)
  const [erroPix, setErroPix] = useState('')
  const [categoriasAdmin, setCategoriasAdmin] = useState<CategoriaAdmin[]>([])
  const [tituloNovo, setTituloNovo] = useState('')
  const [descricaoNova, setDescricaoNova] = useState('')
  const [precoNovo, setPrecoNovo] = useState('')
  const [imagemNova, setImagemNova] = useState('')
  const [categoriaNova, setCategoriaNova] = useState('')
  const [erroAdmin, setErroAdmin] = useState('')

  useEffect(() => {
    let ativo = true
    requisicao<Jogo[]>('/jogos')
      .then((lista) => { if (ativo) setJogos(lista.map(personalizarJogo)) })
      .catch((e: unknown) => { if (ativo) setErroCatalogo(mensagem(e)) })
      .finally(() => { if (ativo) setCarregando(false) })
    return () => { ativo = false }
  }, [])

  useEffect(() => {
    if (!sessao || sessao.perfil !== 'CLIENTE') return
    let ativo = true
    setCarregandoDados(true)
    setErroDados('')
    Promise.all([
      requisicao<Pedido[]>('/pedidos', {}, sessao.token),
      requisicao<Jogo[]>('/biblioteca', {}, sessao.token),
    ]).then(([lista, adquiridos]) => {
      if (ativo) { setPedidos(lista); setBiblioteca(adquiridos.map(personalizarJogo)) }
    }).catch((e: unknown) => {
      if (ativo) setErroDados(mensagem(e))
    }).finally(() => { if (ativo) setCarregandoDados(false) })
    return () => { ativo = false }
  }, [sessao])

  useEffect(() => {
    if (!sessao || sessao.perfil !== 'ADMIN') return
    let ativo = true
    requisicao<CategoriaAdmin[]>('/admin/categorias', {}, sessao.token)
      .then(lista => {
        if (ativo) {
          setCategoriasAdmin(lista)
          setCategoriaNova(atual => atual || (lista[0] ? String(lista[0].id) : ''))
        }
      })
      .catch((e: unknown) => { if (ativo) setErroAdmin('Erro ao carregar categorias: ' + mensagem(e)) })
    return () => { ativo = false }
  }, [sessao])

  // O computador acompanha a confirmacao no celular; somente o JWT do
  // proprietario pode consultar o status. A confirmacao ocorre no backend.
  useEffect(() => {
    if (!pix || !sessao || sessao.perfil !== 'CLIENTE') return
    let ativo = true
    let ocupado = false
    let concluido = false
    const conferir = async () => {
      if (!ativo || ocupado || concluido) return
      ocupado = true
      try {
        const resposta = await requisicao<{ status: string }>(
          '/pedidos/' + pix.pedidoId + '/pix-demo/' + pix.token, {}, sessao.token)
        if (!ativo) return
        if (resposta.status === 'REALIZADO') {
          concluido = true
          setErroPix('')
          setPixConfirmado(true)
          setPedidos(atuais => atuais.map(p =>
            p.id === pix.pedidoId ? { ...p, status: 'PAGO' } : p))
          void Promise.all([
            requisicao<Pedido[]>('/pedidos', {}, sessao.token),
            requisicao<Jogo[]>('/biblioteca', {}, sessao.token),
          ]).then(([lista, adquiridos]) => {
            if (ativo) {
              setPedidos(lista)
              setBiblioteca(adquiridos.map(personalizarJogo))
              setErroDados('')
            }
          }).catch((e: unknown) => {
            if (ativo) setErroDados('Pagamento confirmado; atualize a biblioteca: ' + mensagem(e))
          })
          window.setTimeout(() => {
            if (ativo) {
              setPix(null)
              setPixConfirmado(false)
            }
          }, 1000)
        } else if (resposta.status === 'EXPIRADO') {
          concluido = true
          setErroPix('QR expirado. Feche esta janela e gere um novo.')
        } else if (resposta.status === 'ERRO') {
          concluido = true
          setErroPix('Nao foi possivel concluir o pagamento demonstrativo. Gere outro pedido ou tente novamente.')
        }
      } catch (e: unknown) {
        if (ativo) setErroPix('Falha ao verificar pagamento: ' + mensagem(e))
      } finally {
        ocupado = false
      }
    }
    const intervalo = window.setInterval(() => { void conferir() }, 700)
    void conferir()
    return () => { ativo = false; window.clearInterval(intervalo) }
  }, [pix, sessao])

  const categorias = ['Todos', ...new Set(jogos.flatMap(j => (j.categorias || '').split(',').map(g => g.trim()).filter(Boolean)))]
  const filtrados = jogos.filter(j =>
    (j.titulo + ' ' + j.descricao).toLocaleLowerCase('pt-BR').includes(busca.toLocaleLowerCase('pt-BR')) &&
    (genero === 'Todos' || (j.categorias || '').split(',').map(g => g.trim()).includes(genero))
  )
  const total = carrinho.reduce((valor, j) => valor + Number(j.preco), 0)

  function navegar(destino: Pagina) {
    if (destino === 'perfil') {
      setNomeEditado(sessao?.nome ?? '')
      setApelidoEditado(sessao?.apelido ?? '')
      setErroPerfil('')
    }
    setPagina(destino)
    window.scrollTo({ top: 0, behavior: 'smooth' })
  }
  function abrirConta(modo: ModoConta) {
    setModalConta(modo)
    setErroConta('')
    setSenha('')
    setConfirmacao('')
  }
  function sair() {
    setSessao(null)
    setPedidos([])
    setBiblioteca([])
    setCarrinho([])
    setAdminStatus('')
    setBoleto(null)
    setPix(null)
    setCategoriasAdmin([])
    navegar('inicio')
    setAviso('Sessão encerrada.')
  }
  async function enviarConta(e: FormEvent<HTMLFormElement>) {
    e.preventDefault()
    if (!modalConta) return
    if (modalConta === 'cadastro' && senha !== confirmacao) {
      setErroConta('As senhas não coincidem.')
      return
    }
    setEnviando(true)
    setErroConta('')
    try {
      if (modalConta === 'cadastro') {
        await requisicao<{ id: number }>('/usuarios', {
          method: 'POST',
          body: JSON.stringify({ nome: nome.trim(), email: email.trim(), senha }),
        })
      }
      const login = await requisicao<Sessao>('/usuarios/login', {
        method: 'POST',
        body: JSON.stringify({ email: email.trim(), senha }),
      })
      setSessao(login)
      setModalConta(null)
      setSenha('')
      setConfirmacao('')
      setAviso('Bem-vindo(a), ' + login.nome + '!')
      if (login.perfil === 'ADMIN') navegar('admin')
    } catch (e: unknown) {
      setErroConta(mensagem(e))
    } finally {
      setEnviando(false)
    }
  }
  async function abrirDetalhe(id: number) {
    setDetalheComprado(false)
    setModalDetalhe(true)
    setAbrindoDetalhe(true)
    setDetalhe(null)
    setErroDetalhe('')
    try {
      setDetalhe(personalizarJogo(await requisicao<Jogo>('/jogos/' + id)))
    } catch (e: unknown) {
      setErroDetalhe(mensagem(e))
    } finally {
      setAbrindoDetalhe(false)
    }
  }
  function abrirDetalheDaBiblioteca(jogo: Jogo) {
    // Nao consulta /jogos/{id}: jogos desativados continuam adquiridos.
    setDetalheComprado(true)
    setModalDetalhe(true)
    setAbrindoDetalhe(false)
    setErroDetalhe('')
    setDetalhe(jogo)
  }

  function adicionar(j: Jogo) {
    if (carrinho.some(item => item.id === j.id)) return
    setCarrinho(atual => [...atual, j])
    setAviso(j.titulo + ' foi adicionado ao carrinho.')
  }
  async function criarPedido() {
    if (!sessao) {
      abrirConta('login')
      setAviso('Faça login para continuar a compra.')
      return
    }
    if (sessao.perfil !== 'CLIENTE') {
      setAviso('Somente contas CLIENTE podem comprar.')
      return
    }
    if (!carrinho.length || operacao) return
    setOperacao('criar')
    setAviso('')
    try {
      const novo = await requisicao<Pedido>('/pedidos', {
        method: 'POST',
        body: JSON.stringify({ jogoIds: carrinho.map(j => j.id) }),
      }, sessao.token)
      setPedidos(anteriores => [novo, ...anteriores.filter(p => p.id !== novo.id)])
      setCarrinho([])
      navegar('pedidos')
      setAviso('Pedido #' + novo.id + ' criado! Confirme o pagamento simulado.')
    } catch (e: unknown) {
      setAviso('Erro ao criar pedido: ' + mensagem(e))
    } finally {
      setOperacao('')
    }
  }
  async function abrirPix(pedido: Pedido) {
    if (!sessao || sessao.perfil !== 'CLIENTE' || operacao) return
    setOperacao('gerar-pix-' + pedido.id)
    setErroPix('')
    setPixConfirmado(false)
    try {
      const novo = await requisicao<Omit<PixDemonstrativo, 'valor'>>(
        '/pedidos/' + pedido.id + '/pix-demo', { method: 'POST' }, sessao.token)
      setBoleto(null)
      setPix({ ...novo, valor: pedido.valorTotal })
    } catch (e: unknown) {
      setAviso('Erro ao gerar QR PIX demonstrativo: ' + mensagem(e))
    } finally {
      setOperacao('')
    }
  }

  async function pagar(id: number) {
    if (!sessao || sessao.perfil !== 'CLIENTE' || operacao) return
    setOperacao('pagar-' + id)
    setAviso('')
    try {
      await requisicao<{ status: string }>('/pedidos/' + id + '/pagamento', { method: 'POST' }, sessao.token)
      setAviso('Pagamento simulado aprovado! Confira sua biblioteca.')
      setBoleto(null)
      setPix(null)
      try {
        const [lista, adquiridos] = await Promise.all([
          requisicao<Pedido[]>('/pedidos', {}, sessao.token),
          requisicao<Jogo[]>('/biblioteca', {}, sessao.token),
        ])
        setPedidos(lista)
        setBiblioteca(adquiridos.map(personalizarJogo))
        setErroDados('')
      } catch (e: unknown) {
        setErroDados('Pagamento aprovado, mas a atualização falhou: ' + mensagem(e))
      }
    } catch (e: unknown) {
      setAviso('Pagamento não realizado: ' + mensagem(e))
    } finally {
      setOperacao('')
    }
  }
  async function cancelarPedido(id: number) {
    if (!sessao || sessao.perfil !== 'CLIENTE' || operacao) return
    if (!window.confirm('Cancelar o pedido #' + id + '? Esta operacao nao pode ser desfeita.')) return
    setOperacao('cancelar-' + id)
    try {
      const atualizado = await requisicao<Pedido>('/pedidos/' + id + '/cancelar',
        { method: 'POST' }, sessao.token)
      setPedidos(atuais => atuais.map(p => p.id === id ? atualizado : p))
      setBoleto(null)
      setPix(null)
      setAviso('Pedido #' + id + ' cancelado. Nenhum pagamento foi realizado.')
    } catch (e: unknown) {
      setAviso('Nao foi possivel cancelar: ' + mensagem(e))
    } finally { setOperacao('') }
  }

  async function cadastrarJogo(e: FormEvent<HTMLFormElement>) {
    e.preventDefault()
    if (!sessao || sessao.perfil !== 'ADMIN' || operacao) return
    setErroAdmin('')
    setOperacao('admin-criar')
    try {
      const preco = Number(precoNovo.replace(',', '.'))
      if (!Number.isFinite(preco) || preco < 0) throw new Error('Informe um preco valido.')
      const jogo = await requisicao<Jogo>('/admin/jogos', {
        method: 'POST',
        body: JSON.stringify({
          titulo: tituloNovo.trim(), descricao: descricaoNova.trim(),
          preco, imagemUrl: imagemNova.trim(), categoriaId: Number(categoriaNova),
        }),
      }, sessao.token)
      setJogos(anteriores => [...anteriores, personalizarJogo(jogo)]
        .sort((a, b) => a.titulo.localeCompare(b.titulo, 'pt-BR')))
      setTituloNovo('')
      setDescricaoNova('')
      setPrecoNovo('')
      setImagemNova('')
      setAviso('Jogo "' + jogo.titulo + '" cadastrado no catalogo.')
    } catch (e: unknown) {
      setErroAdmin(mensagem(e))
    } finally { setOperacao('') }
  }

  async function desativarJogo(jogo: Jogo) {
    if (!sessao || sessao.perfil !== 'ADMIN' || operacao) return
    if (!window.confirm('Remover "' + jogo.titulo + '" do catalogo? Compras antigas serao preservadas.')) return
    setOperacao('admin-remover-' + jogo.id)
    setErroAdmin('')
    try {
      await requisicao<void>('/admin/jogos/' + jogo.id, { method: 'DELETE' }, sessao.token)
      setJogos(anteriores => anteriores.filter(j => j.id !== jogo.id))
      setAviso('Jogo retirado do catalogo. Historico de compras preservado.')
    } catch (e: unknown) {
      setErroAdmin(mensagem(e))
    } finally { setOperacao('') }
  }

  async function salvarPerfil(e: FormEvent<HTMLFormElement>) {
    e.preventDefault()
    if (!sessao || salvandoPerfil) return
    setSalvandoPerfil(true)
    setErroPerfil('')
    try {
      const atualizado = await requisicao<Perfil>('/usuarios/me', {
        method: 'PATCH',
        body: JSON.stringify({ nome: nomeEditado.trim(), apelido: apelidoEditado.trim() }),
      }, sessao.token)
      setSessao(atual => atual ? {
        ...atual,
        nome: atualizado.nome,
        apelido: atualizado.apelido,
      } : atual)
      setNomeEditado(atualizado.nome)
      setApelidoEditado(atualizado.apelido ?? '')
      setAviso('Nome e apelido atualizados com sucesso!')
    } catch (erro: unknown) {
      setErroPerfil(mensagem(erro))
    } finally {
      setSalvandoPerfil(false)
    }
  }

  async function verificarAdmin() {
    if (!sessao || sessao.perfil !== 'ADMIN') return
    setOperacao('admin')
    setAdminStatus('')
    try {
      const status = await requisicao<{ mensagem: string }>('/admin/status', {}, sessao.token)
      setAdminStatus(status.mensagem)
    } catch (e: unknown) {
      setAdminStatus('Falha na verificação: ' + mensagem(e))
    } finally {
      setOperacao('')
    }
  }
  function cartao(j: Jogo, comprar: boolean) {
    return (
      <article className="jogo-card" key={j.id}>
        <div className={'jogo-capa capa-' + j.id}>
          {capa(j) && <img className="jogo-imagem" src={capa(j) ?? ''} alt={'Capa de ' + j.titulo}
            onError={e => { e.currentTarget.style.display = 'none' }} />}
          <span>{j.categorias || 'Jogo'}</span>
        </div>
        <div className="jogo-info">
          <h3>{j.titulo}</h3>
          <p>{j.descricao}</p>
          <strong>{dinheiro(j.preco)}</strong>
          <div className="acoes-jogo">
            <button type="button" className="btn-outline" onClick={() => { if (comprar) { void abrirDetalhe(j.id) } else { abrirDetalheDaBiblioteca(j) } }}>Detalhes</button>
            {comprar && <button type="button" className="btn-primary btn-small"
              disabled={carrinho.some(item => item.id === j.id)} onClick={() => adicionar(j)}>
              {carrinho.some(item => item.id === j.id) ? 'No carrinho' : 'Adicionar +'}
            </button>}
          </div>
        </div>
      </article>
    )
  }
  const catalogo = (
    <section id="catalogo" className="catalogo">
      <span className="subtitle">DESCUBRA</span>
      <h2>Explore novos universos.</h2>
      <p>Encontre sua próxima aventura.</p>
      <div className="catalogo-controles">
        <input type="search" placeholder="Buscar jogo..." value={busca}
          onChange={e => setBusca(e.target.value)} aria-label="Buscar jogo por nome ou descrição" />
        <div className="filtros">{categorias.map(g =>
          <button type="button" key={g} className={genero === g ? 'filtro ativo' : 'filtro'}
            onClick={() => setGenero(g)}>{g}</button>
        )}</div>
      </div>
      {carregando && <p>Carregando jogos...</p>}
      {erroCatalogo && <p role="alert" className="mensagem-erro">API indisponível: {erroCatalogo}</p>}
      {!carregando && !erroCatalogo && filtrados.length === 0 &&
        <p className="sem-resultados">Nenhum jogo encontrado.</p>}
      {!carregando && !erroCatalogo && <div className="jogos-grid">{filtrados.map(j => cartao(j, true))}</div>}
    </section>
  )

  return (
    <div className="app">
      <header className="header">
        <button className="logo botao-logo" type="button" onClick={() => navegar('inicio')}>K<span>O</span>DA.</button>
        <nav aria-label="Navegação principal" className="menu-principal">
          <button className="nav-link" type="button" onClick={() => navegar('inicio')}>Início</button>
          <button className="nav-link" type="button" onClick={() => navegar('catalogo')}>Explorar</button>
          {sessao?.perfil === 'CLIENTE' && <>
            <button className="nav-link" type="button" onClick={() => navegar('pedidos')}>Meus pedidos</button>
            <button className="nav-link" type="button" onClick={() => navegar('biblioteca')}>Biblioteca</button>
          </>}
          {sessao?.perfil === 'ADMIN' &&
            <button className="nav-link" type="button" onClick={() => navegar('admin')}>Admin</button>}
          {sessao && <button className="nav-link" type="button" onClick={() => navegar('perfil')}>Meu perfil</button>}
        </nav>
        <div className="cabecalho-acoes">
          {sessao ? <>
            <span className="nome-usuario"><span className="rotulo-perfil">{sessao.perfil.toLocaleLowerCase('pt-BR')}:</span> {sessao.apelido || sessao.nome}</span>
            <button className="btn-outline" type="button" onClick={sair}>Sair</button>
          </> : <>
            <button className="btn-outline" type="button" onClick={() => abrirConta('login')}>Entrar</button>
            <button className="btn-primary btn-small" type="button" onClick={() => abrirConta('cadastro')}>Criar conta</button>
          </>}
          <button
            className="botao-carrinho"
            type="button"
            aria-label={carrinho.length > 0
              ? `Abrir carrinho com ${carrinho.length} ${carrinho.length === 1 ? 'jogo' : 'jogos'}`
              : 'Abrir carrinho vazio'}
            title="Abrir carrinho"
            onClick={() => navegar('carrinho')}
          >
            <svg className="icone-carrinho" aria-hidden="true" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.8" strokeLinecap="round" strokeLinejoin="round">
              <path d="M3 3h2l2.2 10.5a2 2 0 0 0 2 1.6h9.3a2 2 0 0 0 2-1.6L22 7H6" />
              <circle cx="10" cy="21" r="1" />
              <circle cx="19" cy="21" r="1" />
            </svg>
            {carrinho.length > 0 && <span className="contador-carrinho" aria-hidden="true">{carrinho.length}</span>}
          </button>
        </div>
      </header>

      {aviso && <div className="aviso-global" role="status">{aviso}
        <button type="button" aria-label="Fechar aviso" onClick={() => setAviso('')}>×</button></div>}

      <main>
        {pagina === 'inicio' && <>
          <section className="hero">
            <div className="hero-content">
              <span className="subtitle">O SEU UNIVERSO GAMER</span>
              <h1>Sua próxima aventura<span> começa aqui.</span></h1>
              <p>Explore novos mundos, descubra jogos incríveis e construa sua própria biblioteca digital.</p>
              <button className="btn-primary" type="button" onClick={() => navegar('catalogo')}>Explorar jogos →</button>
            </div>
            <div className="hero-visual"><div className="koda-symbol">K.</div></div>
          </section>
          {catalogo}
        </>}
        {pagina === 'catalogo' && catalogo}
        {pagina === 'carrinho' && <section className="pagina-interna">
          <span className="subtitle">SUA SELEÇÃO</span>
          <h1>Carrinho</h1>
          {carrinho.length === 0 ? <div className="painel-vazio">
            <p>Seu carrinho está vazio.</p>
            <button className="btn-primary" type="button" onClick={() => navegar('catalogo')}>Ver jogos</button>
          </div> : <div className="painel">
            <ul className="lista-itens">{carrinho.map(j => <li key={j.id}>
              <span><strong>{j.titulo}</strong><small>{j.categorias}</small></span>
              <span className="linha-acoes"><strong>{dinheiro(j.preco)}</strong>
                <button className="btn-outline" type="button" onClick={() => setCarrinho(items => items.filter(item => item.id !== j.id))}>Remover</button>
              </span>
            </li>)}</ul>
            <div className="total-carrinho"><span>Total estimado</span><strong>{dinheiro(total)}</strong></div>
            <p className="texto-secundario">A API calculará o total definitivo com os preços do banco. Não há cobrança real.</p>
            <button className="btn-primary" type="button" disabled={Boolean(operacao)}
              onClick={() => { void criarPedido() }}>{operacao === 'criar' ? 'Criando...' : 'Criar pedido'}</button>
          </div>}
        </section>}

        {pagina === 'pedidos' && <section className="pagina-interna">
          <span className="subtitle">SUAS COMPRAS</span>
          <h1>Histórico de pedidos</h1>
          {sessao?.perfil !== 'CLIENTE' ? <p>Entre com uma conta CLIENTE para acessar seus pedidos.</p> : <>
            {carregandoDados && <p>Carregando pedidos...</p>}
            {erroDados && <p className="mensagem-erro" role="alert">{erroDados}</p>}
            {!carregandoDados && pedidos.length === 0 && <p className="painel-vazio">Você ainda não fez pedidos.</p>}
            <div className="lista-pedidos">{pedidos.map(p => <article className="painel pedido-item" key={p.id}>
              <div><span className="texto-secundario">Pedido #{p.id}</span>
                <h2>{dinheiro(p.valorTotal)}</h2>
                <span className={'etiqueta-status ' + p.status.toLowerCase()}>{p.status}</span></div>
              {p.status === 'ABERTO' && <div className="acoes-pedido">
                <button className="btn-primary btn-small" type="button" disabled={Boolean(operacao)}
                  onClick={() => { setPix(null); setBoleto(criarBoletoDemonstrativo(p)) }}>
                  Boleto demonstrativo
                </button>
                <button className="btn-primary btn-small" type="button" disabled={Boolean(operacao)}
                  onClick={() => { void abrirPix(p) }}>
                  PIX simulado
                </button>
                <button className="btn-outline btn-perigo" type="button" disabled={Boolean(operacao)}
                  onClick={() => { void cancelarPedido(p.id) }}>
                  Cancelar pedido
                </button>
              </div>}
            </article>)}</div>
            <p className="texto-secundario">Escolha boleto ou PIX ilustrativo para simular a confirmação do pagamento, ou cancele um pedido ABERTO. PIX e boleto não são pagáveis. Pedidos PAGO não podem ser cancelados por esta função.</p>
          </>}
        </section>}
        {pagina === 'biblioteca' && <section className="pagina-interna">
          <span className="subtitle">SEUS JOGOS</span>
          <h1>Biblioteca digital</h1>
          {sessao?.perfil !== 'CLIENTE' ? <p>Entre com sua conta CLIENTE.</p> : <>
            {carregandoDados && <p>Carregando biblioteca...</p>}
            {erroDados && <p className="mensagem-erro" role="alert">{erroDados}</p>}
            {!carregandoDados && biblioteca.length === 0 && <p className="painel-vazio">Sua biblioteca está vazia. Jogos pagos aparecerão aqui.</p>}
            <div className="jogos-grid">{biblioteca.map(j => cartao(j, false))}</div>
          </>}
        </section>}
        {pagina === 'perfil' && <section className="pagina-interna">
          <span className="subtitle">SUA CONTA</span>
          <h1>Meu perfil</h1>
          {!sessao ? <p>Entre na sua conta para editar seu perfil.</p> : (
            <div className="painel perfil-painel">
              <div className="perfil-identidade">
                <div className="perfil-avatar" aria-hidden="true">
                  {(sessao.apelido || sessao.nome).charAt(0).toLocaleUpperCase('pt-BR')}
                </div>
                <div>
                  <span className="texto-secundario">Seu nome no KODA</span>
                  <h2>{sessao.apelido || sessao.nome}</h2>
                  <p className="texto-secundario">{sessao.perfil}</p>
                </div>
              </div>
              <dl className="perfil-informacoes">
                <div><dt>Nome de cadastro</dt><dd>{sessao.nome}</dd></div>
                <div><dt>E-mail</dt><dd>{sessao.email}</dd></div>
                <div><dt>Apelido atual</dt><dd>{sessao.apelido || 'Nenhum — usando o nome de cadastro'}</dd></div>
              </dl>
              <form className="perfil-form" onSubmit={e => { void salvarPerfil(e) }}>
                <label htmlFor="nome-perfil">Nome de cadastro</label>
                <input id="nome-perfil" type="text" required minLength={2} maxLength={120}
                  value={nomeEditado} onChange={e => setNomeEditado(e.target.value)}
                  placeholder="Ex.: João Pedro" autoComplete="name" />
                <p className="texto-secundario">Pode alterar o nome da sua conta sem trocar o e-mail ou a senha.</p>
                <label htmlFor="apelido">Apelido (nickname) opcional</label>
                <input id="apelido" type="text" maxLength={32}
                  value={apelidoEditado} onChange={e => setApelidoEditado(e.target.value)}
                  placeholder="Ex.: PedrinhoMatadordePorco" autoComplete="nickname" />
                <p className="texto-secundario">Use de 3 a 32 letras, números, _, - ou ponto. Deixe vazio para mostrar seu nome de cadastro.</p>
                {erroPerfil && <p role="alert" className="mensagem-erro">{erroPerfil}</p>}
                <button type="submit" className="btn-primary" disabled={salvandoPerfil}>
                  {salvandoPerfil ? 'Salvando...' : 'Salvar alterações'}
                </button>
              </form>
            </div>
          )}
        </section>}
        {pagina === 'admin' && <section className="pagina-interna">
          <span className="subtitle">ACESSO RESTRITO</span>
          <h1>Área administrativa</h1>
          {sessao?.perfil !== 'ADMIN' ? <p>Acesso exclusivo de usuários ADMIN.</p> :
            <div className="admin-paineis">
              <div className="painel">
                <h2>Gerenciar catálogo</h2>
                <p className="texto-secundario">Adicione jogos usando uma categoria existente. Somente a API com JWT ADMIN pode realizar estas operações.</p>
                <form className="form-conta admin-form" onSubmit={e => { void cadastrarJogo(e) }}>
                  <label>Título do jogo
                    <input value={tituloNovo} onChange={e => setTituloNovo(e.target.value)}
                      minLength={3} maxLength={140} required placeholder="Ex.: Planeta Arcano" />
                  </label>
                  <label>Descrição
                    <textarea value={descricaoNova} onChange={e => setDescricaoNova(e.target.value)}
                      minLength={10} maxLength={5000} rows={4} required placeholder="Descreva o jogo..." />
                  </label>
                  <div className="admin-campos-lado">
                    <label>Preço (R$)
                      <input type="number" min="0" max="99999999.99" step="0.01" required
                        value={precoNovo} onChange={e => setPrecoNovo(e.target.value)} placeholder="49.90" />
                    </label>
                    <label>Categoria
                      <select required value={categoriaNova} onChange={e => setCategoriaNova(e.target.value)}>
                        <option value="">Selecione...</option>
                        {categoriasAdmin.map(c => <option key={c.id} value={c.id}>{c.nome}</option>)}
                      </select>
                    </label>
                  </div>
                  <label>Imagem (opcional)
                    <input value={imagemNova} onChange={e => setImagemNova(e.target.value)}
                      placeholder="https://exemplo.com/capa.jpeg ou /capas/arquivo.jpeg" />
                  </label>
                  <p className="texto-secundario">Para imagens locais, o arquivo precisa existir em public/capas antes de preparar a interface. Também é possível usar uma URL HTTPS.</p>
                  {erroAdmin && <p className="mensagem-erro" role="alert">{erroAdmin}</p>}
                  <button className="btn-primary" type="submit" disabled={Boolean(operacao) || !categoriasAdmin.length}>
                    {operacao === 'admin-criar' ? 'Cadastrando...' : 'Adicionar jogo'}
                  </button>
                </form>
              </div>
              <div className="painel">
                <h2>Jogos ativos</h2>
                <p className="texto-secundario">Remover significa desativar o jogo. Os pedidos antigos e bibliotecas dos compradores são preservados.</p>
                <ul className="admin-lista-jogos">
                  {jogos.map(j => <li key={j.id}>
                    <span><strong>{j.titulo}</strong><small>{dinheiro(j.preco)} · {j.categorias}</small></span>
                    <button type="button" className="btn-outline btn-perigo"
                      disabled={Boolean(operacao)} onClick={() => { void desativarJogo(j) }}>
                      {operacao === 'admin-remover-' + j.id ? 'Removendo...' : 'Remover'}
                    </button>
                  </li>)}
                </ul>
                {jogos.length === 0 && <p className="texto-secundario">Não há jogos ativos.</p>}
              </div>
              <div className="painel">
                <h2>Segurança</h2>
                <button type="button" className="btn-primary" disabled={Boolean(operacao)}
                  onClick={() => { void verificarAdmin() }}>
                  {operacao === 'admin' ? 'Verificando...' : 'Verificar autorização ADMIN'}
                </button>
                {adminStatus && <p className="texto-secundario" role="status">{adminStatus}</p>}
              </div>
            </div>}
        </section>}
      </main>

      <footer className="rodape"><span>K<span className="cor-acento">O</span>DA. · Projeto acadêmico UNOESC</span>
        <span>Compras e pagamentos exclusivamente simulados.</span></footer>

      {pix && <div className="modal-fundo" role="presentation">
        <section className="modal-caixa modal-pix" role="dialog" aria-modal="true"
          aria-label={'PIX demonstrativo do pedido ' + pix.pedidoId}>
          {pixConfirmado ? <div className="pix-sucesso" role="status" aria-live="assertive">
            <span className="pix-ok">✓</span>
            <h2>PAGAMENTO REALIZADO</h2>
            <p>Simulação confirmada! Retornando em 1 segundo.</p>
          </div> : <>
            <button type="button" className="fechar-modal" aria-label="Fechar PIX"
              onClick={() => { setPix(null); setErroPix('') }}>×</button>
            <span className="subtitle">SIMULAÇÃO ACADÊMICA</span>
            <h2>PIX com QR Code</h2>
            <p className="pix-aviso">QR escaneável para simular uma compra. NÃO é um PIX bancário e não transfere dinheiro.</p>
            <div className="pix-visual">
              <img className="pix-qr" src={pix.qrImagem} alt="QR Code escaneável do PIX demonstrativo do KODA" />
              <strong>{dinheiro(pix.valor)}</strong>
              <span>Pedido #{pix.pedidoId}</span>
              <small>Aguardando a leitura pelo celular...</small>
            </div>
            <p className="texto-secundario">Abra a câmera do celular e leia o QR Code. O celular precisa estar na mesma rede Wi-Fi que o computador. Ao abrir o link, ele mostrará OK e retornará ao início; o pagamento será confirmado automaticamente aqui.</p>
            <p className="texto-secundario pix-link">Endereço gerado para o celular: <code>{pix.url}</code></p>
            <p className="texto-secundario">Este código expira em {Math.round(pix.validadeSegundos / 60)} minutos. Não compartilhe a imagem: o link permite confirmar uma compra fictícia.</p>
            {erroPix && <p className="mensagem-erro" role="alert">{erroPix}</p>}
            <div className="boleto-acoes">
              <button className="btn-outline" type="button" onClick={() => { setPix(null); setErroPix('') }}>Fechar</button>
            </div>
          </>}
        </section>
      </div>}

      {boleto && <div className="modal-fundo" role="presentation"
        onMouseDown={e => { if (e.target === e.currentTarget && !operacao) setBoleto(null) }}>
        <section className="modal-caixa modal-boleto" role="dialog" aria-modal="true"
          aria-label={'Boleto demonstrativo do pedido ' + boleto.pedidoId}>
          <button type="button" className="fechar-modal" aria-label="Fechar boleto"
            disabled={Boolean(operacao)} onClick={() => setBoleto(null)}>×</button>
          <div className="boleto-simulacao">
            <div className="boleto-cabecalho">
              <strong>K<span className="cor-acento">O</span>DA.</strong>
              <span>DOCUMENTO DE DEMONSTRAÇÃO</span>
            </div>
            <h2>Boleto simulado</h2>
            <p className="boleto-alerta">SEM VALOR BANCÁRIO · NÃO PAGÁVEL</p>
            <p className="boleto-descricao">Exemplo acadêmico do processo de compra.
              Este documento não é emitido por um banco e não pode ser pago.</p>
            <dl className="boleto-dados">
              <div><dt>Beneficiário fictício</dt><dd>KODA — Projeto acadêmico UNOESC</dd></div>
              <div><dt>Pagador</dt><dd>{sessao?.nome || 'Cliente KODA'}</dd></div>
              <div><dt>Pedido</dt><dd>#{boleto.pedidoId}</dd></div>
              <div><dt>Vencimento ilustrativo</dt><dd>{boleto.vencimento}</dd></div>
              <div><dt>Valor do pedido</dt><dd className="boleto-valor">{dinheiro(boleto.valor)}</dd></div>
            </dl>
            <div className="boleto-referencia">{boleto.referencia}</div>
            <p className="boleto-nota">Referência de demonstração, não é linha digitável nem código de barras. O backend não registra “boleto” como forma bancária: ele apenas confirma pagamentos fictícios.</p>
            <div className="boleto-acoes">
              <button type="button" className="btn-outline" onClick={() => window.print()}>
                Imprimir demonstrativo
              </button>
              <button type="button" className="btn-primary btn-small" disabled={Boolean(operacao)}
                onClick={() => { void pagar(boleto.pedidoId) }}>
                {operacao === 'pagar-' + boleto.pedidoId ? 'Processando...' : 'Simular pagamento do boleto'}
              </button>
            </div>
          </div>
        </section>
      </div>}

      {modalConta && <div className="modal-fundo" role="presentation"
        onMouseDown={e => { if (e.target === e.currentTarget) setModalConta(null) }}>
        <section className="modal-caixa" role="dialog" aria-modal="true" aria-label={modalConta === 'login' ? 'Entrar no KODA' : 'Criar conta'}>
          <button type="button" className="fechar-modal" onClick={() => setModalConta(null)} aria-label="Fechar">×</button>
          <span className="subtitle">{modalConta === 'login' ? 'BEM-VINDO DE VOLTA' : 'COMECE A JOGAR'}</span>
          <h2>{modalConta === 'login' ? 'Entrar no KODA' : 'Criar sua conta'}</h2>
          <form className="form-conta" onSubmit={e => { void enviarConta(e) }}>
            {modalConta === 'cadastro' && <label>Nome completo
              <input value={nome} onChange={e => setNome(e.target.value)} required minLength={2} autoComplete="name" />
            </label>}
            <label>E-mail<input type="email" value={email} onChange={e => setEmail(e.target.value)}
              required autoComplete="email" /></label>
            <label>Senha<input type="password" value={senha} onChange={e => setSenha(e.target.value)}
              required minLength={6} autoComplete={modalConta === 'login' ? 'current-password' : 'new-password'} /></label>
            {modalConta === 'cadastro' && <label>Confirmar senha
              <input type="password" required minLength={6} value={confirmacao}
                onChange={e => setConfirmacao(e.target.value)} autoComplete="new-password" /></label>}
            {erroConta && <p className="mensagem-erro" role="alert">{erroConta}</p>}
            <button className="btn-primary" type="submit" disabled={enviando}>
              {enviando ? 'Aguarde...' : modalConta === 'login' ? 'Entrar' : 'Cadastrar e entrar'}
            </button>
          </form>
          <button type="button" className="alternar-conta" onClick={() => abrirConta(modalConta === 'login' ? 'cadastro' : 'login')}>
            {modalConta === 'login' ? 'Não tem conta? Cadastre-se' : 'Já tem conta? Faça login'}
          </button>
        </section>
      </div>}

      {modalDetalhe && <div className="modal-fundo" role="presentation"
        onMouseDown={e => { if (e.target === e.currentTarget) setModalDetalhe(false) }}>
        <section className="modal-caixa modal-detalhe" role="dialog" aria-modal="true" aria-label="Detalhes do jogo">
          <button type="button" className="fechar-modal" onClick={() => setModalDetalhe(false)} aria-label="Fechar">×</button>
          {abrindoDetalhe && <p>Carregando detalhes...</p>}
          {erroDetalhe && <p className="mensagem-erro" role="alert">{erroDetalhe}</p>}
          {detalhe && <>
            {capa(detalhe) && <img className="detalhe-capa" src={capa(detalhe) ?? ''} alt={'Capa de ' + detalhe.titulo} />}
            <span className="subtitle">{detalhe.categorias}</span>
            <h2>{detalhe.titulo}</h2>
            <p>{detalhe.descricao}</p>
            <strong className="preco-detalhe">{dinheiro(detalhe.preco)}</strong>
            {detalheComprado
              ? <p className="texto-secundario">Este jogo já faz parte da sua biblioteca.</p>
              : <button className="btn-primary" type="button" disabled={carrinho.some(j => j.id === detalhe.id)}
                  onClick={() => { adicionar(detalhe); setModalDetalhe(false) }}>
                  {carrinho.some(j => j.id === detalhe.id) ? 'No carrinho' : 'Adicionar ao carrinho'}
                </button>}
          </>}
        </section>
      </div>}
    </div>
  )
}
export default App
