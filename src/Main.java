public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];


        products[0] = new Product();
        products[0].setName("Headphones");
        products[0].setCategory("Audio");
        products[0].setPrice(25000.0);


        products[1] = new Product("Desk Chair", "Furniture", 48000.0);


        products[2] = new Product();
        products[2].setName("Backpack");
        products[2].setCategory("Accessories");
        products[2].setPrice(15500.0);


        products[3] = new Product("Electric Kettle", "Appliances", 12000.0);


        products[4] = new Product("Notebook", "Stationery", 900.0);


        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}