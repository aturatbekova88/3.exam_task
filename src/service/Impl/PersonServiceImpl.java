package service.Impl;

import dao.Database;
import enums.Gender;
import models.Person;
import service.GenericService;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PersonServiceImpl implements GenericService<Person> {

    Scanner scanner = new Scanner(System.in);

    @Override
    public String add(List<Person> t) {
        Database.users.addAll(t);
        return "Успешно добавлено!";
    }

    @Override
    public Person getById(Long id) {
        return Database.users.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .get();
    }

    @Override
    public String removeByName(String name) {
        boolean removed = Database.users.removeIf(
                p -> p.getName().equalsIgnoreCase(name)
        );
        return removed ? "Успешно удалено!" : "Удаление не осуществленно!";
    }

    @Override
    public List<Person> getAll() {
        return Database.users;
    }

    @Override
    public List<Person> sortByName() {
        System.out.println("1 - Ascending | 2 - Descending");
        System.out.print("Выберите выборку (1/2): ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            return Database.users.stream()
                    .sorted(Comparator.comparing(Person::getName))
                    .collect(Collectors.toList());
        } else {
            return Database.users.stream()
                    .sorted(Comparator.comparing(Person::getName).reversed())
                    .collect(Collectors.toList());
        }
    }

    @Override
    public List<Person> filterByGender() {
        System.out.println("1 - FEMALE | 2 - MALE");
        System.out.print("Выберите выборку (1/2): ");
        int choice = scanner.nextInt();
        Gender gender = (choice == 1) ? Gender.FEMALE : Gender.MALE;
        return Database.users.stream()
                .filter(p -> p.getGender() == gender)
                .collect(Collectors.toList());
    }

    @Override
    public List<Person> clear() {
        Database.users.clear();
        return Database.users;
    }
}
