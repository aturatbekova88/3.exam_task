import enums.Gender;
import models.Animal;
import models.Person;
import service.Impl.AnimalServiceImpl;
import service.Impl.PersonServiceImpl;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AnimalServiceImpl animals = new AnimalServiceImpl();
        animals.add(List.of(
                new Animal(1L,"Cat",2, Gender.FEMALE),
                new Animal(2L,"Dog",3, Gender.FEMALE),
                new Animal(3L,"Horse",5, Gender.MALE)

        ));

        PersonServiceImpl persons = new PersonServiceImpl();
        persons.add(List.of(
                new Person(1L, "Aidana", 18, Gender.FEMALE),
                new Person(2L, "Nursultan", 19, Gender.MALE),
                new Person(3L, "Sezim", 16, Gender.FEMALE)
        ));


        //System.out.println(animals.getAll());
        //System.out.println(animals.getById(3L));
        //System.out.println(animals.sortByName());
        //System.out.println(animals.filterByGender());
        //System.out.println(animals.removeByName("Dog"));
        //System.out.println(animals.clear());

        System.out.println(persons.getAll());
        //System.out.println(persons.getById(1L));
        System.out.println(persons.sortByName());
        System.out.println(persons.clear());
    }
}