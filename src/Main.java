import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Person implements Comparable{
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }

    @Override
    public String toString(){
        return "Name: " + this.name + ", Age: " + this.age;
    }

    @Override
    public int compareTo(Object o){
        return getName().compareTo(((Person) o).getName());
    }

}


public class Main {
    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();
        persons.add(new Person("A", 10));
        persons.add(new Person("B", 16));
        persons.add(new Person("C", 20));
        persons.add(new Person("E", 30));
        persons.add(new Person("D", 14));

        persons.stream().map(Person::getName).forEach(System.out::println); // Print Person list with Streams and Method References

        System.out.println();

        persons.stream().sorted().map(Person::getName).forEach(System.out::println); // Print sorted Person list by name with Streams and Method References

        List<Person> minors = new ArrayList<>();
        for(Person p : persons){
            if(p.getAge() < 18) minors.add(p);
        } //Loop



        List<Person> minorsPerStream = persons
                .stream()
                .filter(p -> p.getAge() < 18)
                .collect(Collectors.toList());
                ;
                //Streams

        System.out.println(minors.equals(minorsPerStream));


        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        Arrays.stream(numbers).forEach(System.out::println); //Numbers Example with Streams and Method References

        System.out.println(persons.stream().count());
        System.out.println(persons
                .stream()
                .filter(p -> p.getAge() < 18).count()); // count example.

    }
}