package OOPS.class_object_Constructor;

public class Details {
    //Attributes

    public int id;
    public int age;
    public String name;
    public int nos;

// constructor
    //-> Default constructor  -> garbage

    public Details(){
        System.out.println("Details default constructor");
    }

    public Details(int id, int age,String name, int nos){
        System.out.println("Parameterised Constructor");
        this.id=id;
        this.age=age;
        this.name=name;
        this.nos=nos;
    }

    // methosd -> behviors

    public void study(){
        System.out.println(name + "  sleeping");
    }

    public void bunk(){
        System.out.println(name + "Bunking");
    }


}
