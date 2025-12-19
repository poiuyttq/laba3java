import java.util.concurrent.SynchronousQueue;

public class Order {
    private final int type;           // тип блюда 1 2 3
    private final int waiterId;       // id официанта который принял заказ
    private final SynchronousQueue<Dish> dishQueue = new SynchronousQueue<>();

    public Order(int type, int waiterId) {
        this.type = type;
        this.waiterId = waiterId;
    }

    public int getType() {
        return type;
    }

    public int getWaiterId() {
        return waiterId;
    }

    // повар вызывает этот метод чтоб передать готовое блюдо официанту
    public void deliverDish(Dish dish) throws InterruptedException {
        dishQueue.put(dish);
    }

    // официант вызывает этот метод чтоб ждать готового блюда
    public Dish waitForDish() throws InterruptedException {
        return dishQueue.take();
    }
}
