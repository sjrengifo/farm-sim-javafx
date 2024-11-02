module org.icesi.integrativetaskii {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.icesi.integrativetaskii to javafx.fxml;
    exports org.icesi.integrativetaskii;
}