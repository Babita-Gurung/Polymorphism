package polymorphism.pratice;

public class Eagle extends Animal {
    public void move(){
        System.out.println("Eagles can fly.");
    }

    public void move(int count){
        for(int i=0; i<count;i++) {
            System.out.println("Eagles can fly.");
        }
    }

    public void makeSound(){
        System.out.println("Eagles can make scream.");
    }
}
