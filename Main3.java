class Superclass
{
 int number = 55;
}
class Subclass extends Superclass
{
 int number = 98;
 void printNumber(){
System.out.println(number);
 }
}
class Main3{
 public static void main3(String args[]){
Subclass sub= new Subclass();
sub.printNumber();
 }
}