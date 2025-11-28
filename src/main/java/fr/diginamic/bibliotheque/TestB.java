package fr.diginamic.bibliotheque;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

public class TestB
{
    public static void main(String[] args)
    {
        EntityManagerFactory entiter = Persistence.createEntityManagerFactory("connexion");
        EntityManager manager = entiter.createEntityManager();
        ArrayList<Livre> listeLivre = new ArrayList<>();
        int i = 1;
        listeLivre.add(manager.find(Livre.class,1));

        while (listeLivre.get(listeLivre.size() - 1) != null)
        {
            listeLivre.add(manager.find(Livre.class,i));
            System.out.println(listeLivre.get(i));
            i++;
        }
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        TypedQuery<Emprunt> query = manager.createQuery("select em from Emprunt em where em.id=1", Emprunt.class);
        List<Emprunt> listeEmprunt = query.getResultList();

        for (Emprunt e:listeEmprunt)
        {
            System.out.println(e);
        }

        TypedQuery<Emprunt> query2 = manager.createQuery("select em from Emprunt em where em.client.id=1", Emprunt.class);
        List<Emprunt> listeEmprunt2 = query.getResultList();

        for (Emprunt e : listeEmprunt2)
        {
            System.out.println(e);
        }


        
    }
}
