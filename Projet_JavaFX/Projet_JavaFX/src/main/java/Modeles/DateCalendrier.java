package Modeles;
import java.util.Calendar;

public class  DateCalendrier extends Date implements Comparable<Date> {
    private int chJourSemaine;
    private int chSemaineAnnee;

    public DateCalendrier(int jour, int mois, int annee) {
        super(jour, mois, annee);
        Calendar cal = Calendar.getInstance();
        cal.set(annee, mois - 1, jour);
        int DayWeek = cal.get(Calendar.DAY_OF_WEEK);
        chJourSemaine = DayWeek - 1;
        if (chJourSemaine == 0) {
            chJourSemaine = 7;

        }
        chSemaineAnnee = cal.get(Calendar.WEEK_OF_YEAR);
    }

    public DateCalendrier() {
        super();
        Calendar cal = Calendar.getInstance();
        chAnnee = cal.get(Calendar.YEAR);
        chMois = cal.get(Calendar.MONTH) + 1;
        chJour = cal.get(Calendar.DAY_OF_MONTH);
        int DayWeek = cal.get(Calendar.DAY_OF_WEEK);
        chJourSemaine = DayWeek - 1;
        if (chJourSemaine == 0) {
            chJourSemaine = 7;
        }
        chSemaineAnnee = cal.get(Calendar.WEEK_OF_YEAR);
    }

    @Override
    public void passageJour() {
        super.passageJour();
        chJourSemaine ++;
        if (chJourSemaine == 8) {
            chJourSemaine = 1;
            chSemaineAnnee ++;
        }
    }

    @Override
    public void retourJour() {
        super.passageJour();
        chJourSemaine --;
        if (chJourSemaine == 0) {
            chJourSemaine = 7;
            chSemaineAnnee --;
        }
    }

    @Override
    public DateCalendrier dateDuLendemain() {
        Date date = super.dateDuLendemain();
        return new DateCalendrier(date.getChJour(), date.getChMois(), date.getChAnnee());
    }

    @Override
    public DateCalendrier dateDeLaVeille() {
        Date date = super.dateDeLaVeille();
        return new DateCalendrier(date.getChJour(), date.getChMois(), date.getChAnnee());
    }

    public int getChJourSemaine() {
        return chJourSemaine;
    }

    public int getChSemaineAnnee() {
        return chSemaineAnnee;
    }

    public int getJourSemaine() {
        return chJourSemaine;
    }

    public int getSemaineAnnee() {
        return chSemaineAnnee;
    }

    @Override
    public int compareTo(Date date) {
        return super.compareTo(date);
    }

    public int compareTo(DateCalendrier date) {
        return super.compareTo(date);
    }

    public String toString() {
        return ConstantesCalendrier.Jours.values()[chJourSemaine - 1].toString() + " " + chJour + " " +  ConstantesCalendrier.Mois.values()[chMois - 1].toString() + " " +  chAnnee + " - semaine: " + chSemaineAnnee;
    }

    public String toStringReduit() {
        return super.toString() + " " + ConstantesCalendrier.Jours.values()[chJourSemaine - 1].toString();
    }
}
