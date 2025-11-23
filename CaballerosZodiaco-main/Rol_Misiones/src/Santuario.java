public class Santuario {
    private double tax_S;
    private double tax_A;
    private Caballero knight;

    public Santuario() {
        this.tax_S = 0;
        this.tax_A = 0;
    }

    public double getTax_S() {
        return tax_S;
    }

    public void setTax_S(double tax_S) {
        this.tax_S = tax_S;
    }

    public double getTax_A() {
        return tax_A;
    }

    public void setTax_A(double tax_A) {
        this.tax_A = tax_A;
    }

    public Caballero getKnight() {
        return knight;
    }

    public void setKnight(Caballero knight) {
        this.knight = knight;
    }
}
