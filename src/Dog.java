public class Dog {

    public void sayHello() {
        System.out.println("Ав!");
    }

    public void catchCat(Cat cat) {
        System.out.println("Кошка поймана");
        sayHello();
        cat.sayHello();
    }
}
