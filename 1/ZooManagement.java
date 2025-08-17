class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void showFoodInfo() {
        System.out.println("Informasi makanan belum ditentukan");
    }
}


class Herbivore extends Animal {
    public Herbivore(String name) {
        super(name);
    }

    @Override
    public void showFoodInfo() {
        System.out.println(getName() + " makan tumbuhan");
    }
}

class Carnivore extends Animal {
    public Carnivore(String name) {
        super(name);
    }

    @Override
    public void showFoodInfo() {
        System.out.println(getName() + " makan daging");
    }
}

public class ZooManagement {
    public static void main(String[] args) {
        Animal singa = new Carnivore("Singa (panthera leo)");
        Animal kambing = new Herbivore("Kambing (Capra hirpus)");

        singa.showFoodInfo();
        kambing.showFoodInfo();
    }
}