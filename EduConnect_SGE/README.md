# EduConnect SGE — Sistema de Gestão Educacional

Projeto da faculdade em Java que reúne as fases de modelagem, relacionamentos, encapsulamento,
herança, polimorfismo, interfaces e arquitetura em camadas.

# Requisitos
- JDK 17 ou superior.
- IDE Java (IntelliJ IDEA, Eclipse ou VS Code) ou terminal.

# Como executar
1. Abra a pasta `EduConnect_SGE` na IDE.
2. Marque `src` como pasta de código-fonte, se nfor o caso.
3. Execute `Main.java`.

Pelo terminal, a partir da pasta do projeto:
```bash
javac -d out src/model/*.java src/repository/*.java src/service/*.java src/ui/*.java src/Main.java
java -cp out Main
```

# Organização
- `model`: entidades e regras básicas dos objetos.
- `repository`: armazenamento temporário em listas.
- `service`: operações e regras de negócio.
- `ui`: menu de interação pelo terminal.
- `Main`: inicialização e integração das camadas.

# Observações
- Os dados ficam em memória e são apagados quando a aplicação é encerrada.
- As senhas são mantidas apenas para demonstrar a maneira de autenticação em um exercício.
  Em um sistema real, devem ser armazenadas com hash seguro e nunca em texto puro.
- As avaliações ficam associadas ao aluno dentro da turma.
- A nota inicial `-1` representa uma avaliação ainda não corrigida.
- O menu permite testar erros como matrícula duplicada, turma inexistente e nota fora de 0 a 10.
