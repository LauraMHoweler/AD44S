public class PrimosSerial {

    public static boolean ehPrimo(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // conferir o limite pra dar 50s no computador
        long LIMITE = 35000000L; 
        double start, time_t;
        long totalPrimos = 0;

        System.out.println("--- INICIANDO EXECUÇÃO SERIAL ---");
        System.out.println("Buscando primos de 1 ate " + LIMITE + "...");

        start = System.currentTimeMillis();

        for (long i = 1; i <= LIMITE; i++) {
            if (ehPrimo(i)) {
                totalPrimos++;
            }
        }

        time_t = System.currentTimeMillis() - start;

        System.out.println("\n--- RESULTADOS (SERIAL) ---");
        System.out.println("Total de primos encontrados: " + totalPrimos);
        System.out.println("Tempo decorrido (s): " + (time_t / 1000.0) + " segundos");
    }
}