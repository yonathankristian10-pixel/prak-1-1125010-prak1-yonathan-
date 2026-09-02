package prak1.pbo.yonathan.kristian;

    public abstract class Hewan {
    protected String name;
    protected int age;
    protected String food;

    public Hewan(String name, int age, String food) {
        this.name = name;
        this.age = age;
        this.food = food;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getFood() {
        return food;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public abstract String printSound();

    public String printData() {
        return "Nama: " + name +
               "\nUmur: " + age +
               "\nMakanan: " + food;
    }
  }

abstract class HewanDarat extends Hewan {
    protected int numberOfLegs;

    public HewanDarat(String name, int age, String food, int numberOfLegs) {
        super(name, age, food);
        this.numberOfLegs = numberOfLegs;
    }

    public int getNumberOfLegs() {
        return numberOfLegs;
    }

    public void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }

    public void move() {
        System.out.println(name + " bergerak menggunakan kaki.");
    }

    @Override
    public String printData() {
        return super.printData() +
               "\nJumlah Kaki : " + numberOfLegs;
    }
}