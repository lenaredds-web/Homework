package Baidarky;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class BaidarkyTest {

    @Test
    void testEveryonePairsPerfectly() {
        // TC-01
        Person[] people = createPeople(50, 50, 50, 50);
        Baza baza = new Baza(people, 100);
        int result = baza.calculateMinBoats();
        assertEquals(2, result, "4 человека по 50 кг должны поместиться в 2 лодки по 100 кг");
    }

    @Test
    void testNoOnePairs() {
        // TC-02
        Person[] people = createPeople(60, 70, 80);
        Baza baza = new Baza(people, 100);
        assertEquals(3, baza.calculateMinBoats(), "Тяжеловесы должны плыть по одному");
    }

    @Test
    void testMixedWeights() {
        // TC-03
        Person[] people = createPeople(20, 30, 40, 50, 60, 70);
        Baza baza = new Baza(people, 100);
        // Идеальный расклад: 70+20, 60+30, 50+40 = 3 лодки
        assertEquals(3, baza.calculateMinBoats(), "Должно получиться 3 лодки со смешанными парами");
    }

    @Test
    void testSinglePerson() {
        // TC-04
        Person[] people = createPeople(50);
        Baza baza = new Baza(people, 100);
        assertEquals(1, baza.calculateMinBoats(), "Один человек — одна лодка");
    }

    @Test
    void testPersonExactCapacity() {
        // TC-05
        Person[] people = createPeople(100, 10, 10);
        Baza baza = new Baza(people, 100);
        assertEquals(2, baza.calculateMinBoats(), "100 кг занимает лодку полностью, 10+10 влезают вместе");
    }


    @Test
    void testBoatWeightLimit() {
        // TC-07
        Boat boat = new Boat(100);
        boat.add(new Person(60));
        assertFalse(boat.canAdd(new Person(50)), "Лодка не должна брать 50 кг, если уже занято 60 (60+50 > 100)");
    }

    @Test
    void testBoatPeopleLimit() {
        // TC-08
        Boat boat = new Boat(100);
        boat.add(new Person(10));
        boat.add(new Person(10));
        assertFalse(boat.canAdd(new Person(10)), "Лодка не должна брать 3-го человека, даже если вес позволяет");
    }

    @Test
    void testPersonSorting() {
        // TC-09
        Person[] people = createPeople(80, 50, 60);
        Arrays.sort(people);

        assertEquals(50, people[0].weight, "Самый легкий должен быть первым после сортировки");
        assertEquals(60, people[1].weight);
        assertEquals(80, people[2].weight, "Самый тяжелый должен быть последним");
    }


    private Person[] createPeople(int... weights) {
        Person[] people = new Person[weights.length];
        for (int i = 0; i < weights.length; i++) {
            people[i] = new Person(weights[i]);
        }
        return people;
    }
}