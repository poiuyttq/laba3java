import java.util.concurrent.BlockingQueue;

public class Chef implements Runnable {
    private final int id;
    private final BlockingQueue<Order> orderQueue;

    public Chef(int id, BlockingQueue<Order> orderQueue) {
        this.id = id;
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = orderQueue.take();
                int type = order.getType();
                System.out.println("повар " + id + " начал готовить блюдо типа " + type);
                switch (type) {
                    case 1: Thread.sleep(1000); break;
                    case 2: Thread.sleep(3000); break;
                    case 3: Thread.sleep(5000); break;
                    default: Thread.sleep(1000);
                }
                Dish dish = new Dish(type);
                order.deliverDish(dish);
                System.out.println("повар " + id + " приготовил " + dish + " для официанта " + order.getWaiterId());
            }
        } catch (InterruptedException e) {
            // если поток прерван повар заканчивает работу
        }
    }
}
