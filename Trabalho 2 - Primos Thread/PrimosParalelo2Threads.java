public class PrimosParalelo2Threads {

    public static void main(String[] args) throws InterruptedException {
        long LIMITE = 35000000L; // ajustar para rodar por mais de 50s no serial
        long half = LIMITE / 2;  
        double start, time_t;

        System.out.println("--- INICIANDO PARALELO (2 THREADS) ---");
        System.out.println("Buscando primos de 1 ate " + LIMITE + "...");

        start = System.currentTimeMillis();

        Worker t1 = new Worker(1, half);
        Worker t2 = new Worker(half + 1, LIMITE);
    
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long totalPrimos = t1.getPrimosCount() + t2.getPrimosCount();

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
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public long getPrimosCount() {
        return primosCount;
    }
}