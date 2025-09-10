public class GeneralVeterinarian implements Veterinarian {
    private String name;
    public GeneralVeterinarian(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
public String examinePet(Pet pet) {
    return "General examination: " + this.name + " observes " + pet.getName() + ", hears " + pet.makeSound() + ", and notes it eats " + pet.eat() + ".";
};
}
