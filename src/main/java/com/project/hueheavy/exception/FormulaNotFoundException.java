package com.project.hueheavy.exception;

public class FormulaNotFoundException extends RuntimeException {

    public FormulaNotFoundException(String name) {
        super("Formula not found with name: " + name);
    }

}
