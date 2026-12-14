package com.zsd.lunarphonic.devkit;

import com.zsd.lunarphonic.devkit.format.nnsvs.NNSVSReader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class EditorController {
    @FXML
    private Button newVB;

    @FXML
    protected void newVoicebank() {
        ApplicationMain.loadScene("editor", 1280, 720);
    }
}