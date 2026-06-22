package com.Aakash.LLM.model;

public enum LLM_Model {

    GEMMA2("gemma2:2b", "1.6 GB"),
    TINYLLAMA("tinyllama:latest", "637 MB");

    public final String modelName;
    public final String modelSize;

    LLM_Model(String modelName, String modelSize) {
        this.modelName = modelName;
        this.modelSize = modelSize;
    }
}
