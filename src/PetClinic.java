import java.util.ArrayList;
import java.util.List;

public class PetClinic {
public static void main(String[] args) {
    List<Pet> pets = new ArrayList<>();



    // יצירת מופעים של חיות מחמד והוספתן לרשימה
    Pet myDog = new Dog("Buddy", 5, "dog", "Golden Retriever");// פולימורפיזם :)
    Cat myCat = new Cat("Whiskers", 3, "cat", "Orange");
    pets.add(myDog);
    pets.add(myCat);
    // יצירת מופעים של וטרינרים
    Veterinarian generalVet = new GeneralVeterinarian("Smith");
    Veterinarian specialistVet = new SpecialistVeterinarian("Stomach","Ron");
    // הדגמת תהליך הבדיקה הכללי
    System.out.println("--- בדיקה כללית ---");
    System.out.println("הווטרינר הוא: " + generalVet.getName());
    for (Pet pet : pets) {
        System.out.println("בודק את: " + pet.getName());
        System.out.println(generalVet.examinePet(pet));
        System.out.println("החיה משמיעה קול: " + pet.makeSound());
        System.out.println("החיה אוכלת: " + pet.eat());
        System.out.println(); // רווח
        System.out.println(specialistVet.getName() + " " + specialistVet.examinePet(pet) );

}
    }
   }