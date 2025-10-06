package test._51006_springboot_jpa_h2_test;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test._51006_springboot_jpa_h2_test.dao.CustomerRepository;
import test._51006_springboot_jpa_h2_test.entity.Customer;

import java.util.List;

@RestController
public class CustomerController {

   private CustomerRepository repository;

   public CustomerController(CustomerRepository repository) {
      super();
      this.repository = repository;
   }

   // 삽입
   @PutMapping("/customer")
   public Customer putCustomer(Customer customer) {
      return repository.save(customer);
   }

   // 수정
   @PostMapping("/customer")
   public Customer postCustomer(Customer customer) {
      return repository.save(customer);
   }

   // 삭제
   @DeleteMapping("/customer")
   public void deleteCustomer(int id) {
      repository.deleteById(id);
   }

   // 조회(id)
   @GetMapping("/customer")
   public Customer getCustomer(int id) {
      return repository.findById(id).orElseThrow();
   }

   // 조회(이름)
   @GetMapping("/customer/name")
   public List<Customer> getCustomer(String name) {
      return repository.findByName(name);
   }

   // 조회(일부이름)
   @GetMapping("/customer/search")
   public List<Customer> searchCustomer(String name) {
      return repository.findByNameLike("%" + name + "%");
   }

   // 전체목록 조회
   @GetMapping("/customer/list")
   public List<Customer> getCustomerList() {
      return (List<Customer>) repository.findAll();
   }
}
