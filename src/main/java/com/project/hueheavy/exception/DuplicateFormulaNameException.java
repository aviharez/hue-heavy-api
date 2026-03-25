package com.project.hueheavy.exception;

public class DuplicateFormulaNameException extends RuntimeException {

    public DuplicateFormulaNameException(String name) {
        super("A formula with the name '" + name + "' already exists");
    }

}
