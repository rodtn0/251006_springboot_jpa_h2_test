package test._51006_springboot_jpa_h2_test.dao;

import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import test._51006_springboot_jpa_h2_test.entity.Customer;

import java.util.List;

public interface CustomerRepository extends CrudRepository<Customer,Integer> {

   List<Customer> findByName(String name);
   List<Customer> findByNameLike(String name);
   List<Customer> findByNameLikeOrderByAddressDesc(String name);
   List<Customer> findByNameOrAddress(String name, String address);

   // jpql
   @Query("from Customer where name = ?1 and primaryContact = ?2")
   List<Customer> findVipList(String value1, String value2);

   // nativeSQL
   @Query(value = "select * from customer where name = ?1 and primary_contact = ?2", nativeQuery = true)
   List<Customer> findVipList2(String value1, String value2);
}
