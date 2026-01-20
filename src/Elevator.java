public class Elevator {

    public static final int MAX_CAPACITY = 4;
    public static final int MAX_WEIGHT = 400;
    private Person[] persons;
    private int peopleNumberNow;


    public Elevator() {
        peopleNumberNow = 0;
        this.persons = new Person[MAX_CAPACITY];
        System.out.println("elevator created");
    }


    int totalWeight() {
        int fullWeight = 0;
        if (persons[0] != null) {
            fullWeight += persons[0].getWeight();
        } else if (persons[1] != null) {
            fullWeight += persons[1].getWeight();
        } else if (persons[2] != null) {
            fullWeight += persons[2].getWeight();
        } else if (persons[3] != null) {
            fullWeight += persons[3].getWeight();
        }
        return fullWeight;
    }

    void add(Person p1) {
        if (peopleNumberNow == MAX_CAPACITY) {
            System.out.println("nie ma miejsca");
        } else if (totalWeight() < 400) {
            System.out.println("winda jest za ciężka");
        } else {
            peopleNumberNow++;
            System.out.println("możesz wejsć");
        }
        System.out.println(p1.getWeight());
    }
}
