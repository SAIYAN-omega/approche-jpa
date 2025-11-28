package fr.diginamic.regions;

import javax.persistence.Id;

//@Entity
public class Regions
{
    @Id
    private int id;
    private String nom;

    public Regions() {
    }

    public Regions(int id, String nom) {
        this.id = id;
        this.nom = nom;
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

    @Override
    public String toString() {
        return "Regions{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                '}';
    }
}
