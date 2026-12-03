package entities;

public class Individual extends TaxPayer {

    private Double healthExpenditures;

    public Individual() {
        super();
    }

    public Individual(String name, Double anualIncome, Double healthExpenditures) {
        super(name, anualIncome);
        this.healthExpenditures = healthExpenditures;
    }

    public Double getHealthExpenditures() {
        return this.healthExpenditures;
    }

    @Override
    public Double tax() {
        if (getAnualIncome() < 20000.00) {
            Double tax = (getAnualIncome() * 0.15) - (getHealthExpenditures() * 0.50);
            return tax;
        }
        else {
            Double tax = (getAnualIncome() * 0.25) - (getHealthExpenditures() * 0.50);
            return tax;
        }
    }
}