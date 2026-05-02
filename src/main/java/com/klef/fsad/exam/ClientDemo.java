package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // -------- Ticket Insert --------
        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Train Ticket");
        t.setDate("2026-05-02");
        t.setStatus("Booked");

        session.save(t);

        // -------- Ticket Update (Positional) --------
        Query updateQuery = session.createQuery(
            "update Ticket set name=?1, status=?2 where id=?3"
        );

        updateQuery.setParameter(1, "Updated Ticket");
        updateQuery.setParameter(2, "Confirmed");
        updateQuery.setParameter(3, 1);

        int rowsUpdated = updateQuery.executeUpdate();
        System.out.println("Updated Rows: " + rowsUpdated);

        // -------- Shipment Insert --------
        Shipment s = new Shipment();
        s.setId(101);
        s.setName("Courier");
        s.setDate("2026-05-02");
        s.setStatus("Shipped");

        session.save(s);

        // -------- Shipment Delete (Named) --------
        Query deleteQuery = session.createQuery(
            "delete from Shipment where id=:sid"
        );

        deleteQuery.setParameter("sid", 101);

        int rowsDeleted = deleteQuery.executeUpdate();
        System.out.println("Deleted Rows: " + rowsDeleted);

        tx.commit();
        session.close();
    }
}