import java.util.Arrays;
import java.util.Objects;

public class Order {

    public Order(String customer, Product[] productBasket) {
        this.customer = customer;
        this.productBasket = productBasket;


    }

    public String customer;
    public Product[] productBasket;


    @Override
    public String toString() {

        return "Заказчик: " + customer + "Корзина: " + Arrays.toString(productBasket);

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        if (!Objects.equals(this.customer, order.customer)) {
            return false;
        }

        if (this.productBasket.length != order.productBasket.length) {
            return false;

        }
        for (int i = 0; i < this.productBasket.length; i++) {
            if (!Objects.equals(this.productBasket[i], order.productBasket[i])) {
                return false;
            }
        }

        return true;
    }

}
