public class Main {
    public static void main(String[] args) {
        Address address = new Address("Ленина", "10", 123456);
        Worker emp = new Worker(1, "Иван", address);
        System.out.println(emp);
        address.setFirstLine("Садовая");
        address.setSecondLine("20");
        address.setPinCode(234123);
        System.out.println(emp);
        Address hackedAddress = emp.getAddress();
        hackedAddress.setFirstLine("Взлом");
        System.out.println(emp);
    }
}