//single inheritance 
class Animal{//Parent class
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{// child class
    void bark(){
        System.out.println("Dog is barking");
    }

public static void main(String args[]){
    Dog d=new Dog();//one parent class and one child class
    d.eat();
    d.bark();
}
}
