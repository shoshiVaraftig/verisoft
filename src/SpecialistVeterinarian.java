public class SpecialistVeterinarian implements Veterinarian {
    private String specialty;
    private String name;
public SpecialistVeterinarian(String specialty, String name) {
    this.specialty = specialty;
    this.name = name;
}
    @Override
    public String getName() {
        return name;
    }

    public String examinePet(Pet pet){
        return "The specialized veterinarian " + this.name + " is performing a " + this.specialty + " examination on " + pet.getName() + ".";
    }

}
