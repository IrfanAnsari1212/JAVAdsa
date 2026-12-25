package OOPS.Encapsulation;

public class Demo {
    // 1. Private fields (hidden data)
    private int id;
    private int age;
    private String name;
    private int experience;

    // 2. Constructor
    public Demo(int id, int age, String name, int experience) {
        this.id = id;
        setAge(age); // uses setter validation
        this.name = name;
        setExperience(experience);
    }

    // 3. Getters (read data) and Setters (update data safely)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience >= 0) {
            this.experience = experience;
        } else {
            System.out.println("Experience cannot be negative.");
        }
    }

    public static void main(String[] args) {
        Demo d1 = new Demo(101, 26, "Irfan", 5);
        Demo d2 = new Demo(102, 24, "Rijwan", 3);
        Demo d3 = new Demo(103, 28, "Aman", 7);

        // Reading values with getters
        System.out.println(d1.getId() + " - " + d1.getName() + ", Age: " + d1.getAge());

        // Updating values with setters
        d1.setAge(27);
        d1.setExperience(6);
        System.out.println("Updated " + d1.getName() + ": Age " + d1.getAge() + ", Exp " + d1.getExperience());

        // Blocked invalid update (encapsulation in action)
        d2.setAge(-5);
        System.out.println(d2.getName() + "'s age stayed: " + d2.getAge());
    }
}
