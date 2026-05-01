public class Main {

    public static void main(String[] args) {

        Animal horse = new Horse(400, 5, "Male");
        Animal tiger = new Tiger(220, 7, "Female");
        Animal rat = new Rat(0.5, 1, "Male");

        Animal[] animals = {horse, tiger, rat};

        for (Animal animal : animals) {
            System.out.println("Tür: " + animal.getSpeciesName());
            System.out.println("Ağırlık: " + animal.getWeight());
            System.out.println("Yaş: " + animal.getAge());
            System.out.println("İlaç Dozu: " + animal.getDosage());
            System.out.println("Yem Programı: " + animal.getFeedSchedule());
            System.out.println("-------------------------");
        }
    }
}