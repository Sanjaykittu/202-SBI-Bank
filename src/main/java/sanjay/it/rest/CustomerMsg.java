package sanjay.it.rest;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import sanjay.it.dao.customer;

@RestController
public class CustomerMsg {
	@GetMapping("/cus")
	public ResponseEntity<customer> getMsg(){
		customer c1 = new customer(101, "sanjay", "abc@gmail.com");
		return  new ResponseEntity<>(c1,HttpStatus.OK);
	}
		@GetMapping("/customers")
		public ResponseEntity<List<customer>>getCustomer(){
			customer c4= new customer(101, "sanjay", "abc@gmail.com");
			customer c2= new customer(102, "Sanjay", "abe@gmail.com");
			customer c3= new customer(103, "sAnjay", "abd@gmail.com");
			List <customer> customerList= Arrays.asList(c4,c2,c3);
			 return   new ResponseEntity<>(customerList,HttpStatus.OK);
		
	}
	
	
}
