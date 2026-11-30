const form = document.querySelector("#form");
const descTransacaoInput = document.getElementById("descricao");
const valorTransacaoInput = document.getElementById("montante");
const tipoTransacaoSelect = document.getElementById("tipoTransacao");
const balancoH1 = document.querySelector("#balanco");
const listaTransacoes = document.getElementById("transacoes");

let transacoes = JSON.parse(localStorage.getItem("transacoes")) || [];
let ultimoId = parseInt(localStorage.getItem("ultimoId")) || 0;

transacoes.forEach(renderizarTransacao);
atualizarBalanco();

form.addEventListener("submit", function (event) {
  event.preventDefault();

  const descricao = descTransacaoInput.value.trim();
  const valorStr = valorTransacaoInput.value.trim();
  const tipo = tipoTransacaoSelect.value;

  if (descricao === "" || valorStr === "") {
    alert("Preencha todos os campos.");
    return;
  }

  const valor = parseFloat(valorStr);
  const valorFinal = tipo === "despesa" ? -valor : valor;

  const transacao = {
    id: ultimoId++,
    descricao,
    valor: valorFinal
  };

  transacoes.push(transacao);
  localStorage.setItem("transacoes", JSON.stringify(transacoes));
  localStorage.setItem("ultimoId", ultimoId);

  renderizarTransacao(transacao);
  atualizarBalanco();

  descTransacaoInput.value = "";
  valorTransacaoInput.value = "";
  descTransacaoInput.focus();
});

function renderizarTransacao(transacao) {
  const li = document.createElement("li");
  li.innerHTML = `${transacao.descricao} - R$${Math.abs(transacao.valor).toFixed(2).replace(".", ",")}
    <button onclick="removerTransacao(${transacao.id})">x</button>`;
  li.dataset.id = transacao.id;
  li.className = transacao.valor < 0 ? "despesa" : "receita";
  listaTransacoes.appendChild(li);
}

function removerTransacao(id) {
  transacoes = transacoes.filter(t => t.id !== id);
  localStorage.setItem("transacoes", JSON.stringify(transacoes));
  const li = document.querySelector(`li[data-id='${id}']`);
  if (li) li.remove();
  atualizarBalanco();
}

function atualizarBalanco() {
  const total = transacoes.reduce((acc, t) => acc + t.valor, 0);
  balancoH1.innerHTML = "R$" + total.toFixed(2).replace(".", ",");
}


const tipoSelect = document.getElementById("tipoTransacao");

function atualizarCorSelect() {
  tipoSelect.classList.remove("select-receita", "select-despesa");
  if (tipoSelect.value === "receita") {
    tipoSelect.classList.add("select-receita");
  } else {
    tipoSelect.classList.add("select-despesa");
  }
}

atualizarCorSelect();

tipoSelect.addEventListener("change", atualizarCorSelect);
