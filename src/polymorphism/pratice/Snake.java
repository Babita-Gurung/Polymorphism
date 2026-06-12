package polymorphism.pratice;

public class Snake extends Animal {
    public void move(){
        System.out.println("Snakes can crawl.");
    }

    public void move(int count){
        for(int i=0; i<count;i++) {
            System.out.println("Snakes can crawl.");
        }
    }

    public void makeSound(){
        System.out.println("Snakes can make hiss.");
    }
}
