// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses constructors and sub classes to store types of dogs

//Superclass
class Dog {
    private int age;
    private String name;
    private String owner;
    private String breed;

    // Default constructor
    public Dog() {
        this.age = 0;
        this.name = "Unknown";
        this.owner = "Unknown";
        this.breed = "Mixed";
    }

    // Value constructor
    public Dog(int age, String name, String owner, String breed) {
        this.age = age;
        this.name = name;
        this.owner = owner;
        this.breed = breed;
    }

    // Getters
    public int getAge() { return age; }
    public String getName() { return name; }
    public String getOwner() { return owner; }
    public String getBreed() { return breed; }

    // Setters
    public void setAge(int age) { this.age = age; }
    public void setName(String name) { this.name = name; }
    public void setOwner(String owner) { this.owner = owner; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return "Dog [Age: " + age + ", Name: " + name + ", Owner: " + owner + ", Breed: " + breed + "]";
    }
}

// Beagle class with extra attribute: tricolor
class Beagle extends Dog {
    private boolean tricolor;

    // Default constructor
    public Beagle() {
        super();  // calls Dog default constructor
        this.tricolor = false;
    }

    // Value constructor
    public Beagle(int age, String name, String owner, String breed, boolean tricolor) {
        super(age, name, owner, breed);  // calls Dog value constructor
        this.tricolor = tricolor;
    }

    public boolean isTricolor() {
        return tricolor;
    }

    public void setTricolor(boolean tricolor) {
        this.tricolor = tricolor;
    }

    @Override
    public String toString() {
        return super.toString() + ", Tricolor: " + tricolor;
    }
}

// Main driver class 
public class DogClient {
    public static void main(String[] args) {
        Dog dog = new Dog(5, "Buddy", "Alice", "Labrador");
        Beagle beagle = new Beagle(3, "Luna", "Bob", "Beagle", true);

        System.out.println(dog.toString());
        System.out.println(beagle.toString());
    }
}
