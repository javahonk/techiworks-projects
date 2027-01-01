class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Shallow comparison
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && name.equals(person.name); // Deep comparison
    }
}

public class ComparisonExample {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Alice", 30);
        Person p3 = p1;

        System.out.println(p1 == p3); // Shallow comparison, true
        System.out.println(p1 == p2); // Shallow comparison, false
        System.out.println(p1.equals(p2)); // Deep comparison, true
    }
}
