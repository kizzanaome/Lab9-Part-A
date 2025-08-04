package jms;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.core.JmsTemplate;

@SpringBootApplication
public class Lab9JmsCalculatorSenderApplication implements CommandLineRunner {

	@Autowired
	private JmsTemplate jmsTemplate;

	public static void main(String[] args) {
		SpringApplication.run(Lab9JmsCalculatorSenderApplication.class, args);
	}

	@Override
	public  void  run(String... args) throws  Exception{
		sendCommand(new CalculatorCommand("+", 7));

	}

	private void sendCommand(CalculatorCommand command) throws  Exception{
		ObjectMapper mapper = new ObjectMapper();
		String jsonMessage = mapper.writeValueAsString(command);
		System.out.println("Sender is sending command: " + command.getOperator() + " " + command.getValue());
		jmsTemplate.convertAndSend("calculatorQueue", jsonMessage);
	}


}
