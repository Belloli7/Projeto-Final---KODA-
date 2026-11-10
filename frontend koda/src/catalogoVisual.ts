import type { Jogo } from './api'

/**
 * Textos e generos informados pela equipe para os seis jogos ficticios.
 * Descricoes sao apresentadas no catalogo, nos detalhes e na biblioteca,
 * mantendo IDs e precos retornados pelo backend PostgreSQL.
 */
const apresentacao: Record<string, { descricao: string; genero: string; imagem: string }> = {
  'nebula drift': {
    descricao: "Explore os confins de uma galáxia desconhecida, pilote naves futuristas e descubra os segredos escondidos entre estrelas e nebulosas. Enfrente perigos cósmicos, explore planetas misteriosos e embarque em uma aventura onde cada descoberta pode mudar o destino do universo.",
    genero: "Aventura espacial",
    imagem: '/capas/nebula_drift.jpeg',
  },
  'forja do norte': {
    descricao: "Em um reino dominado pelo gelo e por antigas lendas, um guerreiro precisa enfrentar criaturas poderosas e desvendar os mistérios de uma civilização esquecida. Forje armas lendárias, explore fortalezas congeladas e escreva sua própria história nas terras implacáveis do Norte.",
    genero: "RPG / Fantasia medieval",
    imagem: '/capas/forja_do_norte.jpeg',
  },
  'chrono circuit': {
    descricao: "Prepare-se para corridas eletrizantes em cidades futuristas iluminadas por neon. Assuma o controle de veículos de alta tecnologia, enfrente pilotos habilidosos e desafie os limites da velocidade em circuitos repletos de adrenalina. Aqui, cada milésimo de segundo pode decidir a vitória.",
    genero: "Corrida futurista / Ação",
    imagem: '/capas/chrono_circuit.jpeg',
  },
  'noite no farol': {
    descricao: "Uma ilha isolada, um farol abandonado e acontecimentos que ninguém consegue explicar. Durante uma noite de tempestade, você precisará investigar desaparecimentos misteriosos, encontrar pistas e sobreviver aos segredos que se escondem na escuridão. Mas cuidado: talvez você não esteja sozinho.",
    genero: "Terror / Investigação",
    imagem: '/capas/noite_no_farol.jpeg',
  },
  'pixel valley': {
    descricao: "Deixe a correria para trás e comece uma nova vida em um vale cheio de possibilidades. Construa sua casa, cultive plantações, cuide dos animais e transforme um pequeno terreno em uma comunidade próspera. Explore paisagens encantadoras e crie seu próprio paraíso, bloco por bloco.",
    genero: "Simulação / Construção",
    imagem: '/capas/pixel_valley.jpeg',
  },
  'lendas do eclipse': {
    descricao: "Quando um eclipse ancestral mergulha o reino em uma escuridão misteriosa, antigas forças despertam e ameaçam destruir o equilíbrio do mundo. Explore terras esquecidas, enfrente criaturas lendárias e descubra o poder de uma magia perdida. O destino do reino está em suas mãos.",
    genero: "RPG / Aventura",
    imagem: '/capas/lendas_do_eclipse.jpeg',
  },
}

function chaveTitulo(titulo: string): string {
  return titulo.trim().toLocaleLowerCase('pt-BR')
}

/** Substitui apenas a apresentacao dos seis titulos catalogados. */
export function personalizarJogo(jogo: Jogo): Jogo {
  const visual = apresentacao[chaveTitulo(jogo.titulo)]
  return visual ? { ...jogo, descricao: visual.descricao, categorias: visual.genero, imagemUrl: visual.imagem } : jogo
}

/** Imagem da capa fornecida pela equipe; para outros titulos, use a API. */
export function capaDoJogo(jogo: Jogo): string | null {
  return apresentacao[chaveTitulo(jogo.titulo)]?.imagem ?? jogo.imagemUrl
}
