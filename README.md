# AD44S — Aplicações Distribuídas e Concorrentes

Repositório com os trabalhos práticos desenvolvidos na disciplina de **Aplicações Distribuídas e Concorrentes (AD44S)** na UTFPR – Câmpus Pato Branco.

===============================================================================================

## Trabalho 2 — Contagem de Números Primos (Serial vs. Paralelo)

Implementação em Java para contar a quantidade de números primos no intervalo de `1` até `35.000.000`, comparando o desempenho entre a execução serial e a execução paralela com múltiplas threads (`java.lang.Thread`).

* **`PrimosSerial.java`:** Execução sequencial em uma única thread.
* **`PrimosParalelo2Threads.java`:** Divide o intervalo ao meio entre duas instâncias de `Worker`.
* **`PrimosParaleloDesafio.java`:** Generaliza a divisão do intervalo para `N` threads (`NUM_THREADS = 16`, ajustável para 1, 2, 4, 8 ou 16).

### Como executar
Dentro da pasta `Trabalho 2 - Primos Thread`:
```bash
javac PrimosSerial.java && java PrimosSerial
javac PrimosParalelo2Threads.java && java PrimosParalelo2Threads
javac PrimosParaleloDesafio.java && java PrimosParaleloDesafio
```

### Resultados (Speed-up e Eficiência)
| Núcleos | Tempo de Execução (s) | Speed-Up | Speed-Up Ideal | Eficiência |
| :---: | :---: | :---: | :---: | :---: |
| 1 | 52,939 | 1,0 | 1 | 1,0 |
| 2 | 34,535 | 1,5 | 2 | 0,8 |
| 4 | 20,661 | 2,6 | 4 | 0,6 |
| 6 | 15,754 | 3,4 | 6 | 0,6 |
| 8 | 12,082 | 4,4 | 8 | 0,5 |
| 16 | 8,949 | 5,9 | 16 | 0,4 |

*(Análise completa e gráfico disponíveis em `Trabalho 2 - Primos Thread/Speed-up-Primos.pdf`.)*

===============================================================================================

## Trabalho 3 — Jogo da Forca (Cliente/Servidor TCP)

Aplicação cliente-servidor em Java que implementa um **Jogo da Forca** em rede utilizando sockets TCP (`ServerSocket` e `Socket`) na porta `1024`.

* **`ForcaServidor.java`:** Aguarda a conexão de um jogador, define a palavra secreta e a dica, processa os palpites e controla o estado da partida (vitória ou derrota após 6 erros).
* **`ForcaCliente.java`:** Conecta-se ao servidor via IP, exibe a dica, a palavra oculta, o número de erros e as letras já utilizadas, validando a entrada do jogador.
* **Comunicação:** Realizada via `DataInputStream` e `DataOutputStream`, trafegando `status` (`0` jogando, `1` venceu, `2` perdeu), `erros`, `palavraOculta`, `dica` e `letrasUsadas`.

### Como executar
Dentro da pasta `Trabalho 3 - forca UDP TCP`, compile os arquivos e execute em dois terminais separados:
```bash
javac ForcaServidor.java ForcaCliente.java

# Terminal 1 (servidor)
java ForcaServidor

# Terminal 2 (cliente — use 127.0.0.1 para jogar localmente)
java ForcaCliente
```

===============================================================================================

## Trabalho 4 — Comunicação com gRPC (Java e Node.js)

Implementação prática do framework **gRPC** baseada no exemplo *Hello World* (`Greeter`), estendendo o contrato `helloworld.proto` com o novo método RPC `SayHelloAgain` além do `SayHello` original.

* **Java (`Trabalho 4/Java/`):** `helloworld.proto`, `HelloWorldServer.java` (porta `50051` com pool fixo de 2 threads via `Executors.newFixedThreadPool(2)`) e `HelloWorldClient.java`.
* **Node.js (`Trabalho 4/Node/`):** `helloworld.proto` (incluindo `SayHello`, `SayHelloStreamReply` e `SayHelloAgain`), `greeter_server.js` e `greeter_client.js` (escutando em `0.0.0.0:50051` via `@grpc/grpc-js` e `@grpc/proto-loader`).

### Como executar
* **Node.js:** Com as dependências `@grpc/grpc-js`, `@grpc/proto-loader` e `minimist` instaladas:
  ```bash
  node greeter_server.js
  node greeter_client.js
  ```
* **Java:** Execute através do projeto Gradle/Maven do `grpc-java` (ou com as bibliotecas gRPC configuradas), iniciando primeiro o `HelloWorldServer` e depois o `HelloWorldClient`.
