package ex_15_Inheritance.Single_Inheritance;

public class Lab01_Single_Inheritance {
        public static void main(String[] args) {
                Dog D1= new Dog();
                D1.eat();
                D1.bark();
        }

}
//Parent class
class Animal{
        void eat(){
                System.out.println("Animal eats..!");
        }
}
//Subclass
class Dog extends Animal{
        void bark(){
                System.out.println("Dog barks..!");
        }
}

