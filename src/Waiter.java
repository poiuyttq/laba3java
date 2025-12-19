import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;

public class Waiter implements Runnable {
    private final int id;
    private final BlockingQueue<Order> orderQueue;

    public Waiter(int id, BlockingQueue<Order> orderQueue) {
        this.id = id;
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // имитация ожидания нового клиента
                Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1000));
                int type = ThreadLocalRandom.current().nextInt(1, 4);
                Order order = new Order(type, id);
                System.out.println("официант " + id + " принял заказ на блюдо типа " + type + " от клиента");
                orderQueue.put(order);
                System.out.println("официант " + id + " поместил заказ в очередь кухни");
                Dish dish = order.waitForDish();
                System.out.println("официант " + id + " доставил " + dish + " клиенту");
            }
        } catch (InterruptedException e) {
            // если поток прерван официант завершает работу
        }
    }
}
