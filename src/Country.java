public interface Country {
    public void countryStatus();
    public default void pain(){
        System.out.println("Acsessed Country..");
    }
}
