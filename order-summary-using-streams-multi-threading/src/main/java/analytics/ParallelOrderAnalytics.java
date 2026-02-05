package analytics;

import java.util.*;
import java.util.concurrent.*;

import com.greenko.model.Order;

public class ParallelOrderAnalytics {

    public static void computeAnalyticsInParallel(List<Order> orders) 
            throws InterruptedException, ExecutionException {

        // 1️ Create ExecutorService with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // 2️ Create tasks using Callable, Get results (blocking) and Print results

        Callable<Double> totalRevenueTask = () -> {
            double result = OrderAnalytics.totalDeliveredRevenue(orders);
            System.out.println(Thread.currentThread().getName()
                    + " -> Total Revenue: " + result);
            return result;
        };

        Callable<Map<String, Double>> revenuePerCityTask = () -> {
            Map<String, Double> result = OrderAnalytics.revenuePerCity(orders);
            System.out.println(Thread.currentThread().getName()
                    + " -> Revenue Per City: " + result);
            return result;
        };

        Callable<Map<String, Double>> topCategoriesTask = () -> {
            Map<String, Double> result = OrderAnalytics.top3CategoriesByRevenue(orders);
            System.out.println(Thread.currentThread().getName()
                    + " -> Top 3 Categories: " + result);
            return result;
        };
        
        //3.Submit tasks
        executor.submit(totalRevenueTask);
        executor.submit(revenuePerCityTask);
        executor.submit(topCategoriesTask);

        // 4 Shutdown executor
        executor.shutdown();
    }
}

