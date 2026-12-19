import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ForcaServidor {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        // 1. Inicia o servidor na porta 1024
        ServerSocket serverSocket = new ServerSocket(1024);
        System.out.println("Servidor aguardando jogador na porta 1024...");

        Socket socket = serverSocket.accept();
        System.out.println("Jogador conectado: " + socket.getInetAddress().getHostAddress());

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        // 2. Dono do servidor escolhe a palavra e a dica
        System.out.print("Digite a PALAVRA SECRETA: ");
        String palavraSecreta = teclado.nextLine().trim().toUpperCase();

        System.out.print("Digite uma DICA: ");
        String dica = teclado.nextLine().trim();

        char[] oculta = new char[palavraSecreta.length()];
        for (int i = 0; i < oculta.length; i++) oculta[i] = '_';

        int erros = 0;
        int status = 0; // 0 = jogando, 1 = venceu, 2 = perdeu
        String letrasUsadas = "";

        // 3. Loop principal do jogo
        while (status == 0) {
            // Envia o estado atual para o cliente
            out.writeInt(status);
            out.writeInt(erros);
            out.writeUTF(String.valueOf(oculta));
            out.writeUTF(dica);
            out.writeUTF(letrasUsadas);

            // Recebe a letra chutada pelo cliente
            String chute = in.readUTF().toUpperCase();
            char letra = chute.charAt(0);
            System.out.println("Cliente chutou a letra: " + letra);

            letrasUsadas += letra + " ";
            boolean acertou = false;

            // Verifica se a letra existe na palavra
            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    oculta[i] = letra;
                    acertou = true;
                }
            }

            if (!acertou) {
                erros++;
                if (erros >= 6) status = 2; // Perdeu
            } else if (!String.valueOf(oculta).contains("_")) {
                status = 1; // Venceu
            }
        }

        // 4. Envia o resultado final (vitória ou derrota) e a palavra revelada
        out.writeInt(status);
        out.writeInt(erros);
        out.writeUTF(palavraSecreta);
        out.writeUTF(dica);
        out.writeUTF(letrasUsadas);

        System.out.println(status == 1 ? "O cliente VENCEU!" : "O cliente PERDEU!");

        in.close();
        out.close();
        socket.close();
        serverSocket.close();
        teclado.close();
    }
}