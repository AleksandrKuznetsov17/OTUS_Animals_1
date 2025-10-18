package programm.animals;

public abstract class AbAnimal {
    private String name;
    private String color;
    private int age;
    private int weight;

    public AbAnimal(String name, String color, int age, int weight){
        this.name = name;
        this.color = color;
        this.age = age;
        this.weight = weight;
    }


    public void say() {
        System.out.println("Я говорю");
    }

    public void go(){
        System.out.println("Я иду");
    }

    public void drink() {
        System.out.println("Я пью");
    }

    public void eat() {
        System.out.println("Я ем");
    }

    public int getWeight() {
        return weight;
    }

    public int getAge() {
        return age;
    }

    public String getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Привет! Меня зовут " + name + ", мне " + age + " " + correctingAge(age) + ", я вешу - " + weight + " кг, мой цвет - " + color;
    }

    private String correctingAge(int age){
        if(age ==1){
            return "год";
        }
        else if (age >= 2 && age <= 4){
            return "года";
        }
        else {
            return "лет";
        }
    }
}
