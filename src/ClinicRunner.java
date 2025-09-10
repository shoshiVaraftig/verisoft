import java.util.ArrayList;
import java.util.List;

public class ClinicRunner {

    public void runSimulation() {
        // יצירת מופעים של חיות מחמד
        List<Pet> pets = new ArrayList<>();



        // יצירת מופעים של חיות מחמד והוספתן לרשימה
        Pet myDog = new Dog("Buddy", 5, "dog", "Golden Retriever");// פולימורפיזם :)
        Cat myCat = new Cat("Whiskers", 3, "cat", "Orange");
        pets.add(myDog);
        pets.add(myCat);


        // יצירת מופעים של וטרינרים
        Veterinarian generalVet = new GeneralVeterinarian("Dr. Smith");
        Veterinarian specialistVet = new SpecialistVeterinarian("Stomach", "Dr. Ron");

        // הדגמת תהליך הבדיקה
        System.out.println("--- General Examination ---");
        for (Pet pet : pets) {
            System.out.println("The veterinarian is: " + generalVet.getName());
            System.out.println(generalVet.examinePet(pet));
            System.out.println();
        }

        System.out.println("--- Specialist Examination ---");
        for (Pet pet : pets) {
            System.out.println("The veterinarian is: " + specialistVet.getName());
            System.out.println(specialistVet.examinePet(pet));
            System.out.println();
        }
    }
}