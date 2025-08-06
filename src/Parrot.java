public class Parrot extends Bird{
    public Parrot(){}
    public Parrot(String name)
    {
        super(name);
    }

    @Override
    void Makenoise() {
        super.Makenoise();
    }

    @Override
    public void fly() {
        System.out.println(getName() + "is flying");
    }
}
