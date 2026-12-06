public class Main{
    public static void main(String[] args){
        class Animal{
            void eat(){
                System.out.println("Animal is eating");
             }
           }class dog extends Animal{
            void bark(){
                System.out.println("Dog is barking");
          }
        }
          dog d=new dog();
          d.eat();
          d.bark();
    }
}
