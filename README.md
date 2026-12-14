# Conta no terminal

Primeiro exercício da trilha de Java da DIO: um programa que simula a abertura de conta, pedindo número da conta, agência, nome do cliente e saldo pelo `Scanner`, e devolve a mensagem de boas-vindas com os dados formatados.

```java
System.out.println("Por favor, digite o número da Conta:");
String numero = scanner.nextLine();
...
System.out.println("Olá " + nome + ", obrigado por criar uma conta em nosso banco, sua agência é "
        + agencia + ", conta " + numero + " e seu saldo R$" + saldo + " já está disponível para saque.");
```

## Rodar

```bash
javac -d bin src/ContaTerminal.java
java -cp bin ContaTerminal
```

O nome do projeto (`dio-trilha-java-basico`) vem do repositório do desafio, mas o conteúdo é só este exercício.

> Projeto de estudo da trilha Java da DIO.
