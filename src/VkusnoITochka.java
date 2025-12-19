import java.util.Scanner;
import java.util.concurrent.*;

public class VkusnoITochka {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("введите количество официантов");
        int numWaiters = scanner.nextInt();
        System.out.println("введите количество поваров");
        int numChefs = scanner.nextInt();
        scanner.nextLine();

        // общая очередь заказов
        BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();
        //пул потоков для поваров фиксированного размера
        ExecutorService exec = Executors.newFixedThreadPool(numChefs);

        //запуск всех официантов
        Thread[] waiters = new Thread[numWaiters];
        for (int i = 0; i < numWaiters; i++) {
            waiters[i] = new Thread(new Waiter(i+1, orderQueue));
            waiters[i].start();
        }
        // запуск поваров из пула
        for (int i = 0; i < numChefs; i++) {
            exec.execute(new Chef(i+1, orderQueue));
        }

        System.out.println("нажмите enter для остановки симуляции");
        scanner.nextLine();

        // останавливаем официантов и поваров
        for (Thread waiter : waiters) {
            waiter.interrupt();
        }
        exec.shutdownNow();
        System.out.println("симуляция остановлена");
    }
}
