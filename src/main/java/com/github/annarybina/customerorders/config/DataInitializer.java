package com.github.annarybina.customerorders.config;

import com.github.annarybina.customerorders.entity.Customer;
import com.github.annarybina.customerorders.entity.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer {

    @PersistenceContext
    private EntityManager entityManager;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initData() {
        // Очистка таблиц (опционально, если ddl-auto: create-drop)
        entityManager.createNativeQuery("DELETE FROM orders").executeUpdate();
        entityManager.createNativeQuery("DELETE FROM customers").executeUpdate();

        Customer customer1 = new Customer("Alexey", "Ivanov", 30, "+79161234567");
        Customer customer2 = new Customer("Ivan", "Petrov", 25, "+79167654321");
        Customer customer3 = new Customer("Maria", "Sidorova", 35, "+79162345678");
        Customer customer4 = new Customer("Alexey", "Smirnov", 28, "+79163456789");

        entityManager.persist(customer1);
        entityManager.persist(customer2);
        entityManager.persist(customer3);
        entityManager.persist(customer4);

        Order order1 = new Order(LocalDate.of(2024, 1, 15), customer1, "Laptop", 1);
        Order order2 = new Order(LocalDate.of(2024, 1, 20), customer2, "Smartphone", 2);
        Order order3 = new Order(LocalDate.of(2024, 1, 25), customer1, "Tablet", 1);
        Order order4 = new Order(LocalDate.of(2024, 1, 30), customer3, "Monitor", 3);
        Order order5 = new Order(LocalDate.of(2024, 2, 1), customer4, "Keyboard", 5);

        entityManager.persist(order1);
        entityManager.persist(order2);
        entityManager.persist(order3);
        entityManager.persist(order4);
        entityManager.persist(order5);

        entityManager.flush();
        System.out.println("Test data initialized successfully!");
    }
}