package fr.diginamic.bibliotheque;

import javax.persistence.*;
import java.util.Date;

//@Entity
@Table(name="Emprunt")
public class Emprunt
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID",length = 10)
    private int id;
    @Column(name = "DATE_DEBUT")
    private Date date_debut;
    @Column(name = "DELAI",length = 10)
    private int delai;
    @Column(name = "DATE_FIN")
    private Date date_fin;

    @ManyToOne
    @JoinColumn(name = "ID_CLIENT")
    private Client client;


    public Emprunt() {
    }


    public Emprunt(int id, Date date_debut, int delai, Date date_fin, Client id_client) {
        this.id = id;
        this.date_debut = date_debut;
        this.delai = delai;
        this.date_fin = date_fin;
        this.client = id_client;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate_debut() {
        return date_debut;
    }

    public void setDate_debut(Date date_debut) {
        this.date_debut = date_debut;
    }

    public int getDelai() {
        return delai;
    }

    public void setDelai(int delai) {
        this.delai = delai;
    }

    public Date getDate_fin() {
        return date_fin;
    }

    public void setDate_fin(Date date_fin) {
        this.date_fin = date_fin;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "id=" + id +
                ", date_debut=" + date_debut +
                ", delai=" + delai +
                ", date_fin=" + date_fin +
                ", id_client=" + client +
                '}';
    }
}
