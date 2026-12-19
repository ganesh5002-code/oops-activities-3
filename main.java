public class Animal {
    public String name;
    public int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    public void MakeSound() {
        System.out.println("Animals make sounds.");
    }
}

class Dog extends Animal {
    private String Breed;

    public Dog(String name, int age, String Breed) {
        super(name, age);
        this.Breed = Breed;
    }

    public String getBreed() {
        return this.Breed;
    }

    @Override
    public void MakeSound() {
        System.out.println("The dog barks.");
    }
}

class Cat extends Animal {
    private Boolean is_indoor;

    public Cat(String name, int age, Boolean is_indoor) {
        super(name, age);
        this.is_indoor = is_indoor;
    }

    public Boolean get_ISINDOOR() {
        return this.is_indoor;
    }

    @Override
    public void MakeSound(){
        System.out.println("The cat meows.");
    }
}

public class main {
    public static void main(String[] args) {
        Dog d = new Dog("Jerry", 10, "Golden Retriever");
        Cat c = new Cat("Felice", 12, true);

        System.out.println("Dog name: " + d.getName() + "\nAge: " + d.getAge() + "\nBreed:" + d.getBreed() + "\nSound: " + d.MakeSound());
        System.out.println("Cat name: " + c.getName() + "\nAge: " + c.getAge() + "\nIndoor" + c.get_ISINDOOR() + "\nSound: " + c.MakeSound());
    }
}