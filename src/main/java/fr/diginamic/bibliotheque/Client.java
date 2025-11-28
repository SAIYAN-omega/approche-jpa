package fr.diginamic.bibliotheque;


import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

//@Entity
@Table(name="Client")
public class Client
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID",length = 10)
    private int id;
    @Column(name="NOM",length = 50)
    private String nom;
    @Column(name="PRENOM",length = 50)
    private String prenom;

    @OneToMany(mappedBy = "client")
    private List<Emprunt> emprunt;


    public Client() {
    }

    public Client(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                '}';
    }
}
