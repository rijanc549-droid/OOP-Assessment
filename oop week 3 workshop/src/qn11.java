class Address {
    private String street;
    private String city;
    private int zipCode;

    public void setStreet(String s) { street = s; }
    public void setCity(String c) { city = c; }
    public void setZipCode(int z) { zipCode = z; }

    public String getCity() { return city; }
}

public class qn11 {
    public static void main(String[] args) {
        Address a = new Address();

        a.setStreet("New Road");
        a.setCity("Kathmandu");
        a.setZipCode(44600);

        System.out.println(a.getCity());
    }
}