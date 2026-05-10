package JavaLab;
import java.util.*;


    public class PriceDiscount {
        public static void main(String[] args) {


            int[] prices = {800, 1200, 2500, 999, 1500};

            for (int i = 0; i < prices.length; i++) {

                int discount = 0;

                if (prices[i] > 1000) {
                    int tenPercent = prices[i] * 10 / 100;

                    if (tenPercent < 100) {
                        discount = tenPercent;
                    } else {
                        discount = 100;
                    }
                }

                int finalPrice = prices[i] - discount;

                System.out.println(
                                "Original Price: " + prices[i] +
                                " | Discount: " + discount +
                                " | Final Price: " + finalPrice
                );
            }
        }
    }

