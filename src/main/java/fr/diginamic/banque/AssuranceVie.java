package fr.diginamic.banque;

import javax.persistence.Entity;
import java.util.Date;

@Entity
public class AssuranceVie extends Compte
{
    private Date dateFin;
    private double taux;

}
