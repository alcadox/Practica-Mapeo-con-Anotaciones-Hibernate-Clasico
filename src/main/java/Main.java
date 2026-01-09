import entidades.Departamento;
import entidades.Empleado;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.sql.Date;

public class Main {

    public static void main(String[] args) {

        /*Session session = HibernateUtil
                .getSessionFactory("hibernate.cfg.xml")
                .openSession();
*/
        Session session = HibernateUtil
        .getSessionFactory("hibernate-postgres.cfg.xml")
        .openSession();

        Transaction tx = session.beginTransaction();

        Departamento d = new Departamento("Informática", "Madrid");
        session.persist(d);

        Empleado e = new Empleado(
                "Alex",
                "Castillo",
                "Programador",
                new Date(System.currentTimeMillis()),
                Double.valueOf(2000.34),
                d
        );

        session.persist(e);

        tx.commit();
        session.close();
        HibernateUtil.shutdown();
    }
}
