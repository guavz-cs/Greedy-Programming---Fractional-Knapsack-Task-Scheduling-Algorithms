public class Item {
    public String name;
    public double weight;
    public double benefit;
    public double valueIndex;
    public double weightTaken;

    public Item(String name, double weight, double benefit) {
        this.name = name;
        this.weight = weight;
        this.benefit = benefit;
        this.valueIndex = benefit / weight;
        this.weightTaken = 0;
    }

    public double getWeightTaken() {
        return weightTaken;
    }

    public void setWeightTaken(double amountTaken) {
        this.weightTaken = amountTaken;
    }

    public double getValueIndex() {
        return valueIndex;
    }

    public void setValueIndex(double valueIndex) {
        this.valueIndex = valueIndex;
    }

    public String getName(){
        return this.name;
    }

    public double getWeight(){
        return this.weight;
    }

    public double getBenefit(){
        return this.benefit;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setBenefit(double benefit) {
        this.benefit = benefit;
    }

    public void display(){
        System.out.println(this.name + ", " + this.weight + ", " + this.benefit);
    }

}
