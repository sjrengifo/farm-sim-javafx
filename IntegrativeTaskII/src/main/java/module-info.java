module org.icesi.integrativetaskii {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens org.icesi.integrativetaskii to javafx.fxml;
    exports org.icesi.integrativetaskii;
    exports org.icesi.integrativetaskii.control;
    opens org.icesi.integrativetaskii.control to javafx.fxml;
}