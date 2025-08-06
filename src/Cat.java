public class Cat extends Animal{

    public Cat(){
        super();
    }
    public Cat(String name)
    {
        super(name);
    }

    @Override
    void Makenoise() {

    }

    public void jump()
{
    System.out.println(getName() + " is jumping .... ");
}

}
