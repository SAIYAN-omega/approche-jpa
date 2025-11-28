package fr.diginamic.banque;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TestBanque
{
    public static void main(String[] args)
    {
        EntityManagerFactory entiter = Persistence.createEntityManagerFactory("connexion");
        EntityManager manager = entiter.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();
        List<Client> listeClient = new ArrayList<>();
        List<Compte> compte = new ArrayList<>();
        Adresse adrr1 = new Adresse(2,"e",25,"h");
        Date date = new Date();

        listeClient.add(new Client("vidal","thomas",date,adrr1));
        listeClient.add(new Client("vidal","r",date,adrr1));

        compte.add(new AssuranceVie());
        compte.add(new LivretA());

        transaction.begin();

        LivretA livretA = new LivretA();
        livretA.setClient(listeClient);
        livretA.setNumero("2");
        livretA.setSolde(232.0);
        manager.persist(livretA);

        Client client = new Client();
        client.setCompte(compte);
        client.setNom("ff");
        client.setPrenom("rr");
        client.setDateNaissance(date);
        client.setAdresse(adrr1);
        manager.persist(client);

        Virement virement = new Virement();
        virement.setBeneficiaire("moi");
        virement.setCompte(livretA);
        manager.persist(virement);





        transaction.commit();





    }
}
