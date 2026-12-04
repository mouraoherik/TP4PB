Sistema da Oficina de Luthieria

API REST para gerenciar o atendimento de uma oficina de luthieria (conserto e
manutenção de instrumentos musicais): cadastro de clientes e instrumentos,
abertura de pedidos de serviço e acompanhamento da fase de cada pedido.

> Projeto de bloco — [ADS |Infnet] · [Herik Michael Mourão da Silva]

### Endpoints

### Clientes

| Requisição | Método | Rota | Sucesso | Erros |
| :--- | :--- | :--- | :--- | :--- |
| Listar | GET | `/clientes` | 200 | – |
| Buscar por id | GET | `/clientes/{id}` | 200 | 404 |
| Salvar | POST | `/clientes` | 201 | 400 |
| Atualizar | PUT | `/clientes/{id}` | 200 | 400, 404 |
| Deletar | DELETE | `/clientes/{id}` | 204 | 404 |

### Instrumentos

| Requisição | Método | Rota | Sucesso | Erros |
| :--- | :--- | :--- | :--- | :--- |
| Listar | GET | `/instrumentos` | 200 | – |
| Buscar por id | GET | `/instrumentos/{id}` | 200 | 404 |
| Salvar | POST | `/instrumentos` | 201 | 400 (cliente inexistente) |
| Atualizar | PUT | `/instrumentos/{id}` | 200 | 400, 404 |
| Deletar | DELETE | `/instrumentos/{id}` | 204 | 404 |

### Pedidos

| Requisição | Método | Rota | Sucesso | Erros |
| :--- | :--- | :--- | :--- | :--- |
| Listar | GET | `/pedidos` | 200 | – |
| Buscar por id | GET | `/pedidos/{id}` | 200 | 404 |
| Salvar | POST | `/pedidos` | 201 | 400 (cliente ou instrumento inexistente) |
| Atualizar | PUT | `/pedidos/{id}` | 200 | 400, 404 |
| Atualizar Status | PUT | `/pedidos/{id}` | 200 | 400 |
| Atualizar Data Entrega | PUT | `/pedidos/{id}` | 200 | 400 |
| Atualizar | PUT | `/pedidos/{id}` | 200 | 400 |
| Deletar | DELETE | `/pedidos/{id}` | 204 | 404 |

### Comprovante

| Requisição | Método | Rota | Sucesso | Erros |
| :--- | :--- | :--- | :--- | :--- |
| Emitir | GET | `/comprovante/{idPedido}` | 200 | 404 |

### Exemplos de corpo (JSON)

**Cliente** (`POST /clientes`)

```json
{
  "nome": "Rafael Costa",
  "telefone": "21991234567",
  "email": "rafael.costa@dominio.com.br",
  "endereco": "Av. Amaral Peixoto, 500"
}
```

**Instrumento** (`POST /instrumentos`). O `idCliente` precisa existir.

```json
{
  "idCliente": 1,
  "tipoInstrumento": "Saxofone tenor",
  "marca": "Yamaha",
  "Modelo": "YTS-280",
  "numeroSerie": "J849201"
}
```

**Pedido** (`POST /pedidos`). O `idCliente` e o `idInstrumento` precisam existir.
O `dataEntrega` é opcional.

```json
{
  "idCliente": 1,
  "idInstrumento": 1,
  "dataEntrada": "2026-11-10",
  "dataEntrega": "2026-11-18",
  "problemaRelatado": "Vazamento na chave d'água e limpeza geral das sapatilhas",
  "preco": 450.50
}
```

### Respostas de erro

| Código | Quando acontece |
|---|---|
| `400 Bad Request` | Campo obrigatório vazio, formato inválido, ou cliente/instrumento referenciado não existe |
| `404 Not Found` | O id buscado, atualizado ou removido não existe |
