public class Caballero {
    private String ID;
    private String name;
    private Rank rango;
    private String constelation;
    private int power;
    private Mision m1;
    private double aport;
    private double tax;
    private double reward;

    public Caballero() {
    }

    public Caballero(String ID, String name, String constelation, int power) {
        this.ID = ID;
        this.name = name;
        this.constelation = constelation;
        this.power = power;
        tax=0;
        aport=0;
        m1=null;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setConstelation(String constelation) {
        this.constelation = constelation;
    }

    public String getName() {
        return name;
    }

    public Rank getRango() {
        return rango;
    }

    public void setRango(Rank rango) {
        this.rango = rango;
    }

    public String getConstelation() {
        return constelation;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public Mision getM1() {
        return m1;
    }

    public void setM1(Mision m1) {
        this.m1 = m1;
        tax=m1.aporte_Atenas();
        aport=m1.aporte_Santuario();
        reward= m1.getReward();
    }

    public double getAport() {
        return aport;
    }

    public void setAport(float aport) {
        this.aport = aport;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(float tax) {
        this.tax = tax;
    }

    public double getReward() {
        return reward;
    }

    public void setReward(double reward) {
        this.reward = reward;
    }

    public String llamartax(){
        return "◘ ID: " + ID + ", NOMBRE: " + name + ", PODER: " + power + ", RANGO: " + rango + "\n • MISION: " + m1 + "\n"
                + "APORTE AL SANTUARIO: " + aport + "\n"
                + "IMPUESTO DEL REINO: " + tax + "\n"
                + "RECOMPENSA NETA A RECIBIR: " + reward ;
    }

    public String llamarcab(){
        return "◘ ID: " + ID + ", NOMBRE: " + name + ", PODER: " + power + ", RANGO: " + rango + "\n • MISION: " + m1 + "\n";
    }

    @Override
    public String toString() {
        return "• ID: " + ID + ", Nombre: " + name + ", Poder: " + power + ", Rango: " + rango;
    }
}