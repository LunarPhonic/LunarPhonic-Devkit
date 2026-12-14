package com.zsd.lunarphonic.devkit;

import com.zsd.lunarphonic.devkit.format.nnsvs.NNSVSReader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainMenuController {
    @FXML
    private Button newVB;

    @FXML
    protected void newVoicebank() {
        System.out.println(NNSVSReader.readNNSVS("dima_cv/"));
        ApplicationMain.loadScene("editor", 1280, 720);
    }
}