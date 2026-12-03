# Agenda de Compromissos

Trabalho de Programação Orientada a Objetos em Java (Swing).

## Funcionalidades
- Cadastro de contatos
- Cadastro de locais
- Cadastro de compromissos: contato, local, data, hora e observação

Os dados são gravados no arquivo `agenda.dat`, criado na pasta de execução.

## Como executar (Java 8 ou superior)

Na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/agenda/*.java src/agenda/*/*.java
java -cp out agenda.Main
```

## Organização
- `modelo`: classes Contato, Local e Compromisso
- `dados`: armazenamento e gravação em arquivo
- `tela`: interface gráfica

## Conceitos de POO usados
- Encapsulamento: atributos privados com getters e setters
- Herança: as três telas de cadastro estendem `TelaCadastro`
- Abstração e polimorfismo: métodos abstratos implementados por cada tela
- Associação: `Compromisso` referencia um `Contato` e um `Local`
