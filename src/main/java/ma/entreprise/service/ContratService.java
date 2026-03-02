package ma.entreprise.service;

import ma.entreprise.entities.Contrat;
import ma.entreprise.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ContratService extends AbstractFacade<Contrat>{
    public ContratService() {
        super(Contrat.class);
    }
    //les methodes specifiques a Contrat
    public List<Contrat> FindByCinClient (String cin){
        Session session = null;
        Transaction tx = null;
        List<Contrat> contrats = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            contrats = session.getNamedQuery("FindByCinClient")
                    .setParameter("cin" , cin).list();
            tx.commit();
        }catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }finally {
            if (session != null) session.close();
        }
        return contrats;
    }
    public List<Contrat> FindByTypeAssurance (String type){
        Session session = null;
        Transaction tx = null;
        List<Contrat> contrats = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            contrats = session.getNamedQuery("FindByTypeAssurance")
                    .setParameter("type" , type).list();
            tx.commit();
        }catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }finally {
            if (session != null) session.close();
        }
        return contrats;
    }

}
