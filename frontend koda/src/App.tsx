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
// Capas locais dos jogos cadastrados no PostgreSQL (arquivos em public/).
const capasPorTitulo: Record<string, string> = {
  'nebula drift': '/nebula_drift.png',
  'pixel valley': '/pixel%20valley.png',
  'chrono circuit': '/chrono_circuit.png',
  'forja do norte': '/forja_do_norte.png',
  'lendas do eclipse': '/lendas_do_eclipse.png',
  'noite no farol': '/noite_no_farol.png',
}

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
    .then((dados: Jogo[]) => {
      setJogos(
        dados.map((jogo) => ({
          ...jogo,
          imagemUrl:
            capasPorTitulo[jogo.titulo.trim().toLocaleLowerCase('pt-BR')] ??
            jogo.imagemUrl,
        })),
      )
    })
    .catch(() => {
      setJogos([])
      setErro('API indisponível. Não foi possível carregar os jogos.')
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
                      onError={(evento) => {
                        // Mantém o fundo do card se a imagem não carregar.
                        evento.currentTarget.style.display = 'none'
                      }}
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