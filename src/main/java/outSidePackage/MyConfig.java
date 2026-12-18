package outSidePackage;

import com.example.annotations_practical.services.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {


    @Bean
    public ProductService productService(){
        return new ProductService();
    }

}
