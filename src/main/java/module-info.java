module com.inscription.formulaireinscription {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.inscription.formulaireinscription to javafx.fxml;
    exports com.inscription.formulaireinscription;
}