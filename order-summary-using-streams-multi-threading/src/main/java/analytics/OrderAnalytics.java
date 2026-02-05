package analytics;

import java.util.*;
import java.util.stream.*;

import com.greenko.model.Order;
import com.greenko.model.OrderStatus;


public class OrderAnalytics {

    // 1. Total revenue for DELIVERED orders only

	public static double totalDeliveredRevenue(List<Order> orders) {
	    return orders.stream()
	            .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
	            .mapToDouble(Order::getAmount)
	            .sum();
	}
	
    // 2. Revenue per city (DELIVERED only)

	public static Map<String, Double> revenuePerCity(List<Order> orders) {
	    return orders.stream()
	            .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
	            .collect(Collectors.groupingBy(
	                    Order::getCity,
	                    Collectors.summingDouble(Order::getAmount)
	            ));
	}

    // 3. Top 3 categories by revenue (DELIVERED only, sorted desc)

	public static Map<String, Double> top3CategoriesByRevenue(List<Order> orders) {
	    return orders.stream()
	            .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
	            .collect(Collectors.groupingBy(
	                    Order::getCategory,
	                    Collectors.summingDouble(Order::getAmount)
	            ))
	            .entrySet()
	            .stream()
	            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
	            .limit(3)
	            .collect(Collectors.toMap(
	                    Map.Entry::getKey,
	                    Map.Entry::getValue,
	                    (a, b) -> a,
	                    LinkedHashMap::new // preserves sorted order
	            ));
	}

	
}
