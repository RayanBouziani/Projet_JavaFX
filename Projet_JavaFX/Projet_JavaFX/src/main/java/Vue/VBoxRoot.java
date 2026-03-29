package Vue;

import Modeles.CalendrierDuMois;
import Modeles.ConstantesCalendrier;
import Modeles.DateCalendrier;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class VBoxRoot extends VBox {

     public VBoxRoot (int espace){
         this.setSpacing(espace);
         CalendrierDuMois calendrier = new CalendrierDuMois(3, 2026);

         Label labelDateAJD = new Label(ConstantesCalendrier.Mois.values()[3].toString() + " 2026");
         this.getChildren().add(labelDateAJD);

         VBox vBox_mois = new VBox();
         for (DateCalendrier date : calendrier.getDates()) {
             Label labelDate = new Label(date.toString());
             vBox_mois.getChildren().add(labelDate);
         }
         this.getChildren().add(vBox_mois);
     }
}
