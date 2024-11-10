module org.icesi.integrativetaskii {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.icesi.integrativetaskii to javafx.fxml;
    exports org.icesi.integrativetaskii;
    exports org.icesi.integrativetaskii.control;
    opens org.icesi.integrativetaskii.control to javafx.fxml;
}