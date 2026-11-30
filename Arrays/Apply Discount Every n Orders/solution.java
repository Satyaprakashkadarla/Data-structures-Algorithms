import java.util.HashMap;

class Cashier {

    private HashMap<Integer, Integer> priceMap;
    private int n;
    private int discount;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;

        priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) priceMap.get(product[i]) * amount[i];
        }

        // Apply discount to every nth customer
        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}