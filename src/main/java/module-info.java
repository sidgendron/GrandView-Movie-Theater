module org.champlain.prog2.grandviewmovietheater {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.jfr;


    opens org.champlain.prog2.grandviewmovietheater to javafx.fxml;
    exports org.champlain.prog2.grandviewmovietheater;
    opens org.champlain.prog2.grandviewmovietheater.Model to javafx.fxml;
    exports org.champlain.prog2.grandviewmovietheater.Model;
    opens org.champlain.prog2.grandviewmovietheater.Controllers to javafx.fxml;
    exports org.champlain.prog2.grandviewmovietheater.Controllers;
}