package Modeles;

import java.util.Collection;
import java.util.TreeSet;

public class CalendrierDuMois {

    private int mois;
    private int annee;
    private Collection <DateCalendrier> treeSetDate;

    public CalendrierDuMois(int mois, int annee) {
        this.mois = mois;
        this.annee = annee;
        treeSetDate = new TreeSet <DateCalendrier> ();
        DateCalendrier date = new DateCalendrier (1,mois,annee);
        int indiceJour = date.getJourSemaine() ;
        for (int x = indiceJour ; x!=0 ; x--) {
            treeSetDate.add(date);
            date = date.dateDeLaVeille();
        }
        date = new DateCalendrier (2,mois,annee);
        indiceJour = indiceJour % 7 ;
        while (date.getChMois() == mois) {
            while(indiceJour<7) {
                treeSetDate.add(date);
                date = date.dateDuLendemain();
                indiceJour++ ;
            }
            indiceJour=0;
        }
    }

    public Collection <DateCalendrier> getDates() {
        return treeSetDate;
    }

    public String toString () {
        int parcours = 0;
        String res = treeSetDate.size() + " \n";
        for (DateCalendrier date : treeSetDate) {
            if (parcours % 7 != 6) {
            res = res + date.toStringReduit() + " | ";
            }
            else {
                res = res + date.toStringReduit() + " \n";
            }
            parcours ++;
        }
        return res;
    }

    public int getMois () {
        return mois;
    }

    public int getAnnee() {
        return annee;
    }

}
