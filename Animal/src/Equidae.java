public class Equidae extends Animal {

    public Equidae(String speciesName, double weight, int age, String gender) {
        super(speciesName, weight, age, gender);
    }

    @Override
    public double getDosage() {
        return getWeight() * 0.03;
    }

    @Override
    public String getFeedSchedule() {
        return "Günde 3 kez ot ve tahıl ile beslenmelidir.";
    }
}