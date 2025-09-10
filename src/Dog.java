public class Dog extends Pet {
    private String breed;
    public Dog(String name, int age, String species, String breed) {
        super(name, age, species);
        this.breed = breed;
    }

    @Override
    public String makeSound(){
        return "woof";
    }
    @Override
    public String eat(){
        return "dog food";
    }
}
