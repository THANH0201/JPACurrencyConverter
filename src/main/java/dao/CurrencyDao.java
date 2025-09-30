package dao;

import datasource.MariaDbJPAConnection;
import entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CurrencyDao {

    public void persist(Currency currency) {
        EntityManager cur = datasource.MariaDbJPAConnection.getInstance();
        cur.getTransaction().begin();
        cur.persist(currency);
        cur.getTransaction().commit();
    }

    public Currency find(String abbreviation) {
        EntityManager cur = datasource.MariaDbJPAConnection.getInstance();
        Currency currency = cur.find(Currency.class, abbreviation);
        return currency;
    }

    public List<Currency> findAll() {
        EntityManager cur = datasource.MariaDbJPAConnection.getInstance();
        TypedQuery<Currency> query = cur.createQuery("SELECT c FROM Currency c", Currency.class);
        List<Currency> currencies = query.getResultList();
        //List<Currency> currencies = cur.createQuery("SELECT c FROM Currency c", Currency.class).getResultList();
        return currencies;
    }

    public void update(Currency currency) {
        EntityManager cur = datasource.MariaDbJPAConnection.getInstance();
        cur.getTransaction().begin();
        cur.merge(currency);
        cur.getTransaction().commit();
    }

    public void delete(Currency currency) {
        EntityManager cur = datasource.MariaDbJPAConnection.getInstance();
        cur.getTransaction().begin();
        cur.remove(currency);
        cur.getTransaction().commit();
    }
    //test exist currency
    public boolean existsByAbbreviation(String abbr) {
        EntityManager em = MariaDbJPAConnection.getInstance();
        TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(c) FROM Currency c WHERE c.abbreviation = :abbr", Long.class);
        query.setParameter("abbr", abbr);
        Long count = query.getSingleResult();
        return count > 0;
    }

}
