package com.github.annarybina.customerorders.repository;

import com.github.annarybina.customerorders.entity.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class OrderRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<String> getProductName(String name) {
        String jpql = "SELECT o.productName FROM Order o " +
                "JOIN o.customer c " +
                "WHERE LOWER(c.name) = LOWER(:name)";

        TypedQuery<String> query = entityManager.createQuery(jpql, String.class);
        query.setParameter("name", name);

        return query.getResultList();
    }

    public Order findById(Long id) {
        return entityManager.find(Order.class, id);
    }

    public List<Order> findAll() {
        String jpql = "SELECT o FROM Order o";
        TypedQuery<Order> query = entityManager.createQuery(jpql, Order.class);
        return query.getResultList();
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            entityManager.persist(order);
            return order;
        } else {
            return entityManager.merge(order);
        }
    }

    public void delete(Order order) {
        if (entityManager.contains(order)) {
            entityManager.remove(order);
        } else {
            entityManager.remove(entityManager.merge(order));
        }
    }

    public List<Order> findByCustomerName(String customerName) {
        String jpql = "SELECT o FROM Order o " +
                "JOIN o.customer c " +
                "WHERE c.name = :customerName";

        TypedQuery<Order> query = entityManager.createQuery(jpql, Order.class);
        query.setParameter("customerName", customerName);

        return query.getResultList();
    }
}