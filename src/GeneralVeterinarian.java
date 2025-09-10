public class GeneralVeterinarian implements Veterinarian {
    private String name;
    public GeneralVeterinarian(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
public String examinePet(Pet pet) {
    return "Dr. " + this.name + " is performing a general checkup on " + pet.getName() + ".";
};
}
