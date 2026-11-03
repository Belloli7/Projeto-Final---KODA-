import { useEffect, useState } from 'react'
import './App.css'

type Jogo = {
  id: number
  titulo: string
  descricao: string
  preco: number
  imagemUrl: string | null
  categorias: string
}
const jogosExemplo: Jogo[] = [
  {
    id: 1,
    titulo: 'Ecos do Abismo',
    descricao: 'Explore um mundo submerso cheio de mistérios.',
    preco: 89.9,
    imagemUrl: '/capas/ecos_do_abismo_sem_genero.png',
    categorias: 'Aventura',
  },
  {
    id: 2,
    titulo: 'Neon Drift',
    descricao: 'Dispute corridas em uma cidade iluminada por neon.',
    preco: 59.9,
    imagemUrl: '/capas/neon_drift_sem_genero.png',
    categorias: 'Corrida',
  },
  {
    id: 3,
    titulo: 'Última Fronteira',
    descricao: 'Enfrente desafios em uma galáxia distante.',
    preco: 119.9,
    imagemUrl: '/capas/ultima_fronteira_sem_genero.png',
    categorias: 'Ação',
  },
  {
    id: 4,
    titulo: 'Reinos de Eldoria',
    descricao: 'Crie seu caminho em um reino de fantasia.',
    preco: 79.9,
    imagemUrl: '/capas/reinos_de_eldoria_sem_genero.png',
    categorias: 'RPG',
  },
]

function App() {
  const [jogos, setJogos] = useState<Jogo[]>([])
  const [busca, setBusca] = useState('')
  const [generoSelecionado, setGeneroSelecionado] = useState('Todos')
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')

useEffect(() => {
  fetch('http://localhost:8080/api/jogos')
    .then((resposta) => {
      if (!resposta.ok) {
        throw new Error('A API respondeu com erro.')
      }
      return resposta.json()
    })
    .then((dados: Jogo[]) => setJogos(dados))
    .catch(() => {
  setJogos(jogosExemplo)
  setErro('API indisponível. Mostrando jogos de exemplo.')
})
    .finally(() => setCarregando(false))
}, [])
  const generos = [
    'Todos',
    ...new Set(
      jogos.flatMap((jogo) =>
        jogo.categorias
          .split(',')
          .map((categoria) => categoria.trim())
          .filter(Boolean),
      ),
    ),
  ]

  const jogosFiltrados = jogos.filter((jogo) => {
    const textoBusca = `${jogo.titulo} ${jogo.descricao}`.toLowerCase()
    const combinaBusca = textoBusca.includes(busca.toLowerCase())

    const categorias = jogo.categorias
      .split(',')
      .map((categoria) => categoria.trim())

    const combinaGenero =
      generoSelecionado === 'Todos' ||
      categorias.includes(generoSelecionado)

    return combinaBusca && combinaGenero
  })

  return (
    <div className="app">
      <header className="header">
        <div className="logo">K<span>O</span>DA.</div>

        <nav>
          <a href="#inicio">Início</a>
          <a href="#catalogo">Explorar</a>
        </nav>

        <div className="header-tag">KODA BETA</div>
      </header>

      <main id="inicio" className="hero">
        <div className="hero-content">
          <span className="subtitle">O SEU UNIVERSO GAMER</span>

          <h1>
            Sua próxima aventura
            <span> começa aqui.</span>
          </h1>

          <p>
            Explore novos mundos, descubra jogos incríveis e construa sua
            própria biblioteca digital.
          </p>

          <a href="#catalogo" className="btn-primary">
            Explorar jogos →
          </a>
        </div>

        <div className="hero-visual">
          <div className="koda-symbol">K.</div>
        </div>
      </main>

      <section id="catalogo" className="catalogo">
        <span className="subtitle">DESCUBRA</span>
        <h2>Explore novos universos.</h2>
        <p>Encontre sua próxima aventura.</p>

        <div className="catalogo-controles">
          <input
            type="search"
            placeholder="Buscar jogo..."
            value={busca}
            onChange={(evento) => setBusca(evento.target.value)}
            aria-label="Buscar jogo pelo nome"
          />

          <div className="filtros">
            {generos.map((genero) => (
              <button
                key={genero}
                className={
                  generoSelecionado === genero ? 'filtro ativo' : 'filtro'
                }
                onClick={() => setGeneroSelecionado(genero)}
              >
                {genero}
              </button>
            ))}
          </div>
        </div>

        {carregando && <p>Carregando jogos...</p>}
        {erro && <p className="sem-resultados">{erro}</p>}

        {!carregando && !erro && jogos.length === 0 && (
          <p className="sem-resultados">
            A API conectou, mas não há jogos ativos cadastrados no catálogo.
          </p>
        )}

        {!carregando && !erro && jogos.length > 0 && jogosFiltrados.length === 0 && (
          <p className="sem-resultados">Nenhum jogo encontrado.</p>
        )}

        {!carregando && jogosFiltrados.length > 0 && (
          <div className="jogos-grid">
            {jogosFiltrados.map((jogo) => (
              <article className="jogo-card" key={jogo.id}>
                <div className={`jogo-capa capa-${jogo.id}`}>
                  {jogo.imagemUrl && (
                    <img
                      className="jogo-imagem"
                      src={jogo.imagemUrl}
                      alt={`Capa de ${jogo.titulo}`}
                    />
                  )}
                  <span>{jogo.categorias || 'Jogo'}</span>
                </div>

                <div className="jogo-info">
                  <h3>{jogo.titulo}</h3>
                  <p>{jogo.descricao}</p>
                  <strong>
                    {Number(jogo.preco).toLocaleString('pt-BR', {
                      style: 'currency',
                      currency: 'BRL',
                    })}
                  </strong>
                </div>
              </article>
            ))}
          </div>
        )}
      </section>
    </div>
  )
}

export default App