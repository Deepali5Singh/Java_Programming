public class Calculator1{
void add(int a, int b){
int sum = a+ b;
System.out.println(sum);
} 

void add(int c, float d){
double diff = c -  d;
System.out.println(diff);
} 

void add(float e, int f){
double mul = e * f;
System.out.println(mul);
} 

void add(float e, float f){
double div = e / f;
System.out.println(div);
} 

    public static void main(String[] args){
Calculator1 cal = new Calculator1();
cal.add(4, 5);
cal.add(4, 5.6f);
cal.add(4.6f, 5);
cal.add(4.8f, 2.4f);
    }
}