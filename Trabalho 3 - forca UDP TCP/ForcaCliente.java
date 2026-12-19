import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ForcaCliente {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Dica: Use 127.0.0.1 para jogar neste mesmo PC ou o IPv4 do PC Servidor.");
        System.out.print("Digite o IP do Servidor: ");
        String ip = teclado.nextLine().trim();

        // 1. Conecta ao servidor na porta 1024 
        System.out.println("Conectando ao servidor...");
        Socket socket = new Socket(ip, 1024);
        System.out.println("Conectado! Aguardando o servidor escolher a palavra...\n");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        // 2. Loop enquanto o jogo estiver ativo
        while (true) {
            int status = in.readInt();
            int erros = in.readInt();
            String palavraOculta = in.readUTF();
            String dica = in.readUTF();
            String letrasUsadas = in.readUTF();

            System.out.println("=================================");
            System.out.println("DICA: " + dica);
            System.out.println("PALAVRA: " + palavraOculta.replace("", " ").trim());
            System.out.println("ERROS: " + erros + "/6 | USADAS: [" + letrasUsadas.trim() + "]");

            // Verifica se o jogo acabou
            if (status == 1) {
                System.out.println("\nPARABÉNS! VOCÊ VENCEU!");
                break;
            } else if (status == 2) {
                System.out.println("\nFIM DE JOGO! VOCÊ FOI ENFORCADO!");
                break;
            }

            // Pede uma letra válida (impede entrada vazia e letras já usadas)
            String letra = "";
            while (true) {
                System.out.print("Digite uma letra: ");
                letra = teclado.nextLine().trim().toUpperCase();

                if (letra.isEmpty()) {
                    System.out.println("Entrada vazia! Digite pelo menos uma letra.");
                    continue;
                }

                // Pega a primeira letra digitada e verifica se já está na lista de usadas
                String primeiraLetra = letra.substring(0, 1);
                if (letrasUsadas.contains(primeiraLetra)) {
                    System.out.println("Você já usou a letra '" + primeiraLetra + "'! Tente outra.");
                    continue;
                }

                break; 
            }
            out.writeUTF(letra);
        }

        in.close();
        out.close();
        socket.close();
        teclado.close();
    }
}