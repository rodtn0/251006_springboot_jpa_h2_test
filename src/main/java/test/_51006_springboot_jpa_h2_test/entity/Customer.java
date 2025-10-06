package test._51006_springboot_jpa_h2_test.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Customer {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String name;
   @Column(length = 1024)
   private String address;
   private String primaryContact;
}
