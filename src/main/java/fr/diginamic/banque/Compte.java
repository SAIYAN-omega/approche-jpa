package fr.diginamic.banque;

import javax.persistence.*;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "Compte")
public abstract class Compte
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;
    @Column(name = "numero")
    private String numero;
    @Column(name = "solde")
    private double solde;

    @ManyToMany
    @JoinTable(name = "Cli_Com",
            joinColumns = @JoinColumn(name = "ID_com",referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "ID_cli",referencedColumnName = "id"))

    private List<Client> client;

    @OneToMany(mappedBy = "compte")
    private List<Operation> operation;

    public Compte() {
    }

    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public List<Client> getClient() {
        return client;
    }

    public void setClient(List<Client> client) {
        this.client = client;
    }

    public List<Operation> getOperation() {
        return operation;
    }

    public void setOperation(List<Operation> operation) {
        this.operation = operation;
    }
}
