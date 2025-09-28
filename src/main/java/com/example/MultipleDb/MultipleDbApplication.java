package com.example.MultipleDb;

import com.example.MultipleDb.mysql.entity.User;
import com.example.MultipleDb.mysql.repository.UserRepo;
import com.example.MultipleDb.postgres.entity.Product;
import com.example.MultipleDb.postgres.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MultipleDbApplication implements CommandLineRunner {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private ProductRepo productRepo;


	public static void main(String[] args) {
		SpringApplication.run(MultipleDbApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		User admin = User.builder()
				.email("ruchita@gmail.com")
				.userName("Ruchita")
				.password("Telecom@2020")
				.build();

		User save = userRepo.save(admin);
		System.out.println("User is created : "+ save.getId());


		Product product= Product.builder()
				.productName("Board")
				.productCity("pune")
				.build();

		Product save1 = productRepo.save(product);
		System.out.println("Product details : "+save1.getId());

	}
}
