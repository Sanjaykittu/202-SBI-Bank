package sanjay.it.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MsgRestController {
	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String msg = "Welcome to Rest Api this is my first appliation";
		return msg;
	}
	
	

}
