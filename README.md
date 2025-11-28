# Sistema de Processamento de Pedidos com Apache Kafka

Este projeto demonstra uma arquitetura de microsserviços orientada a eventos utilizando Apache Kafka para comunicação assíncrona entre um serviço produtor de pedidos e serviços consumidores.

## 📋 Visão Geral

O sistema é composto por:
- **Cluster Kafka**: 3 Brokers Kafka e 1 Zookeeper para alta disponibilidade e tolerância a falhas.
- **Producer (Produtor)**: Uma API REST Spring Boot que recebe pedidos e publica eventos no tópico `pedido.criado`.
- **Consumers (Consumidores)**: Aplicações Spring Cloud Stream que escutam o tópico e processam os pedidos. Existem duas instâncias de consumidores simulando grupos de consumo.

## 🚀 Componentes

| Componente | Descrição | Porta |
|------------|-----------|-------|
| **Zookeeper** | Coordenação do cluster Kafka | 2181 |
| **Kafka Brokers** | Brokers de mensagens (kafka1, kafka2, kafka3) | 9092, 9093, 9094 |
| **Producer** | API para criação de pedidos | 8080 |
| **Consumer 1 & 2** | Processadores de mensagens | N/A (Logs) |

## 🛠️ Pré-requisitos

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)

## ▶️ Como Executar

1. Clone o repositório e navegue até a pasta do projeto.
2. Inicie o ambiente com o Docker Compose:

```bash
docker-compose up -d --build
```

Isso irá construir as imagens das aplicações Java e iniciar todos os contêineres necessários. Aguarde alguns instantes até que o Kafka e as aplicações estejam totalmente operacionais.

## 🧪 Como Testar

### 1. Enviar um Pedido (Producer)

Utilize o `curl` ou qualquer cliente HTTP (como Postman) para enviar uma requisição POST para o serviço Producer:

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"name": "Notebook Gamer", "price": 4500.00}'
```

**Resposta esperada:**
```
Pedido criado e mensagem publicada com ID <UUID>
```

### 2. Verificar o Processamento (Consumers)

Verifique os logs dos consumidores para confirmar que a mensagem foi recebida. Neste ambiente, os consumidores estão configurados em **grupos de consumo diferentes**, o que significa que ambos receberão uma cópia de cada mensagem (modelo Pub/Sub).

```bash
# Verificar logs do consumer 1
docker logs -f consumer1

# Verificar logs do consumer 2
docker logs -f consumer2
```

Você deverá ver uma saída similar a:
```
Mensagem recebida: Order[name=Notebook Gamer, price=4500.0]
```

## ⚙️ Configuração

O projeto utiliza as seguintes configurações principais:

- **Tópico Kafka**: `pedido.criado`
- **Partições**: 5 (configurado no Producer)
- **Fator de Replicação**: 2
- **Frameworks**: Spring Boot, Spring Kafka, Spring Cloud Stream

Para alterar configurações do Kafka ou das aplicações, edite o arquivo `docker-compose.yml` ou os arquivos `application.yml` dentro de cada módulo.
