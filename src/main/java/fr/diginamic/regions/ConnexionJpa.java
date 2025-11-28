package fr.diginamic.regions;

import javax.persistence.*;
import java.util.List;

public class ConnexionJpa
{
    public static void main(String[] args)
    {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("connexion");
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();
        Regions regions = new Regions(1,"bobob");
        em.persist(regions);
        Regions regions1 = new Regions(2,"bob");
        em.persist(regions1);
        transaction.commit();

        Regions regionsTrouver = em.find(Regions.class,1);
        System.out.println(regionsTrouver);

        TypedQuery<Regions> query2 =em.createQuery("select re from Regions re", Regions.class);
        List<Regions> listeregion = query2.getResultList();

        for (Regions r : listeregion)
        {
            System.out.println(r);
        }


    }
}
