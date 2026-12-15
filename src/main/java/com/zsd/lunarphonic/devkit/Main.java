package com.zsd.lunarphonic.devkit;

import com.zsd.lunarphonic.ai.OrtNatives;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        OrtNatives.select(Path.of("build", "natives"));
        ApplicationMain.main(args);
    }
}