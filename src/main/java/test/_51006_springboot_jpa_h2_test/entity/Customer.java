package test._51006_springboot_jpa_h2_test.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Customer {
   @Id
   private int id;
   private String name;
   private String address;
}
