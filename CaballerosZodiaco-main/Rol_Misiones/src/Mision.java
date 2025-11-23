public class Mision {
    private String name;
    private short level;
    private double rewardreal;
    private double reward;
    private double tax;

    public Mision(String name, short level, double rewardreal) {
        this.name = name;
        this.level = level;
        this.rewardreal = rewardreal;
        reward = rewardreal;
    }

    public double getRewardreal() {
        return rewardreal;
    }

    public void setRewardreal(double rewardreal) {
        this.rewardreal = rewardreal;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public short getLevel() {
        return level;
    }

    public void setLevel(short level) {
        this.level = level;
    }

    public double getReward() {
        return reward;
    }

    public void setReward(double reward) {
        this.reward = reward;
    }

    public double aporte_Santuario(){
        tax = rewardreal*0.10;
        reward=reward - tax;
        return tax;
    }

    public double aporte_Atenas(){
        if (reward<=100000){
            tax= 0;
        }else if (reward>100000 && reward<=200000){
            tax= rewardreal * 0.12;
            reward=reward -tax;
        }else if (reward>200000 && reward<=400000){
            tax= rewardreal * 0.25;
            reward=reward -tax;
        }else{
            tax= rewardreal * 0.35;
            reward=reward -tax;
        }
        return tax;
    }

    @Override
    public String toString() {
        return "• " + name + ": " +
                "Nivel: " + level +
                " | Recompensa: " + rewardreal + " $ \n";
    }
}
