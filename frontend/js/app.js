"use strict";

// Primeira etapa: catalogo consultado por API. Checkout e login NAO implementados.
const API_JOGOS = "http://localhost:8080/api/jogos";
const grade = document.querySelector("#grade-jogos");
const status = document.querySelector("#status");
const total = document.querySelector("#total-jogos");
const busca = document.querySelector("#busca");
const dinheiro = new Intl.NumberFormat("pt-BR", { style: "currency", currency: "BRL" });
let jogos = [];

function limparGrade() {
  grade.replaceChildren();
}

function criarCard(jogo) {
  const card = document.createElement("article");
  card.className = "game-card";
  const capa = document.createElement("div");
  capa.className = "game-cover";
  const sigla = document.createElement("span");
  sigla.textContent = jogo.titulo.slice(0, 2).toUpperCase();
  capa.append(sigla);

  const info = document.createElement("div");
  info.className = "game-info";
  const categoria = document.createElement("span");
  categoria.className = "category";
  categoria.textContent = jogo.categorias || "Jogo digital";
  const titulo = document.createElement("h3");
  titulo.textContent = jogo.titulo;
  const descricao = document.createElement("p");
  descricao.textContent = jogo.descricao;
  const rodape = document.createElement("div");
  rodape.className = "game-bottom";
  const preco = document.createElement("span");
  preco.className = "price";
  preco.textContent = dinheiro.format(jogo.preco);
  const indisponivel = document.createElement("span");
  indisponivel.className = "unavailable";
  indisponivel.textContent = "Compra em breve";
  rodape.append(preco, indisponivel);
  info.append(categoria, titulo, descricao, rodape);
  card.append(capa, info);
  return card;
}

function renderizar() {
  const termo = busca.value.toLocaleLowerCase("pt-BR").trim();
  const filtrados = jogos.filter(jogo => jogo.titulo.toLocaleLowerCase("pt-BR").includes(termo));
  limparGrade();
  filtrados.forEach(jogo => grade.append(criarCard(jogo)));
  total.textContent = filtrados.length + (filtrados.length === 1 ? " jogo" : " jogos");
  status.textContent = filtrados.length ? "" : "Nenhum jogo encontrado.";
}

async function carregarJogos() {
  try {
    const resposta = await fetch(API_JOGOS);
    if (!resposta.ok) throw new Error("Resposta HTTP " + resposta.status);
    jogos = await resposta.json();
    renderizar();
  } catch (erro) {
    limparGrade();
    total.textContent = "Catálogo indisponível";
    status.textContent = "Não foi possível conectar à API. Inicie o PostgreSQL e o backend na porta 8080.";
    console.error("KODA - falha ao carregar catalogo:", erro);
  }
}

busca.addEventListener("input", renderizar);
carregarJogos();
