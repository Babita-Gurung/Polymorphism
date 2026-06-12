import polymorphism.pratice.Animal;
import polymorphism.pratice.Eagle;
import polymorphism.pratice.Snake;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Snake snake = new Snake();
        Eagle eagle = new Eagle();

        animal.makeSound();

        //eagle and snake classes have over written makeSound() method of Animal class using the same method signature
        eagle.makeSound();
        snake.makeSound();

        System.out.println("************************");
        //eagle abd snake classes have overloaded the method move over writing the method move along with a parameter
        eagle.move(2);
        snake.move(2);

    }
}