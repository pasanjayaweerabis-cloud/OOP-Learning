public interface Fruits {
    public void eat();

    public default void buy(){
        System.out.println("I am gonna buy a fruit.");
    }

    String name = "Pasan";

}
