package shop;

public class CardItems {
    private Product product;
    private int quantity;
    public CardItems(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;

    }
    @Override
    public String toString() {
        return "CardItems [product=" + product + ", quantity=" + quantity + "]";
    }
}
