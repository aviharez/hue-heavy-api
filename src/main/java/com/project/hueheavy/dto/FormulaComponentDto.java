package com.project.hueheavy.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

public class FormulaComponentDto {

    @NotBlank(message = "Pigment name must not be blank")
    private String pigmentName;

    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private double amountMl;

    public FormulaComponentDto() {}

    public FormulaComponentDto(String pigmentName, double amountMl) {
        this.pigmentName = pigmentName;
        this.amountMl = amountMl;
    }

    public String getPigmentName() {
        return pigmentName;
    }

    public void setPigmentName(String pigmentName) {
        this.pigmentName = pigmentName;
    }

    public double getAmountMl() {
        return amountMl;
    }

    public void setAmountMl(double amountMl) {
        this.amountMl = amountMl;
    }

}
