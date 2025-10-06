package test._51006_springboot_jpa_h2_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

   /** 스프링부트 + JPA + H2 데이터베이스
    * https://youtu.be/WZDth-5KP5M?si=WI4_eV3RRlOuqVZs  */
   public static void main(String[] args) {
      SpringApplication.run(Application.class, args);
   }
}
