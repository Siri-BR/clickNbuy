package com.m15.clicknbuy.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.m15.clicknbuy.entity.User;
import com.m15.clicknbuy.repository.UserRepository;
import com.m15.clicknbuy.entity.Product;
import com.m15.clicknbuy.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Component
public class AdminInitializer implements CommandLineRunner {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create Admin
        if (!userRepository.findByEmail("admin@gmail.com").isPresent()) {
            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setMobile(9999999999L);
            admin.setGender("Male");
            admin.setVerified(true);
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
            System.out.println("Admin account created: admin@gmail.com / admin123");
        }

        // Create Demo User
        if (!userRepository.findByEmail("demo@gmail.com").isPresent()) {
            User demo = new User();
            demo.setName("Demo User");
            demo.setEmail("demo@gmail.com");
            demo.setPassword(passwordEncoder.encode("demo123"));
            demo.setMobile(8888888888L);
            demo.setGender("Male");
            demo.setVerified(true);
            demo.setRole("ROLE_USER");
            userRepository.save(demo);
            System.out.println("Demo User account created: demo@gmail.com / demo123");
        }

        // Seed 50+ Products
        if (productRepository.count() == 0) {
            System.out.println("Seeding 50+ clickNbuy products...");
            List<Product> products = new ArrayList<>();

            // ELECTRONICS
            products.add(new Product(null, "Sony WH-1000XM4 Noise Cancelling Headphones", 24990.0, 50, "Industry-leading noise canceling with Dual Noise Sensor technology.", "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?auto=format&fit=crop&q=80", "Electronics", null));
            products.add(new Product(null, "Apple iPad Air (5th Generation)", 54900.0, 30, "M1 chip for next-level performance. 10.9-inch Liquid Retina display.", "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?auto=format&fit=crop&q=80", "Electronics", null));
            products.add(new Product(null, "Logitech MX Master 3S Wireless Mouse", 9499.0, 100, "Any-surface tracking, quiet clicks, and hyper-fast scrolling.", "https://images.unsplash.com/photo-1527814050087-379381547994?auto=format&fit=crop&q=80", "Electronics", null));
            products.add(new Product(null, "LG 27 inch 4K UHD Monitor", 28999.0, 40, "VESA DisplayHDR 400 with sRGB 99% color gamut.", "https://images.unsplash.com/photo-1527443154391-507e9dc6c5cc?auto=format&fit=crop&q=80", "Electronics", null));
            products.add(new Product(null, "JBL Flip 6 Portable Bluetooth Speaker", 11999.0, 80, "IP67 waterproof and dustproof. 12 hours of playtime.", "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?auto=format&fit=crop&q=80", "Electronics", null));

            // FASHION
            products.add(new Product(null, "Men's Classic White T-Shirt", 499.0, 200, "100% premium cotton standard fit t-shirt.", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&q=80", "Fashion", null));
            products.add(new Product(null, "Women's Denim Jacket", 1899.0, 150, "Classic denim jacket with a relaxed fit.", "https://images.unsplash.com/photo-1523381210434-271e8be1f52b?auto=format&fit=crop&q=80", "Fashion", null));
            products.add(new Product(null, "Nike Air Force 1 Sneakers", 7495.0, 60, "The classic everyday sneaker with responsive cushioning.", "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?auto=format&fit=crop&q=80", "Fashion", null));
            products.add(new Product(null, "Unisex Aviator Sunglasses", 1299.0, 120, "Polarized lenses with 100% UV protection.", "https://images.unsplash.com/photo-1511499767150-a48a237f0083?auto=format&fit=crop&q=80", "Fashion", null));
            products.add(new Product(null, "Leather Crossbody Bag", 2499.0, 80, "Genuine leather bag with adjustable strap.", "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?auto=format&fit=crop&q=80", "Fashion", null));

            // GROCERY
            products.add(new Product(null, "Organic Apples (1 kg)", 250.0, 300, "Freshly handpicked organic apples.", "https://images.unsplash.com/photo-1560806887-1e4cd0b6fac6?auto=format&fit=crop&q=80", "Grocery", null));
            products.add(new Product(null, "Whole Wheat Bread (400g)", 50.0, 150, "Freshly baked 100% whole wheat bread.", "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&q=80", "Grocery", null));
            products.add(new Product(null, "Almonds (500g)", 450.0, 200, "Premium quality roasted almonds.", "https://images.unsplash.com/photo-1508061253366-f7da158b6d46?auto=format&fit=crop&q=80", "Grocery", null));
            products.add(new Product(null, "Basmati Rice (5 kg)", 850.0, 100, "Long grain aromatic premium basmati rice.", "https://images.unsplash.com/photo-1586201375761-83865001e31c?auto=format&fit=crop&q=80", "Grocery", null));
            products.add(new Product(null, "Cold Pressed Olive Oil (1L)", 1200.0, 80, "Extra virgin olive oil for healthy cooking.", "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&q=80", "Grocery", null));

            // BEAUTY
            products.add(new Product(null, "Vitamin C Face Serum", 699.0, 150, "Brightens skin and reduces dark spots.", "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&q=80", "Beauty", null));
            products.add(new Product(null, "Matte Lipstick Set", 1299.0, 100, "Set of 5 long-lasting matte lipsticks.", "https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&q=80", "Beauty", null));
            products.add(new Product(null, "Hydrating Moisturizer", 450.0, 200, "24-hour hydration for dry and sensitive skin.", "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?auto=format&fit=crop&q=80", "Beauty", null));
            products.add(new Product(null, "Tea Tree Face Wash", 299.0, 250, "Deep cleansing face wash for acne-prone skin.", "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?auto=format&fit=crop&q=80", "Beauty", null));
            products.add(new Product(null, "Hair Repair Serum", 599.0, 120, "Argan oil serum for frizz-free shiny hair.", "https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?auto=format&fit=crop&q=80", "Beauty", null));

            // HOME & KITCHEN
            products.add(new Product(null, "Non-Stick Cookware Set (3 Pcs)", 1499.0, 80, "Frying pan, Tawa, and Kadai with glass lid.", "https://images.unsplash.com/photo-1584990347449-a6efa1a53f09?auto=format&fit=crop&q=80", "Home & Kitchen", null));
            products.add(new Product(null, "Cotton Bedsheet with 2 Pillow Covers", 899.0, 150, "100% cotton double bedsheet with floral print.", "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?auto=format&fit=crop&q=80", "Home & Kitchen", null));
            products.add(new Product(null, "LED Desk Lamp", 799.0, 200, "Adjustable desk lamp with 3 brightness levels.", "https://images.unsplash.com/photo-1534073828943-f801091bb18c?auto=format&fit=crop&q=80", "Home & Kitchen", null));
            products.add(new Product(null, "Glass Water Bottles (Set of 4)", 599.0, 100, "1-liter leak-proof glass bottles.", "https://images.unsplash.com/photo-1602143407151-7111542de6e8?auto=format&fit=crop&q=80", "Home & Kitchen", null));
            products.add(new Product(null, "Electric Kettle (1.5L)", 699.0, 120, "Fast boiling stainless steel electric kettle.", "https://images.unsplash.com/photo-1594246830740-42fbc9e73fec?auto=format&fit=crop&q=80", "Home & Kitchen", null));

            // MOBILES
            products.add(new Product(null, "Samsung Galaxy S23 Ultra", 124999.0, 20, "200MP camera, Snapdragon 8 Gen 2, S-Pen.", "https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?auto=format&fit=crop&q=80", "Mobiles", null));
            products.add(new Product(null, "Apple iPhone 14 Pro", 119900.0, 25, "Dynamic Island, 48MP main camera, A16 Bionic.", "https://images.unsplash.com/photo-1678652197831-2d180705cd2c?auto=format&fit=crop&q=80", "Mobiles", null));
            products.add(new Product(null, "Google Pixel 7a", 43999.0, 40, "Advanced Pixel camera, Tensor G2 chip.", "https://images.unsplash.com/photo-1598327105666-5b89351cb315?auto=format&fit=crop&q=80", "Mobiles", null));
            products.add(new Product(null, "OnePlus 11 5G", 56999.0, 50, "Snapdragon 8 Gen 2, 100W SUPERVOOC charging.", "https://images.unsplash.com/photo-1605236453806-6ff368528711?auto=format&fit=crop&q=80", "Mobiles", null));
            products.add(new Product(null, "Xiaomi Redmi Note 12 Pro", 24999.0, 80, "120Hz AMOLED display, 50MP Sony IMX766.", "https://images.unsplash.com/photo-1598327105666-5b89351cb315?auto=format&fit=crop&q=80", "Mobiles", null));

            // ACCESSORIES
            products.add(new Product(null, "Fast Charging Power Bank 20000mAh", 1999.0, 100, "20W fast charging with dual USB output.", "https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5?auto=format&fit=crop&q=80", "Accessories", null));
            products.add(new Product(null, "Wireless Charging Pad", 999.0, 150, "15W Qi-certified wireless charger.", "https://images.unsplash.com/photo-1586816879360-004f5b0c51e3?auto=format&fit=crop&q=80", "Accessories", null));
            products.add(new Product(null, "Braided Type-C Cable (2m)", 399.0, 200, "Durable nylon braided fast charging cable.", "https://images.unsplash.com/photo-1518774983637-233bb97ac34e?auto=format&fit=crop&q=80", "Accessories", null));
            products.add(new Product(null, "Laptop Backpack with USB Port", 1299.0, 120, "Water-resistant 15.6 inch laptop bag.", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&q=80", "Accessories", null));
            products.add(new Product(null, "Adjustable Laptop Stand", 899.0, 90, "Aluminum ergonomic foldable stand.", "https://images.unsplash.com/photo-1600180758890-6b94519a8ba6?auto=format&fit=crop&q=80", "Accessories", null));

            // BOOKS
            products.add(new Product(null, "Atomic Habits by James Clear", 450.0, 300, "An easy and proven way to build good habits and break bad ones.", "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?auto=format&fit=crop&q=80", "Books", null));
            products.add(new Product(null, "The Psychology of Money", 350.0, 250, "Timeless lessons on wealth, greed, and happiness.", "https://images.unsplash.com/photo-1554774853-aae0a22c8aa4?auto=format&fit=crop&q=80", "Books", null));
            products.add(new Product(null, "Deep Work by Cal Newport", 399.0, 150, "Rules for focused success in a distracted world.", "https://images.unsplash.com/photo-1544947950-fa07a98d237f?auto=format&fit=crop&q=80", "Books", null));
            products.add(new Product(null, "Rich Dad Poor Dad", 299.0, 400, "What the rich teach their kids about money.", "https://images.unsplash.com/photo-1600431521340-491dea2805e3?auto=format&fit=crop&q=80", "Books", null));
            products.add(new Product(null, "The Alchemist", 250.0, 200, "A fable about following your dream.", "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?auto=format&fit=crop&q=80", "Books", null));

            // SPORTS
            products.add(new Product(null, "Yoga Mat with Strap (6mm)", 599.0, 150, "Anti-slip exercise mat for yoga and fitness.", "https://images.unsplash.com/photo-1601122650075-802c01d4a0a4?auto=format&fit=crop&q=80", "Sports", null));
            products.add(new Product(null, "Adjustable Dumbbell Set (10kg)", 1499.0, 80, "Cast iron dumbbell set for home workouts.", "https://images.unsplash.com/photo-1586401700684-257a315f6ad2?auto=format&fit=crop&q=80", "Sports", null));
            products.add(new Product(null, "Skipping Rope with Counter", 299.0, 200, "Tangle-free jumping rope for cardio.", "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&q=80", "Sports", null));
            products.add(new Product(null, "Badminton Racket Set", 899.0, 100, "Lightweight carbon fiber rackets with 3 shuttlecocks.", "https://images.unsplash.com/photo-1613587848247-49f31eefcce4?auto=format&fit=crop&q=80", "Sports", null));
            products.add(new Product(null, "Football Size 5", 499.0, 120, "Durable PU football for outdoor play.", "https://images.unsplash.com/photo-1614632537190-23e4146777db?auto=format&fit=crop&q=80", "Sports", null));

            // TOYS
            products.add(new Product(null, "LEGO Classic Creative Bricks", 1299.0, 90, "790-piece building brick set for endless creativity.", "https://images.unsplash.com/photo-1585366119957-e9730b6d0f60?auto=format&fit=crop&q=80", "Toys", null));
            products.add(new Product(null, "Remote Control Car", 899.0, 100, "1:18 scale high-speed off-road RC car.", "https://images.unsplash.com/photo-1594787318286-3d835c1d207f?auto=format&fit=crop&q=80", "Toys", null));
            products.add(new Product(null, "Board Game - Monopoly", 699.0, 150, "The classic fast-dealing property trading game.", "https://images.unsplash.com/photo-1611891487122-207579d67d98?auto=format&fit=crop&q=80", "Toys", null));
            products.add(new Product(null, "Soft Teddy Bear (1 Meter)", 999.0, 80, "Giant premium plush soft toy.", "https://images.unsplash.com/photo-1559441551-7f98e0bbbf17?auto=format&fit=crop&q=80", "Toys", null));
            products.add(new Product(null, "Educational Building Blocks", 499.0, 200, "Colorful interlocking learning blocks for toddlers.", "https://images.unsplash.com/photo-1566576912321-d58ddd7a6088?auto=format&fit=crop&q=80", "Toys", null));

            productRepository.saveAll(products);
            
            System.out.println("50+ clickNbuy sample products successfully seeded!");
        }
    }
}
