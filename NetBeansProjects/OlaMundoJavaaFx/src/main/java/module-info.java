module com.mycompany.olamundojavaafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.olamundojavaafx to javafx.fxml;
    exports com.mycompany.olamundojavaafx;
}
