markdown
# Conversor de Temperatura (Java Servlets & Selenium)

Aplicação web desenvolvida em Java utilizando **Jakarta Servlets** e **Apache Tomcat 10.1** para realizar a conversão dinâmica de temperaturas entre **Celsius (°C)** e **Fahrenheit (°F)**, acompanhada de testes funcionais automatizados de ponta a ponta (E2E) com **Selenium WebDriver** e **JUnit 5**. 

---

## Funcionalidades
- Interface web simples em HTML com seleção de escala de conversão (`Celsius -> Fahrenheit` ou `Fahrenheit -> Celsius`).
- Processamento de requisições HTTP via Servlet sem uso de frameworks externos.
- Retorno dinâmico da página HTML com o resultado formatado.
- Suíte de testes automatizados validando os fluxos principais da aplicação no navegador.
- **Conversão Celsius → Fahrenheit (`C_TO_F`):** Recebe um valor numérico via formulário web e retorna a temperatura convertida.
- **Conversão Fahrenheit → Celsius (`F_TO_C`):** Processa a requisição no Servlet e exibe o resultado dinamicamente na interface.
- **Testes Automatizados E2E:** Validação automática do fluxo do usuário no navegador (preenchimento de formulário, seleção de opção, clique no botão de envio e verificação do resultado na tela).

---

## Tecnologias Utilizadas
- **Linguagem:** Java 21
- **Web / Backend:** Jakarta Servlets & HTML5/ CSS3
- **Servidor de Aplicação:** Apache Tomcat 10
- **Gerenciador de Dependências e Build:** Apache Maven
- **Testes Automatizados:** JUnit & Selenium WebDriver (ChromeDriver)
- **Ambiente de Desenvolvimento:** Linux & Eclipse IDE


---

## Como Executar o Projeto

### Pré-requisitos
- JDK 17+ instalado
- Apache Maven instalado
- Apache Tomcat 10 configurado
- Google Chrome instalado (para execução dos testes)

### Passo a passo
1. **Clone o repositório:**
   ```bash
   git clone https://github.com
   cd ConversorTemperatura
   ```

2. **Gere o pacote `.war` com o Maven:**
   ```bash
   mvn clean package -DskipTests
   ```

3. **Faça o deploy no Tomcat 10:**
   Copie o arquivo gerado em `target/ConversorTemperatura.war` para a pasta `webapps/` do seu Tomcat e inicie o servidor.

4. **Acesse no navegador:**
   ```text
   http://localhost:8080/ConversorTemperatura/index.html
   ```

---

## Testes Automatizados (Selenium)
Com a aplicação rodando no Tomcat, execute os testes funcionais via Maven ou pela sua IDE (Eclipse/IntelliJ):

```bash
mvn test
```

**Cenários validados:**
- Conversão de `100 °C` para `212 °F`.
- Conversão de `212 °F` para `100 °C`.


## Estrutura do Projeto

```text
ConversorTemperatura/
├── src/
│   ├── main/
│   │   ├── java/com/conversor/
│   │   │   └── ConversorServlet.java       # Controlador que processa as requisições HTTP
│   │   └── webapp/
│   │       └── index.html                  # Interface do usuário
│   └── test/
│       └── java/com/conversor/
│           └── ConversorSeleniumTest.java  # Suíte de testes automatizados com JUnit 5 e Selenium
└── pom.xml                                 # Configurações e dependências do Maven
```

---



## Aprendizados e Desafios Superados

Durante o desenvolvimento deste projeto em ambiente **Linux**, realizei a configuração manual do servidor **Apache Tomcat 10.1** via terminal, o gerenciamento de dependências com **Maven** e a integração entre **JUnit 5** e **Selenium WebDriver** para garantir que a aplicação respondesse corretamente às interações reais do navegador.
