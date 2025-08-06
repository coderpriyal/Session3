public abstract class Animal {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Animal() {
    }

    public Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println("My " + name + " is eating..");
    }

    // Abstract method to be implemented by subclasses
    abstract void Makenoise();

    void sleep() {
        System.out.println("My " + name + " is sleeping..");
    }

    void play() {
        System.out.println("My " + name + " is playing..");
    }
}
