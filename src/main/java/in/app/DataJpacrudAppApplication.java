package in.app;

import in.app.model.Product;
import in.app.services.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;

@SpringBootApplication
public class DataJpacrudAppApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(DataJpacrudAppApplication.class, args);
        ProductService service = run.getBean(ProductService.class);

//        // ---------- Apple Products ----------
//        Product p1 = new Product();
//        p1.setName("iPhone 15 Pro");
//        p1.setDescription("Apple flagship smartphone with A17 Pro chip");
//        p1.setQuantity(25);
//        p1.setPrice(149999.0);
//        service.save(p1);
//
//        Product p2 = new Product();
//        p2.setName("iPad Air");
//        p2.setDescription("Apple tablet with M2 chip and 10.9-inch display");
//        p2.setQuantity(20);
//        p2.setPrice(59999.0);
//        service.save(p2);
//
//        Product p3 = new Product();
//        p3.setName("iMac 24-inch");
//        p3.setDescription("Apple all-in-one desktop with M3 chip");
//        p3.setQuantity(18);
//        p3.setPrice(129999.0);
//        service.save(p3);
//
//        Product p4 = new Product();
//        p4.setName("iPod Touch");
//        p4.setDescription("Apple portable music player with Retina display");
//        p4.setQuantity(30);
//        p4.setPrice(19999.0);
//        service.save(p4);
//
//        //---------- SAMSUNG PRODUCTS ---------
//        Product s1 = new Product();
//        s1.setName("Samsung Galaxy Phone");
//        s1.setDescription("Samsung smartphone with Dynamic AMOLED display and Exynos processor");
//        s1.setQuantity(25);
//        s1.setPrice(74999.0);
//        service.save(s1);
//
//        Product s2 = new Product();
//        s2.setName("Samsung Smart TV");
//        s2.setDescription("Samsung 55-inch 4K UHD Smart LED TV");
//        s2.setQuantity(22);
//        s2.setPrice(55999.0);
//        service.save(s2);
//
//        Product s3 = new Product();
//        s3.setName("Samsung Galaxy Tab");
//        s3.setDescription("Samsung tablet with Snapdragon processor and S-Pen support");
//        s3.setQuantity(30);
//        s3.setPrice(42999.0);
//        service.save(s3);
//
//        Product s4 = new Product();
//        s4.setName("Samsung Smart Watch");
//        s4.setDescription("Samsung wearable device with fitness tracking and AMOLED display");
//        s4.setQuantity(19);
//        s4.setPrice(22999.0);
//        service.save(s4);
//
//        Product s5 = new Product();
//        s5.setName("Samsung Soundbar");
//        s5.setDescription("Samsung Dolby Atmos soundbar with wireless subwoofer");
//        s5.setQuantity(27);
//        s5.setPrice(19999.0);
//        service.save(s5);
//
//
//        // ---------- SONY PRODUCTS ----------
//        Product so1 = new Product();
//        so1.setName("Sony Xperia Phone");
//        so1.setDescription("Sony smartphone with OLED display and powerful camera");
//        so1.setQuantity(24);
//        so1.setPrice(68999.0);
//        service.save(so1);
//
//        Product so2 = new Product();
//        so2.setName("Sony Bravia TV");
//        so2.setDescription("Sony 65-inch Bravia OLED Smart TV with 4K HDR");
//        so2.setQuantity(20);
//        so2.setPrice(119999.0);
//        service.save(so2);
//
//        Product so3 = new Product();
//        so3.setName("Sony WH-1000XM5 Headphones");
//        so3.setDescription("Sony wireless noise-cancelling over-ear headphones");
//        so3.setQuantity(35);
//        so3.setPrice(29999.0);
//        service.save(so3);
//
//        Product so4 = new Product();
//        so4.setName("Sony PlayStation 5");
//        so4.setDescription("Sony next-gen gaming console with ultra-fast SSD");
//        so4.setQuantity(18);
//        so4.setPrice(49999.0);
//        service.save(so4);
//
//        Product so5 = new Product();
//        so5.setName("Sony Bluetooth Speaker");
//        so5.setDescription("Sony portable Bluetooth speaker with extra bass");
//        so5.setQuantity(28);
//        so5.setPrice(15999.0);
//        service.save(so5);
//        Product p = service.getById(1);
//        p.setPrice(p.getPrice()-10000);
//        service.update(p);
//        System.out.println(service.getById(1));

//        // ---------- PRODUCTS WITH QUANTITY < 12 ----------
//
//        Product p1 = new Product();
//        p1.setName("Apple AirPods Pro");
//        p1.setDescription("Apple wireless earbuds with active noise cancellation");
//        p1.setQuantity(10);
//        p1.setPrice(24999.0);
//        service.save(p1);
//
//        Product p2 = new Product();
//        p2.setName("Samsung Galaxy Buds");
//        p2.setDescription("Samsung wireless earbuds with ambient sound mode");
//        p2.setQuantity(8);
//        p2.setPrice(12999.0);
//        service.save(p2);
//
//        Product p3 = new Product();
//        p3.setName("Sony Handycam");
//        p3.setDescription("Sony full HD handycam with 30x optical zoom");
//        p3.setQuantity(9);
//        p3.setPrice(34999.0);
//        service.save(p3);
//
//        Product p4 = new Product();
//        p4.setName("Apple Magic Keyboard");
//        p4.setDescription("Apple wireless keyboard with numeric keypad");
//        p4.setQuantity(5);
//        p4.setPrice(11999.0);
//        service.save(p4);
//
//        Product p5 = new Product();
//        p5.setName("Samsung SSD 1TB");
//        p5.setDescription("Samsung portable solid-state drive with USB-C support");
//        p5.setQuantity(11);
//        p5.setPrice(8999.0);
//        service.save(p5);
//
//        Product p6 = new Product();
//        p6.setName("Sony Camera Lens");
//        p6.setDescription("Sony E-mount 50mm f/1.8 prime lens");
//        p6.setQuantity(7);
//        p6.setPrice(24999.0);
//        service.save(p6);
//        List<Product> list = service.getAllProducts();
//        for(Product p : list) System.out.println(p);


//        System.out.println(service.findByName("iPhone 15 pro"));
//
//        list = service.findByPriceRange(10000, 50000);
//        for(Product p : list) System.out.println(p);
//
//        list = service.search("phone");
//        for(Product p : list) System.out.println(p);

        List<Product> list = service.getBelowThreshold();
        for(Product p : list) System.out.println(p);

    }
}
