// public class DEC23 {
// Topics: Spring framework, MCV Architecture, 
// }

/*
// 23 DEC :

Spring frameworks

package com.hcl.spring_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
a Ask Al Extract Surround #
@SpringBootApplication
public class SpringDemoApplication {

@Bean
public static void main(String[] args) {
SpringApplication.run(SpringDemoApplication.class, args);

..

}

@RestController
@RequestMapping
public class ProductController {

private List<Product> products = new ArrayList<>(); 2 usages

//Create the data
@PostMapping
public Product addProduct(@RequestBody Product product){
products.add(product);
return product;

@GetMapping
public List<Product> getAllProducts(){
return products;

*/

/*
product controller
package com.hcl.spring_demo.controller;



import com.hcl.spring_demo.model.Product;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;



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

  //r get//method
  @GetMapping
    public List<Product> getAllProducts(){
      return products;
  }


}
product model
package com.hcl.spring_demo.model;

public class Product {

    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(){

    }
    public Product(int id, String name, double price, int quantity) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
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
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


}


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Productcontroller {

    @GetMapping("/products")
    public String getProducts() {

        return "Welcome to  prudhvi shopping mall";

    }
}
*/