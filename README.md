# Carona Tracker

Sistema de microsserviços para divisão de custos de combustível entre pessoas que fazem carona juntas.

## Sobre o Projeto

O **Carona Tracker** permite que grupos de pessoas registrem viagens compartilhadas e calculem automaticamente o valor que cada participante deve pagar, considerando distância percorrida, consumo do veículo e preço do combustível. O sistema é construído em arquitetura de microsserviços com comunicação assíncrona via RabbitMQ.

## Serviços e Portas

| Serviço                  | Porta        | Descrição                         |
|--------------------------|--------------|-----------------------------------|
| API Gateway (Nginx)      | 80           | Ponto de entrada único            |
| Auth Service             | 8081         | Autenticação JWT (Felipe)         |
| Users/Groups Service     | 8082         | Usuários e grupos (Felipe)        |
| Trips/Charges Service    | 8083         | Viagens e cobranças (Diogo)       |
| RabbitMQ                 | 5672 / 15672 | Mensageria / Painel admin         |
| SonarQube                | 9000         | Cobertura de testes               |

## Como Rodar

```bash
# Clonar o repositório
git clone https://github.com/SEU_USUARIO/carona-tracker.git
cd carona-tracker

# Subir todos os serviços
docker-compose up --build

# Subir em background
docker-compose up --build -d

# Ver logs de um serviço específico
docker-compose logs -f trips-charges-service

# Parar tudo
docker-compose down
```

## Como Acessar

- **Swagger (API de viagens):** http://localhost:8083/swagger-ui.html
- **API via Gateway:** http://localhost:80/api/trips/
- **Painel RabbitMQ:** http://localhost:15672 (guest/guest)
- **SonarQube:** http://localhost:9000 (admin/admin)

## Como Rodar os Testes e Cobertura

```bash
cd trips-charges-service
./mvnw test
# Relatório gerado em: target/site/jacoco/index.html

# Enviar para SonarQube (SonarQube deve estar rodando)
./mvnw sonar:sonar
```

Ou usando Maven diretamente:

```bash
mvn test
mvn sonar:sonar
```

## Padrões de Microsserviços Utilizados

- **API Gateway (Nginx):** ponto de entrada único que roteia requisições para os serviços internos
- **Event-Driven com RabbitMQ:** ao registrar uma viagem, um evento `trip.registered` é publicado na exchange `carona.events` para que outros serviços possam reagir de forma assíncrona

## Cálculo de Custos

A fórmula utilizada para calcular o custo total de uma viagem é:

```
totalCost = (distanceKm / fuelConsumptionKmL) × fuelPricePerLiter
costPerParticipant = totalCost / numberOfParticipants
```

**Exemplo:** 100 km, consumo 10 km/L, preço R$ 5,00/L com 2 passageiros:
- Total: (100/10) × 5,00 = **R$ 50,00**
- Por pessoa: 50,00 / 2 = **R$ 25,00**
