class Book {
    String title;
    int price;

    Book(String title, int price) {
        this.title = title;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book[title=" + title + ", price=" + price + "]";
    }
}

class Car {}

class Student {
    int roll;

    Student(int roll) {
        this.roll = roll;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;

        Student s = (Student) o;
        return this.roll == s.roll; 
    }

    @Override
    public int hashCode() {
        return roll;  
    }
}

class Movie {
    String name;
    String hero;

    Movie(String name, String hero) {
        this.name = name;
        this.hero = hero;
    }

    @Override
    public String toString() {
        return "Movie[name=" + name + ", hero=" + hero + "]";
    }
}

class Player {
    int age;

    Player(int age) {
        this.age = age;
    }

    @Override
    public int hashCode() {
        return age;  
    }
}

public class Main5 {
    public static void main(String[] args) {

        Book b = new Book("Java", 500);
        System.out.println(b);

       
        Car c = new Car();
        System.out.println(c.getClass());

        
        Student s1 = new Student(101);
        Student s2 = new Student(101);

        System.out.println("Students equal? " + s1.equals(s2));
        System.out.println("HashCodes: " + s1.hashCode() + ", " + s2.hashCode());

       
        Movie m = new Movie("Avengers", "Iron Man");
        System.out.println(m);

       
        Player p = new Player(25);
        System.out.println("Player age hash: " + p.hashCode());
    }
}
