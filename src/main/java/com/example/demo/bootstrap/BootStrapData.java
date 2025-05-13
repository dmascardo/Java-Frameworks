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
    private final InhousePartRepository inhousePartRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository=inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
//        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
//        for(OutsourcedPart part:outsourcedParts){
//            System.out.println(part.getName()+" "+part.getCompanyName());
//        }
        if (productRepository.count() == 0) {
            // I add a sample of my favorite car products
            Product aston = new Product(1, "Aston Martin", 1125200.00, 10);
            Product corvette = new Product(2, "Corvette", 180000.00, 10);
            Product beetle = new Product(3, "Volkswagen Beetle", 25995.00, 10);
            Product porsche = new Product(4, "Porsche", 243295.00, 10);
            Product cooper = new Product(5, "Mini Cooper", 39545.00, 10);


            productRepository.save(aston);
            productRepository.save(corvette);
            productRepository.save(beetle);
            productRepository.save(porsche);
            productRepository.save(cooper);
        }

        if (partRepository.count() == 0) {


            //adds sample car Parts to the db
            InhousePart radiator = new InhousePart();
            radiator.setId(1);
            radiator.setName("Radiator");
            radiator.setPrice(700.00);
            radiator.setInv(30);
            radiator.setMax_inv(50);
            radiator.setMin_inv(1);


            InhousePart transmission = new InhousePart();
            transmission.setId(2);
            transmission.setName("Transmission");
            transmission.setPrice(5454.00);
            transmission.setInv(30);
            transmission.setMax_inv(50);
            transmission.setMin_inv(1);

            InhousePart alternator = new InhousePart();
            alternator.setId(3);
            alternator.setName("Alternator");
            alternator.setPrice(879.00);
            alternator.setInv(30);
            alternator.setMax_inv(50);
            alternator.setMin_inv(1);


            InhousePart tread = new InhousePart();
            tread.setId(4);
            tread.setName("Tread");
            tread.setPrice(300.00);
            tread.setInv(30);
            tread.setMax_inv(50);
            tread.setMin_inv(1);



            InhousePart steering = new InhousePart();
            steering.setId(5);
            steering.setName("Steering");
            steering.setPrice(599.95);
            steering.setInv(30);
            steering.setMax_inv(50);
            steering.setMin_inv(1);

            inhousePartRepository.save(radiator);
            inhousePartRepository.save(transmission);
            inhousePartRepository.save(alternator);
            inhousePartRepository.save(tread);
            inhousePartRepository.save(steering);
        }
        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
