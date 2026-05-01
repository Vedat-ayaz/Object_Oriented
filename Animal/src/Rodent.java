public class Rodent extends Animal {

    public Rodent(String speciesName, double weight, int age, String gender) {
        super(speciesName, weight, age, gender);
    }

    @Override
    public double getDosage() {
        return getWeight() * 0.01;
    }

    @Override
    public String getFeedSchedule() {
        return "Günde birkaç kez küçük porsiyonlarla beslenmelidir.";
    }
}