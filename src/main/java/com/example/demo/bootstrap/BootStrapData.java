package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;


    public BootStrapData(PartRepository partRepository, ProductRepository productRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if(partRepository.count() == 0) {

            OutsourcedPart op1 = new OutsourcedPart();
            op1.setCompanyName("Dragon Glass Works");
            op1.setName("Empty Glass Bottle");
            op1.setInv(50);
            op1.setPrice(20.0);
            op1.setId(105);
            op1.setMinInv(5);
            op1.setMaxInv(100);
            partRepository.save(op1);

            OutsourcedPart op2 = new OutsourcedPart();
            op2.setCompanyName("Herbs by Herb");
            op2.setName("Calendula");
            op2.setInv(50);
            op2.setPrice(5.0);
            op2.setId(200);
            op2.setMinInv(5);
            op2.setMaxInv(100);
            partRepository.save(op2);

            OutsourcedPart op3 = new OutsourcedPart();
            op3.setCompanyName("Herbs by Herb");
            op3.setName("Fireblossom");
            op3.setInv(50);
            op3.setPrice(7.0);
            op3.setId(225);
            op3.setMinInv(5);
            op3.setMaxInv(100);
            partRepository.save(op3);

            InhousePart ih1 = new InhousePart();
            ih1.setName("Snowberries");
            ih1.setInv(50);
            ih1.setPrice(3.0);
            ih1.setId(55);
            ih1.setMinInv(5);
            ih1.setMaxInv(100);
            partRepository.save(ih1);

            InhousePart ih2 = new InhousePart();
            ih2.setName("Poison Thistle");
            ih2.setInv(50);
            ih2.setPrice(3.0);
            ih2.setId(70);
            ih2.setMinInv(5);
            ih2.setMaxInv(100);
            partRepository.save(ih2);
        }

        if(productRepository.count() == 0) {
            Product healthPotion = new Product("Healing Potion", 100.0, 10);
            Product fireResPotion = new Product("Fire Resistance Potion", 130.0, 10);
            Product iceResPotion = new Product("Ice Resistance Potion", 150.0, 10);
            Product poisonResPotion = new Product("Poison Resistance Potion", 120.0, 10);
            Product luckPotion = new Product("Luck Potion", 200.0, 10);
            productRepository.save(healthPotion);
            productRepository.save(fireResPotion);
            productRepository.save(iceResPotion);
            productRepository.save(poisonResPotion);
            productRepository.save(luckPotion);
        }


        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
