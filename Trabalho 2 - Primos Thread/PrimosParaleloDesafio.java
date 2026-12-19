public class PrimosParaleloDesafio {

    public static void main(String[] args) throws InterruptedException {
        long LIMITE = 35000000L; // conferir o limite pra dar 50s no computador
        int NUM_THREADS = 16; // pode testar com 1, 2, 4, 8 ou 16

        double start, time_t;
        long step = LIMITE / NUM_THREADS;

        System.out.println("--- EXECUTANDO DESAFIO COM " + NUM_THREADS + " THREADS ---");

        start = System.currentTimeMillis();

        // vetor pra guardar as threads (ex: t1, t2, ... t16)
        Worker[] workers = new Worker[NUM_THREADS];

        // 1. LAÇO PARA CRIAR E INICIAR TODAS AS THREADS -- equivalente ao t1.start();
        for (int i = 0; i < NUM_THREADS; i++) {
            long inicioIntervalo = i * step + 1;
            long fimIntervalo;

            // se for a última thread, vai até o LIMITE final para não perder as sobras
            if (i == NUM_THREADS - 1) {
                fimIntervalo = LIMITE;
            } else {
                fimIntervalo = (i + 1) * step;
            }

            workers[i] = new Worker(inicioIntervalo, fimIntervalo);
            workers[i].start();
        }

        // 2. LAÇO PARA ESPERAR TODAS E JUNTAR OS RESULTADOS -- -- equivalente ao t1.join();
        long totalPrimos = 0;
        for (int i = 0; i < NUM_THREADS; i++) {
            workers[i].join();
            totalPrimos += workers[i].getPrimosCount();
        }

        time_t = System.currentTimeMillis() - start;

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Total de primos encontrados: " + totalPrimos);
        System.out.println("Tempo decorrido (s): " + (time_t / 1000.0) + " segundos");
    }
}

class Worker extends Thread {

    private long start, end;
    private long primosCount;

    public Worker(long start, long end) {
        this.start = start;
        this.end = end;
        this.primosCount = 0;
    }

    @Override
    public void run() {
        for (long i = start; i <= end; i++) {
            if (ehPrimo(i)) {
                primosCount++;
            }
        }
    }

    private boolean ehPrimo(long n) {
        if (n < 2)
            return false;
        if (n == 2)
            return true;
        if (n % 2 == 0)
            return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public long getPrimosCount() {
        return primosCount;
    }
}