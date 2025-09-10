public abstract class Pet {//מחלקה אבסטרקטית, יכולה לממש
 private String name;
 private int age;
 protected String species;

    public Pet(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public String getSpecies() {
        return species;
    }
    public abstract String makeSound();//תמומש
    public abstract String eat();

}
