package fr.diginamic.banque;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Banque")
public class Banque
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "nom")
    private String nom;
    @OneToMany(mappedBy = "banque")
    List<Client> client;


    public Banque() {
    }

    public Banque(int id, String nom, List<Client> client) {
        this.id = id;
        this.nom = nom;
        this.client = client;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Client> getClient() {
        return client;
    }

    public void setClient(List<Client> client) {
        this.client = client;
    }


}
