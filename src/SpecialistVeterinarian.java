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
        return "Specialized examination (" + this.specialty + "): " + this.name + " performs a detailed check-up on " + pet.getName() + " for its " + this.specialty + ".";
    }

}
