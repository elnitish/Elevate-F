module org.elevate.elevategui {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires java.prefs;

    opens org.elevate.elevategui to javafx.fxml;
    opens org.elevate.elevategui.crm to javafx.fxml;
    opens org.elevate.elevategui.insc to javafx.fxml;
    opens org.elevate.elevategui.fna to javafx.fxml;
    opens org.elevate.elevategui.dashboard to javafx.fxml;
    exports org.elevate.elevategui;
    opens org.elevate.elevategui.auth to javafx.fxml;
    exports org.elevate.elevategui.common.fxmlcontrollers;
    opens org.elevate.elevategui.common.fxmlcontrollers to javafx.fxml;
    exports org.elevate.elevategui.common.backend;
    opens org.elevate.elevategui.common.backend to javafx.fxml;
}