
const formTubo = document.getElementById("formTubo");
const mensagem = document.getElementById("mensagem");
const listaTubos = document.getElementById("listaTubos");

formTubo.addEventListener("submit", async function(event) {
    event.preventDefault();

    const tubo = {
        codigo: document.getElementById("codigo").value,
        diametro: Number(document.getElementById("diametro").value),
        comprimento: Number(document.getElementById("comprimento").value),
        destino: document.getElementById("destino").value,
        lote: document.getElementById("lote").value
    };

    try {
        const resposta = await fetch("/tubos", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(tubo)
        });

        if (!resposta.ok) {
            throw new Error("Erro ao cadastrar tubo. HTTP " + resposta.status);
        }

        mensagem.textContent = "Tubo cadastrado com sucesso!";
        mensagem.style.color = "green";

        formTubo.reset();
        await listarTubos();

    } catch (erro) {
        mensagem.textContent = erro.message;
        mensagem.style.color = "red";
    }
});



async function listarTubos() {
    try {
        const resposta = await fetch("/tubos");

        if (!resposta.ok) {
            throw new Error("Erro ao consultar tubos");
        }

        const tubos = await resposta.json();
        atualizarIndicadores(tubos);
        exibirTubos(tubos);

    } catch (erro) {
        listaTubos.textContent = erro.message;
    }
}

function exibirTubos(tubos) {
    listaTubos.innerHTML = "";

    if (tubos.length === 0) {
        listaTubos.textContent = "Nenhum tubo cadastrado.";
        return;
    }

    tubos.forEach(tubo => {
        const elemento = document.createElement("div");
        elemento.className = "tubo";

        const titulo = document.createElement("h3");
        titulo.textContent = `Tubo ${tubo.codigo}`;
        const completo =
            tubo.sensores.length === 4 && tubo.placa != null;

        const status = document.createElement("span");

        status.className = completo
            ? "status status-completo"
            : "status status-incompleto";

        status.textContent = completo
            ? "Completo"
            : "Incompleto";

        const cabecalho = document.createElement("div");
        cabecalho.className = "cabecalho-tubo";

        cabecalho.append(titulo, status);

        const detalhes = document.createElement("p");
        detalhes.textContent =
            `Diâmetro: ${tubo.diametro} | ` +
            `Comprimento: ${tubo.comprimento} | ` +
            `Destino: ${tubo.destino} | ` +
            `Lote: ${tubo.lote}`;

        const placa = document.createElement("p");
        placa.textContent = tubo.placa
            ? `Placa: lote ${tubo.placa.lote}, série ${tubo.placa.serie}`
            : "Placa: não cadastrada";

        const sensoresTitulo = document.createElement("strong");
        sensoresTitulo.textContent =
            `Sensores (${tubo.sensores.length}/4):`;

        const listaSensores = document.createElement("ul");

        tubo.sensores.forEach(sensor => {
            const item = document.createElement("li");
            item.textContent =
                `${sensor.cor} — Lote: ${sensor.lote}, Série: ${sensor.serie}`;

                const indicadorCor = document.createElement("span");

                indicadorCor.className =
                    "sensor-cor " + sensor.cor.toLowerCase();

                item.prepend(indicadorCor);

            listaSensores.appendChild(item);
        });

        elemento.append(
            cabecalho,
            detalhes,
            placa,
            sensoresTitulo,
            listaSensores
        );

        listaTubos.appendChild(elemento);
    });
}



document.getElementById("btnListar")
    .addEventListener("click", listarTubos);

listarTubos();

const formSensor = document.getElementById("formSensor");
const mensagemSensor = document.getElementById("mensagemSensor");

formSensor.addEventListener("submit", async function(event) {
    event.preventDefault();

    const codigo = document.getElementById("codigoSensor").value.trim();

    const sensor = {
        cor: document.getElementById("corSensor").value,
        lote: Number(document.getElementById("loteSensor").value),
        serie: Number(document.getElementById("serieSensor").value)
    };

    try {
        const resposta = await fetch(
            `/sensores?codigo=${encodeURIComponent(codigo)}`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(sensor)
            }
        );

        if (!resposta.ok) {
            throw new Error(
                "Erro ao cadastrar sensor. HTTP " + resposta.status
            );
        }

        mensagemSensor.textContent = "Sensor cadastrado com sucesso!";
        mensagemSensor.style.color = "green";

        formSensor.reset();
        await listarTubos();

    } catch (erro) {
        mensagemSensor.textContent = erro.message;
        mensagemSensor.style.color = "red";
    }
});


const formPlaca = document.getElementById("formPlaca");
const mensagemPlaca = document.getElementById("mensagemPlaca");

formPlaca.addEventListener("submit", async function(event) {
    event.preventDefault();

    const codigo = document.getElementById("codigoPlaca").value.trim();

    const placa = {
        lote: Number(document.getElementById("lotePlaca").value),
        serie: Number(document.getElementById("seriePlaca").value)
    };

    try {
        const resposta = await fetch(
            `/placas?codigo=${encodeURIComponent(codigo)}`,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(placa)
            }
        );

        if (!resposta.ok) {
            throw new Error(
                "Erro ao cadastrar placa. HTTP " + resposta.status
            );
        }

        mensagemPlaca.textContent = "Placa cadastrada com sucesso!";
        mensagemPlaca.style.color = "green";

        formPlaca.reset();
        await listarTubos();

    } catch (erro) {
        mensagemPlaca.textContent = erro.message;
        mensagemPlaca.style.color = "red";
    }
});


const btnBuscar = document.getElementById("btnBuscar");
const codigoBusca = document.getElementById("codigoBusca");
const mensagemBusca = document.getElementById("mensagemBusca");

btnBuscar.addEventListener("click", async function() {
    const codigo = codigoBusca.value.trim();

    if (!codigo) {
        mensagemBusca.textContent = "Informe o código do tubo.";
        mensagemBusca.style.color = "red";
        return;
    }

    try {
        const resposta = await fetch(
            `/tubos/buscar?codigo=${encodeURIComponent(codigo)}`
        );

        if (!resposta.ok) {
            if (resposta.status === 404) {
                throw new Error("Tubo não encontrado.");
            }

            throw new Error("Erro ao buscar tubo.");
        }

        const tubo = await resposta.json();

        mensagemBusca.textContent = "Tubo encontrado!";
        mensagemBusca.style.color = "green";

        // Reaproveitaremos a listagem na próxima melhoria
        exibirTubos([tubo]);

    } catch (erro) {
        mensagemBusca.textContent = erro.message;
        mensagemBusca.style.color = "red";
    }
});

function atualizarIndicadores(tubos) {
    const total = tubos.length;

    const completos = tubos.filter(tubo =>
        tubo.sensores.length === 4 && tubo.placa != null
    ).length;

    const incompletos = total - completos;

    document.getElementById("totalTubos").textContent = total;

    document.getElementById("tubosCompletos").textContent = completos;

    document.getElementById("tubosIncompletos").textContent = incompletos;
}




