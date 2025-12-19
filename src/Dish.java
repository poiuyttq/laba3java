public class Dish {
    private final int type;  // тип блюда совпадает с типом заказа

    public Dish(int type) {
        this.type = type;
    }

    public int getType() {
        return type;
    }

    @Override
    public String toString() {
        return "блюдо типа " + type;
    }
}
