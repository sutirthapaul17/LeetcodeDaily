package Nov;
import java.util.*;


//Apply Discount Every n Orders
//Can use both array or HashMap
public class Nov30 {

    class Cashier {
        int n;
        int discount;
        // Map<Integer,Integer> productToPrice = new HashMap<>();
        int[] productToPrice= new int[201];
        int counter = 0;


        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;

            for(int i=0;i<products.length;i++){
                int productId = products[i];
                int price = prices[i];
                // productToPrice.put(productId,price);
                productToPrice[productId] = price;
            }

        }

        public double getBill(int[] product, int[] amount) {
            counter++;

            double subtotal = 0;

            for(int i=0;i < product.length;i++){
                int productId = product[i];
                int quantity = amount[i];
                // int price = productToPrice.get(productId);
                int price = productToPrice[productId];
                subtotal += (quantity*price);
            }

//            if(counter == n){
//                subtotal = subtotal * ((100 - discount)/100.0);
//                counter = 0;
//            }

            if(counter % n == 0){
                subtotal = subtotal * ((100 - discount)/100.0);
            }

            return subtotal;

        }
    }
}
