package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Service s = new Service();

        s.setId(1);
        s.setName("Cloud Service");
        s.setStatus("Pending");
        s.setDate(new Date());

        session.save(s);

        Query q = session.createQuery(
                "update Service set name=:n,status=:s where id=:i");

        q.setParameter("n", "Web Service");
        q.setParameter("s", "Completed");
        q.setParameter("i", 1);

        int x = q.executeUpdate();

        System.out.println("Rows Updated = " + x);

        tx.commit();
        session.close();
    }
}