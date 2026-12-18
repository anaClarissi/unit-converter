# ⚖️ Unit Converter

Uma aplicação web de conversão de unidades desenvolvida em **Java 17 e Spring Boot**, que permite converter valores entre diferentes unidades de comprimento, peso e temperatura.

O projeto utiliza **Spring MVC** para gerenciar as requisições, **Thymeleaf** para renderizar as páginas HTML e **Bootstrap** para estruturar a interface.

<br>

<div align="center">
    <img src="./public/preview.png" alt="Unit Converter Preview" width="90%" >
</div>

<br>

> **Projeto baseado no desafio do roadmap.sh:**
> https://roadmap.sh/projects/unit-converter

---

## 📌 Sobre o projeto

O **Unit Converter** é uma aplicação web que permite ao usuário realizar conversões entre diferentes unidades de medida de maneira simples e intuitiva.

A aplicação está dividida em três categorias:

- 📏 **Length:** conversão de unidades de comprimento.
- ⚖️ **Weight:** conversão de unidades de peso.
- 🌡️ **Temperature:** conversão de unidades de temperatura.

Para realizar uma conversão, o usuário informa um valor, seleciona a unidade de origem e a unidade de destino. Após enviar o formulário, o sistema processa o cálculo e apresenta o resultado na própria página.

O projeto foi desenvolvido utilizando Java e Spring Boot, explorando conceitos de Programação Orientada a Objetos, Spring MVC, manipulação de formulários, enums e integração entre backend e frontend.

---

## 🎯 Funcionalidades

### 📏 Conversão de comprimento (Length)

Permite converter valores entre oito unidades de comprimento.

| Unidade | Símbolo |
|---|---|
| Millimeter | mm |
| Centimeter | cm |
| Meter | m |
| Kilometer | km |
| Inch | in |
| Foot | ft |
| Yard | yd |
| Mile | mi |

A conversão utiliza o metro como unidade intermediária.

O processo acontece em duas etapas:

1. O valor informado é convertido para metros.
2. O valor em metros é convertido para a unidade de destino.

A implementação está na classe `UnitLengthConverter`.

---

### ⚖️ Conversão de peso (Weight)

Permite converter valores entre cinco unidades de peso.

| Unidade | Símbolo |
|---|---|
| Milligram | mg |
| Gram | g |
| Kilogram | kg |
| Ounce | oz |
| Pound | lb |

A conversão utiliza o grama como unidade intermediária.

Primeiramente, o sistema transforma o valor informado em gramas. Depois, realiza a conversão para a unidade selecionada pelo usuário.

A implementação está na classe `UnitWeightConverter`.

---

### 🌡️ Conversão de temperatura (Temperature)

Permite converter valores entre três escalas de temperatura.

| Unidade | Símbolo |
|---|---|
| Celsius | °C |
| Fahrenheit | °F |
| Kelvin | K |

Diferentemente das conversões de comprimento e peso, a temperatura utiliza fórmulas matemáticas específicas.

O Celsius é utilizado como escala intermediária.

As fórmulas implementadas são:

**Fahrenheit para Celsius**

```text
°C = (°F - 32) × 5/9
```

**Kelvin para Celsius**

```text
°C = K - 273.15
```

**Celsius para Fahrenheit**

```text
°F = (°C × 9/5) + 32
```

**Celsius para Kelvin**

```text
K = °C + 273.15
```

A implementação está na classe `UnitTemperatureConverter`.

---

### 🔄 Seleção de unidades

Em cada categoria, o usuário pode selecionar:

- A unidade de origem;
- A unidade de destino.

As opções disponíveis são carregadas dinamicamente a partir dos respectivos enums, evitando a necessidade de escrever manualmente cada opção nos templates HTML.

---

### 🧮 Exibição do resultado

Depois de enviar o formulário, o sistema executa a conversão e apresenta o resultado na própria página.

O campo de resultado é somente leitura (`readonly`), impedindo que o usuário altere diretamente o valor calculado.

---

### 🧹 Limpar formulário

Cada página possui uma opção para limpar os dados e retornar ao formulário inicial da respectiva categoria.

---

### ⚠️ Validação de entrada

Os controllers utilizam `@Valid` e `BindingResult` para verificar erros de validação.

Também existe uma verificação para impedir que a conversão seja realizada quando o valor informado é nulo.

---

## 🏗️ Arquitetura do projeto

O projeto foi organizado em pacotes para separar as responsabilidades entre os controllers, modelos de conversão e enums.

```text
unit-conveter/
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── anaclarissi/
│   │   │           └── unit_conveter/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   ├── UnitLengthController.java
│   │   │               │   ├── UnitTemperatureController.java
│   │   │               │   └── UnitWeightController.java
│   │   │               │
│   │   │               ├── model/
│   │   │               │   ├── entities/
│   │   │               │   │   ├── UnitLengthConverter.java
│   │   │               │   │   ├── UnitTemperatureConverter.java
│   │   │               │   │   └── UnitWeightConverter.java
│   │   │               │   │
│   │   │               │   └── enums/
│   │   │               │       ├── LengthUnitType.java
│   │   │               │       ├── TemperatureUnitType.java
│   │   │               │       └── WeightUnitType.java
│   │   │               │
│   │   │               └── UnitConveterApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   └── style.css
│   │       │
│   │       ├── templates/
│   │       │   ├── length/
│   │       │   │   └── LengthIndex.html
│   │       │   │
│   │       │   ├── temperature/
│   │       │   │   └── TemperatureIndex.html
│   │       │   │
│   │       │   └── weight/
│   │       │       └── WeightIndex.html
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── anaclarissi/
│                   └── unit_conveter/
│                       └── UnitConveterApplicationTests.java
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 🧩 Organização dos componentes

### Controllers

Os controllers são responsáveis por receber as requisições HTTP, preparar os dados para as páginas e coordenar a execução das conversões.

Cada categoria possui seu próprio controller.

#### `UnitLengthController`

Responsável pelas operações de conversão de comprimento.

Principais responsabilidades:

- Disponibilizar a página de conversão através de uma requisição GET.
- Receber os dados enviados pelo formulário através de POST.
- Verificar erros de validação.
- Executar o método `convert()` da classe `UnitLengthConverter`.
- Retornar a página com o resultado.

Rota:

```text
/length
```

#### `UnitWeightController`

Responsável pelas operações de conversão de peso.

Principais responsabilidades:

- Exibir o formulário de conversão.
- Receber os valores enviados pelo usuário.
- Verificar erros de validação.
- Executar a conversão.
- Retornar o resultado na página.

Rota:

```text
/weight
```

#### `UnitTemperatureController`

Responsável pelas operações de conversão de temperatura.

Principais responsabilidades:

- Exibir o formulário de conversão.
- Receber os valores enviados pelo usuário.
- Verificar erros de validação.
- Executar as fórmulas de conversão.
- Retornar o resultado na página.

Rota:

```text
/temperature
```

---

### Model / Entities

Contém as classes responsáveis por representar os dados e implementar as regras matemáticas de conversão.

#### `UnitLengthConverter`

Possui os atributos:

```java
private Double value;
private Double result;
private LengthUnitType unitConverterFrom;
private LengthUnitType unitConverterTo;
```

O método principal é:

```java
public void convert()
```

Ele coordena duas operações:

- `convertToMeter()`: transforma o valor original em metros.
- `convertFromMeter()`: transforma o valor em metros na unidade desejada.

#### `UnitWeightConverter`

Possui os atributos:

```java
private Double value;
private Double result;
private WeightUnitType unitConverterFrom;
private WeightUnitType unitConverterTo;
```

O método `convert()` utiliza duas operações:

- `convertToGram()`: transforma o valor original em gramas.
- `convertFromGram()`: transforma o valor em gramas na unidade desejada.

#### `UnitTemperatureConverter`

Possui os atributos:

```java
private Double value;
private Double result;
private TemperatureUnitType unitConverterFrom;
private TemperatureUnitType unitConverterTo;
```

O método `convert()` coordena:

- `convertToCelsius()`: transforma a temperatura original em Celsius.
- `convertFromCelsius()`: transforma o valor em Celsius na escala desejada.

Essa organização mantém as fórmulas de conversão dentro das respectivas classes.

---

### Enums

Os enums definem as unidades disponíveis em cada categoria.

Além de representar as unidades, armazenam seus nomes e símbolos.

#### `LengthUnitType`

Define as oito unidades de comprimento disponíveis.

#### `WeightUnitType`

Define as cinco unidades de peso disponíveis.

#### `TemperatureUnitType`

Define as três escalas de temperatura disponíveis.

Cada enum possui dois atributos:

```java
private final String value;
private final String label;
```

- `value`: nome da unidade apresentado na interface.
- `label`: símbolo utilizado para identificar a unidade.

Os enums também facilitam a geração dinâmica das opções dos campos `select` nos formulários Thymeleaf.

---

### Application

A classe principal da aplicação é:

```java
UnitConveterApplication
```

Ela utiliza a anotação:

```java
@SpringBootApplication
```

E inicializa a aplicação através do método `main()`:

```java
public static void main(String[] args) {
    SpringApplication.run(UnitConveterApplication.class, args);
}
```

---

## 🔁 Fluxo de funcionamento

O funcionamento da aplicação segue um fluxo semelhante nas três categorias.

```text
Usuário acessa a aplicação
          |
          v
Seleciona a categoria
          |
          v
Controller recebe GET
          |
          v
Controller prepara o modelo
          |
          v
Thymeleaf renderiza o formulário
          |
          v
Usuário informa o valor
e seleciona as unidades
          |
          v
Controller recebe POST
          |
          v
Verificação dos dados
          |
          v
Método convert()
          |
          v
Execução dos cálculos
          |
          v
Resultado apresentado
na página HTML
```

Essa divisão permite manter a interação com o usuário nos controllers e as operações matemáticas nas classes de conversão.

---

## 🖥️ Interface da aplicação

A interface utiliza HTML, CSS, Thymeleaf e Bootstrap.

As páginas são organizadas por categoria:

| Página | Template |
|---|---|
| Comprimento | `LengthIndex.html` |
| Peso | `WeightIndex.html` |
| Temperatura | `TemperatureIndex.html` |

A navegação permite alternar entre as três categorias sem precisar retornar à página inicial.

### Tecnologias da interface

- **HTML5:** estruturação das páginas.
- **CSS3:** personalização dos estilos.
- **Bootstrap 5.3.9:** componentes e layout responsivo.
- **Thymeleaf:** integração entre os dados do Java e os templates HTML.

O Thymeleaf também é utilizado para gerar dinamicamente as opções dos campos de seleção e apresentar os resultados das conversões.

---

## 🧪 Testes automatizados

O projeto possui uma estrutura inicial de testes utilizando JUnit 5 e as dependências de teste do Spring Boot.

Atualmente, existe a classe:

```text
UnitConveterApplicationTests
```

Ela contém o teste:

```java
@Test
void contextLoads() {
}
```

Esse teste verifica se o contexto da aplicação Spring consegue ser inicializado corretamente.

A cobertura dos cálculos de conversão ainda pode ser ampliada com testes específicos para cada categoria, verificando diferentes unidades, valores e resultados esperados.

---

## 🛠️ Tecnologias utilizadas

- **Java 17**
- **Spring Boot 4.2.0**
- **Spring MVC**
- **Spring Boot Validation**
- **Thymeleaf**
- **HTML5**
- **CSS3**
- **Bootstrap 5.3.9**
- **Maven**
- **JUnit 5**
- **Git**
- **GitHub**

### Conceitos praticados

- Programação Orientada a Objetos.
- Encapsulamento.
- Classes e objetos.
- Construtores.
- Métodos e atributos.
- Enums.
- Estruturas `switch`.
- Operações matemáticas.
- Separação de responsabilidades.
- Spring Boot.
- Spring MVC.
- Controllers.
- Requisições HTTP GET e POST.
- Model e ModelAttribute.
- BindingResult.
- Validação de dados.
- Thymeleaf.
- Integração entre backend e frontend.
- Testes de inicialização da aplicação.

---

## ▶️ Como executar o projeto

### Pré-requisitos

Antes de executar a aplicação, você precisa ter instalado:

- Java 17 ou superior.
- Git (opcional, para clonar o repositório).

O projeto utiliza Maven Wrapper, portanto não é necessário instalar o Maven separadamente.

### 1. Clone o repositório

```bash
git clone https://github.com/anaClarissi/unit-converter.git
```

### 2. Acesse a pasta do projeto

```bash
cd unit-conveter
```

### 3. Execute a aplicação

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

### 4. Acesse no navegador

Depois que a aplicação iniciar, acesse:

```text
http://localhost:8080
```

A partir da página inicial, você poderá escolher entre as categorias de comprimento, peso e temperatura.

### 5. Execute os testes

No Linux ou macOS:

```bash
./mvnw test
```

No Windows:

```bash
mvnw.cmd test
```

---

## 🔎 Decisões de implementação

Uma das principais decisões do projeto foi separar as conversões em três classes diferentes, permitindo que cada categoria tenha suas próprias regras matemáticas.

Embora todas as conversões tenham uma estrutura semelhante, suas fórmulas e unidades são diferentes.

Por exemplo:

```text
UnitLengthConverter
        |
        v
     convert()
        |
        v
 convertToMeter()
        |
        v
 convertFromMeter()
```

O mesmo princípio é utilizado nas conversões de peso e temperatura.

Outra decisão importante foi utilizar enums para representar as unidades disponíveis.

Isso evita trabalhar diretamente com textos soltos durante os cálculos e permite utilizar os valores dos enums para gerar as opções dos formulários.

Além disso, os controllers foram separados por categoria, mantendo as rotas e a interação com cada formulário organizadas.

---

## 🚧 Possíveis melhorias futuras

O projeto pode evoluir com novas funcionalidades e melhorias na organização do código.

### 🧪 Ampliar os testes automatizados

Criar testes específicos para as três classes de conversão.

Alguns cenários que poderiam ser testados:

- Conversões entre todas as unidades disponíveis.
- Conversão de uma unidade para ela mesma.
- Valores decimais.
- Valores iguais a zero.
- Valores negativos, conforme as regras de cada categoria.
- Precisão dos resultados matemáticos.

### 🏗️ Criar uma camada de Services

Atualmente, os cálculos são executados diretamente nas classes do modelo.

Uma possível evolução seria criar uma camada de serviços para centralizar os casos de uso e separar ainda mais as responsabilidades da aplicação.

### 🔢 Melhorar a precisão dos cálculos

Atualmente, as conversões utilizam `Double` e alguns fatores aproximados.

Uma melhoria seria utilizar `BigDecimal` para oferecer maior controle sobre a precisão numérica, além de revisar os fatores de conversão e definir regras de arredondamento.

### ⚠️ Aprimorar as validações

Adicionar validações específicas para cada categoria, como:

- Impedir valores nulos.
- Validar os limites permitidos.
- Verificar valores incompatíveis com as regras físicas de cada unidade.
- Apresentar mensagens de erro mais específicas.

### ➕ Adicionar novas categorias

A aplicação poderia receber novas categorias de conversão, como:

- Área;
- Volume;
- Velocidade;
- Tempo;
- Dados digitais.

### 🎨 Melhorar a interface

Outras possibilidades incluem:

- Aprimorar a identidade visual.
- Adicionar ícones para as categorias.
- Melhorar a apresentação dos resultados.
- Adicionar um botão para inverter as unidades de origem e destino.
- Melhorar a experiência em dispositivos móveis.

---

## 📚 Origem do projeto

O Unit Converter foi desenvolvido como um projeto de estudo e prática de desenvolvimento de aplicações web utilizando Java e Spring Boot.

O objetivo foi explorar a criação de uma aplicação que integra operações matemáticas, processamento de formulários, controllers e templates HTML.

O projeto também representa uma oportunidade de praticar a utilização do Spring MVC e a integração entre o backend Java e a interface construída com Thymeleaf.

🔗 **Repositório:**

https://github.com/anaClarissi/unit-converter

---

## 👩‍💻 Sobre mim

Olá! Eu sou **Ana Clarissi**, estudante de Ciência da Computação e desenvolvedora em formação, interessada principalmente em desenvolvimento de software e programação.

Este projeto faz parte da minha jornada de aprendizado com **Java e Spring Boot**, na qual busco desenvolver aplicações cada vez mais organizadas, compreender melhor a arquitetura de software e colocar em prática os conceitos estudados.

### 🔗 Me encontre

**GitHub:**

https://github.com/anaClarissi

**LinkedIn:**

https://www.linkedin.com/in/anaclarissi/

**Frontend Mentor:**

https://www.frontendmentor.io/profile/anaClarissi

**roadmap.sh:**

https://roadmap.sh/u/anaclarissi

---

## ⭐ Objetivo do projeto

Mais do que desenvolver uma ferramenta de conversão, este projeto teve como objetivo praticar a construção de uma aplicação web utilizando Java e Spring Boot.

Durante o desenvolvimento, foram explorados conceitos como:

```text
Java 17
   |
   v
Programação Orientada a Objetos
   |
   v
Spring Boot
   |
   v
Spring MVC
   |
   v
Controllers e Models
   |
   v
Thymeleaf
   |
   v
Integração Backend / Frontend
   |
   v
Testes automatizados
```

O projeto representa mais uma etapa de aprendizado e prática na construção de aplicações utilizando o ecossistema Java.

---

## 📄 Licença

Este projeto foi desenvolvido para fins de estudo e prática de programação.

Sinta-se à vontade para explorar o código e utilizá-lo como referência para seus próprios estudos.