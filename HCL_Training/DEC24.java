// public class DEC24 {
    
// }
/*
24 DEC:
Topic: JDBC vs Hibernate (orm framework).

package com.hcl.spring_demo.controller;



import com.hcl.spring_demo.model.Product;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// CRUD

@RestController
@RequestMapping("/products")
public class ProductController {

  private List<Product> products =  new ArrayList<>();

  //Create the data
  @PostMapping
    public Product addProduct(@RequestBody Product product){
      products.add(product);
      return product;
  }

  //r get//method Read all
  @GetMapping
    public List<Product> getAllProducts(){
      return products;
  }

  //read by ID

  @GetMapping("/{id}")
  public Product getProductById(@PathVariable int id){

    for(Product product : products){
         if(product.getId() == id){
           return product;
         }
    }
    return null;
  }

  //Update
  @PutMapping("/{id}")
  public Product updateProduc(
          @PathVariable int id,
          @RequestBody Product updateProduct

  ){

    for(Product product : products){
      if(product.getId() == id){

        product.setName(updateProduct.getName());
        product.setPrice(updateProduct.getPrice());
        product.setQuantity(updateProduct.getQuantity());
        return product;
      }
    }

   return null;
  }

  @DeleteMapping("/{id}")
  public String deleteProductById(@PathVariable int id){

    for(Product product : products){

      if(product.getId() == id){
        products.remove(product);
        return "Product deleted successfully";
      }

    }

    return "Product not found";
  }


}


<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa</artifactId>
			<version>4.2.0</version>
		</dependency>

		<dependency>
			<groupId>com.mysql</groupId>
			<artifactId>mysql-connector-j</artifactId>
			<scope>runtime</scope>
		</dependency>

        spring.datasource.url = jdbc:mysql://localhost:3306/items
        spring.datasource.username=root
        spring.datasource.password=toor
        
        spring.jpa.hibernate.ddl-auto=update;
        spring.jpa.show-sql = true
        spring.jpa.properties.hibernate.format_sql = true
        
        
        package com.hcl.spring_demo.model;
        
        
        import jakarta.persistence.*;
        
        @Entity
        @Table(name = "items")
        public class Product {
            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            
            private int id;
        
            private String name;
        
            private int Qty;
            private double price;
            public Product() {
            }
        
            public Product(int id, String name, int Qty, double price) {
                this.id = id;
                this.name = name;
                this.Qty = Qty;
                this.price = price;
            }
            public int getId() {
                return id;
            }
            public void setId(int id) {
                this.id = id;
            }
        
            public String getName() {
                return name;
            }
            public void setName(String name) {
                this.name = name;
            }
            public int getQty() {
                return Qty;
        
            }
        
            public void setQty(int Qty) {
                this.Qty = Qty;
            }
            public double getPrice() {
                return price;
        
            }
            public void setPrice(double price) {
                this.price = price;
            }
        
        }
*/