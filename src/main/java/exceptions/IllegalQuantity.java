package exceptions;

import java.math.BigDecimal;

public class IllegalQuantity extends Exception {
    private BigDecimal quantity;
    private BigDecimal maxQuantity;
    private BigDecimal minQuantity;

    public IllegalQuantity(String message, BigDecimal quantity, BigDecimal maxQuantity, BigDecimal minQuantity) {
        super(message);
        this.quantity = quantity;
        this.maxQuantity = maxQuantity;
        this.minQuantity = minQuantity;
    }

    @Override
    public String toString() {
        return "IllegalFeedQuantity{" +
                "quantity=" + quantity +
                ", maxQuantity=" + maxQuantity +
                ", minQuantity=" + minQuantity +
                '}';
    }
}
