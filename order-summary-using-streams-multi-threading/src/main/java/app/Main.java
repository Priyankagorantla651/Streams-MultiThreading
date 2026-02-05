package app;

import analytics.OrderAnalytics;
import analytics.ParallelOrderAnalytics;

import java.util.List;

import com.greenko.model.Order;
import com.greenko.model.OrderStatus;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Order> orders = List.of(
            new Order("O1", "C101", "Electronics", 120.0, "Hyderabad", OrderStatus.DELIVERED),
            new Order("O2", "C102", "Books", 50.0, "Bengaluru", OrderStatus.CANCELLED),
            new Order("O3", "C103", "Cloths", 200.0, "Chennai", OrderStatus.DELIVERED),
            new Order("O4", "C104", "Mobiles", 300.0, "Dubai", OrderStatus.DELIVERED),
            new Order("O5", "C105", "Laptops", 150.0, "China", OrderStatus.PLACED)
        );

          System.out.println("Total Revenue: " + OrderAnalytics.totalDeliveredRevenue(orders));
          System.out.println("Revenue per City: " + OrderAnalytics.revenuePerCity(orders));
          System.out.println("Top 3 Categories: " + OrderAnalytics.top3CategoriesByRevenue(orders));
        
          ParallelOrderAnalytics.computeAnalyticsInParallel(orders);

    }
}
