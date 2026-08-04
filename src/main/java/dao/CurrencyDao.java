package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll() {

        EntityManager em =
                MariaDbJpaConnection.getInstance();

        return em.createQuery(
                "SELECT c FROM Currency c ORDER BY c.id",
                Currency.class
        ).getResultList();
    }

    public void persist(Currency currency) {

        EntityManager em =
                MariaDbJpaConnection.getInstance();

        try {
            em.getTransaction().begin();

            em.persist(currency);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }
}