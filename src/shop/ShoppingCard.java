package shop;

public class ShoppingCard {
    public CardItems [] cardItems;
    private int size;

    public ShoppingCard(int size){
        cardItems = new CardItems[size];
        size = 0;
    }



    public void addItem(Product product, int quantity) {
        if (size < cardItems.length) {
            cardItems[size] = new CardItems(product, quantity);
            size++;
            System.out.println(quantity + " x " + product.getName() + " added.");
        } else {
            System.out.println("Cart is full! Cannot add more items.");
        }
    }

    public void removeItem(String productName) {
        for (int i = 0; i < cardItems.length; i++) {
            if(cardItems[i]!=null && cardItems[i].getProduct().getName().equals(productName)){
                System.out.println(cardItems[i].getProduct().getName() + "- product removed.");
                cardItems[i] = null;
                return;
            }


        }
        System.out.println("Item not found:"+ productName);

            }


    public void getTotalPrice() {
        double sum = 0;
        for (CardItems cardItem : cardItems) {
            sum += cardItem.getItemTotal();
        }
        System.out.println("Total price is " + sum);
    }

    public void showItems() {
        for (CardItems cardItem : cardItems) {
            System.out.println(cardItem);
        }

    }

}
