package com.project.hueheavy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "formula_component")
public class FormulaComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pigmentName;

    @Column(nullable = false)
    private double amountMl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formula_id", nullable = false)
    private Formula formula;

    public FormulaComponent() {}

    public FormulaComponent(String pigmentName, double amountMl, Formula formula) {
        this.pigmentName = pigmentName;
        this.amountMl = amountMl;
        this.formula = formula;
    }

    public Long getId() {
        return id;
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

    public Formula getFormula() {
        return formula;
    }

    public void setFormula(Formula formula) {
        this.formula = formula;
    }

}
