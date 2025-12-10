package service.Impl;

import dao.Database;
import enums.Gender;
import models.Animal;
import service.GenericService;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AnimalServiceImpl implements GenericService<Animal> {

    Scanner scanner = new Scanner(System.in);

    @Override
    public String add(List<Animal> t) {
        Database.animals.addAll(t);
        return "Успешно добавлено!";
    }

    @Override
    public Animal getById(Long id) {
        return Database.animals.stream()
                .filter(animal -> animal.getId().equals(id))
                .findFirst()
                .get();
    }

    @Override
    public String removeByName(String name) {
        boolean removed = Database.animals.removeIf(
                animal -> animal.getName().equalsIgnoreCase(name)
        );
        return removed ? "Успешно удалено!" : "Удаление не осуществленно!";
    }

    @Override
    public List<Animal> getAll() {
        return Database.animals;
    }

    @Override
    public List<Animal> sortByName() {
        System.out.println("1 - Ascending | 2 - Descending");
        System.out.print("Введите выборку(1/2): ");
        int choice = scanner.nextInt();
        return (choice == 1)
                ? Database.animals.stream()
                .sorted(Comparator.comparing(Animal::getName))
                .collect(Collectors.toList())
                : Database.animals.stream()
                .sorted(Comparator.comparing(Animal::getName).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<Animal> filterByGender() {
        System.out.println("1 - FEMALE | 2 - MALE");
        System.out.print("Введите выборку(1/2): ");
        int choice = scanner.nextInt();
        Gender gender = (choice == 1) ? Gender.FEMALE : Gender.MALE;
        return Database.animals.stream()
                .filter(a -> a.getGender() == gender)
                .collect(Collectors.toList());
    }

    @Override
    public List<Animal> clear() {
        Database.animals.clear();
        return Database.animals;
    }


}
