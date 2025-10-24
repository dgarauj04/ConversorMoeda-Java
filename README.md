# Conversor de Moedas - Challenge Java Alura

![Badge](https://img.shields.io/badge/Status-Concluído-brightgreen)
![Badge](https://img.shields.io/badge/Java-11%2B-blue)
![Badge](https://img.shields.io/badge/API-ExchangeRateAPI-orange)

Aplicação console em Java para conversão de moedas em tempo real, utilizando a `ExchangeRate-API` e a biblioteca `Gson` para manipulação de JSON.

## 📜 Sobre o Projeto

Este projeto é um conversor de moedas interativo, desenvolvido como parte do **Challenge de Java (Back-End)** da Alura.

O objetivo é criar uma aplicação que consome uma API de câmbio (ExchangeRate-API) para obter taxas em tempo real. O usuário interage com um menu textual no console, onde pode escolher uma das opções de conversão, inserir um valor e receber o resultado da conversão instantaneamente.

O projeto demonstra os seguintes conceitos:
* Consumo de API em Java usando `HttpClient`.
* Configuração e envio de requisições com `HttpRequest`.
* Manipulação de respostas com `HttpResponse`.
* Análise (parsing) de JSON usando a biblioteca `Gson`.
* Programação Orientada a Objetos, com responsabilidades divididas em classes.
* Interação com o usuário via console usando `Scanner`.
* Tratamento de exceções (erros de E/S, entrada inválida, falhas de API).

## ✨ Funcionalidades

* **Menu Interativo:** O usuário pode escolher entre 6 opções de conversão de moedas, além da opção de sair.
* **Taxas de Câmbio Dinâmicas:** As taxas não são estáticas; são buscadas em tempo real a cada consulta.
* **Conversões Disponíveis:**
    1.  Dólar (USD) => Real (BRL)
    2.  Real (BRL) => Dólar (USD)
    3.  Dólar (USD) => Euro (EUR)
    4.  Euro (EUR) => Dólar (USD)
    5.  Dólar (USD) => Iene (JPY)
    6.  Real (BRL) => Iene (JPY)
* **Modularidade:** O código é dividido em classes com responsabilidades únicas.
* **Tratamento de Erros:** O programa lida com entradas não numéricas e falhas na conexão com a API.

## 🛠️ Tecnologias Utilizadas

* **Java 11+**
* **Java HTTP Client** (`java.net.http`): Para realizar as requisições HTTP.
* **Gson** (`com.google.code.gson`): Biblioteca do Google para converter objetos Java em JSON e vice-versa.
* **API:** [ExchangeRate-API](https://www.exchangerate-api.com/)

## 🔧 Pré-requisitos

Antes de executar o projeto, você precisará de:

1.  **JDK 11 ou superior** instalado e configurado.
2.  **Biblioteca Gson:** Adicione a dependência do Gson ao seu projeto (via Maven, Gradle ou JAR).
3.  **Chave de API (API Key):**
    * 1. Crie uma conta gratuita em [https://www.exchangerate-api.com/](https://www.exchangerate-api.com/).
    * 2. Copie sua API Key.
    * 3. **Substitua a string `"SUA_CHAVE_API_AQUI"`** no arquivo `ApiClient.java` pela sua chave real.

## 🚀 Como Usar

1.  Clone este repositório.
2.  Configure a dependência do Gson.
3.  **Insira sua chave de API** no arquivo `ApiClient.java`.
4.  Compile e execute a classe `Principal.java`.
5.  Interaja com o menu no console.

## 📂 Estrutura do Projeto

O código está dividido em classes com responsabilidades claras:
```
src/ 
├── ApiClient.java ##Comunicação HTTP e busca das taxas.
├── Conversor.java ##Análise do JSON (Gson) e lógica do cálculo da conversão. 
└── Principal.java ##Menu, interação com o usuário (Scanner) e orquestração.
```

## 🖥️ Exemplo de Uso (Console)

```text
******************************************
Bem-vindo ao Conversor de Moedas
Escolha uma opção de conversão:
1) Dólar (USD) => Real (BRL)
...
7) Sair
******************************************
Digite a opção desejada: 1
Digite o valor que deseja converter: 150
Buscando taxa de câmbio...
----------------------------------------
Valor: 150.00 USD
Taxa de Câmbio: 1 USD = 5.2345 BRL
Valor Convertido: 785.18 BRL
----------------------------------------