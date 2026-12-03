package entities;

public class Company extends TaxPayer {

    private int numberOfEmloyees;

    public Company() {
        super();
    }

    public Company(String name, Double anualIncome, int numberOfEmloyees) {
        super(name, anualIncome);
        this.numberOfEmloyees = numberOfEmloyees;
    }

    public int getNumberOfEmployees() {
        return this.numberOfEmloyees;
    }

    @Override
    public Double tax() {
        if (getNumberOfEmployees() > 10) {
            Double tax = getAnualIncome() * 0.14;
            return tax;
        }
        else {
            Double tax = getAnualIncome() * 0.16;
            return tax;
        }
    }
}