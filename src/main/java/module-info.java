module com.zsd.lunarphonic.devkit {
    requires javafx.fxml;
    requires javafx.web;

    requires org.kordamp.ikonli.javafx;
    requires atlantafx.base;

    requires com.microsoft.onnxruntime;
    requires java.desktop;

    opens com.zsd.lunarphonic.devkit to javafx.fxml;
    exports com.zsd.lunarphonic.devkit;
}