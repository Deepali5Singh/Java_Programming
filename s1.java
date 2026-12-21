public class s1{
    int age;
    String name;
    float height;

    s1 (String name, int age, float height){
        this.name = name;
        this.age =age;
        this.height = height;
    }
    void display(){

        System.out.println(name);
          System.out.println(age);
            System.out.println(height);
    }
public static void main (String [] args){
s1 s = new s1 ("Raj", 18, 4.5f);
s.display();
}
}