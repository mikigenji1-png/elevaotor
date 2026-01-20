public class elevatorTest {
    public static void main(String[] args) {
        Person[] persons = new Person[5];
        persons[0] = new Person(1,90);
        persons[1] = new Person(1,200);
        persons[2] = new Person(1,100);
        persons[3] = new Person(1,200);
        persons[4] = new Person(1,200);



        Elevator elevator = new Elevator();
        elevator.add(persons[0]);
        elevator.add(persons[1]);
        elevator.add(persons[2]);
        elevator.add(persons[3]);


    }
}
