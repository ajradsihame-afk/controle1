package ma.entreprise.service;

import ma.entreprise.entities.Assurance;
import ma.entreprise.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AssuranceService extends AbstractFacade<Assurance> {

    public AssuranceService() {
        super(Assurance.class);
    }

    // Les  méthodes spécifiques à Assurance
    public List<Assurance> FindByType (String type){
        Session session = null;
        Transaction tx = null;
        List<Assurance> assurances = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            assurances = session.getNamedQuery("FindByType")
                    .setParameter("type" , type).list();
            tx.commit();
        }catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }finally {
            if (session != null) session.close();
        }
        return assurances;
    }
}
