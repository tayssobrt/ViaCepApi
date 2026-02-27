# ViaCEP API Consumer

API REST desenvolvida em Spring Boot para consulta de endereços a partir de CEPs brasileiros, consumindo a API pública [ViaCEP](https://viacep.com.br).

---

## 🚀 Tecnologias

- Java 17
- Spring Boot
- Spring Web (RestTemplate)
- Lombok

---

## 📁 Estrutura do Projeto

```
src/main/java/com/ViaCep/ViaCep/
├── config/
│   └── RestTemplateConfig.java
├── dto/
│   └── EnderecoDTO.java
├── service/
│   └── ViaCepService.java
├── controller/
│   └── EnderecoController.java
└── ViaCepApplication.java
```

---

## ▶️ Como executar

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/viacep.git

# Acesse a pasta
cd viacep

# Execute o projeto
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

---

## 📡 Endpoints

### Buscar endereço por CEP

```
GET /enderecos/{cep}
```

**Exemplo:**
```
GET http://localhost:8080/enderecos/01310100
```

**Resposta:**
```json
{
  "cep": "01310-100",
  "logradouro": "Avenida Paulista",
  "complemento": "de 1 a 610 - lado par",
  "bairro": "Bela Vista",
  "localidade": "São Paulo",
  "uf": "SP",
  "ibge": "3550308",
  "ddd": "11"
}
```

---

## ⚠️ Erros possíveis

| Status | Motivo |
|--------|--------|
| `400` | CEP inválido (não contém 8 dígitos) |
| `404` | CEP não encontrado |
| `500` | Erro ao consultar a ViaCEP |

---

## 📌 Observações

- O CEP pode ser enviado com ou sem traço: `01310-100` ou `01310100`
- A API utiliza a [ViaCEP](https://viacep.com.br) como fonte de dados
