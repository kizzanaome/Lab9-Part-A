package jms;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class CalculatorMessageListener {
    private int total =0;

    @JmsListener(destination="calculatorQueue")
    public  void  receiveMessage(String message){
        ObjectMapper mapper = new ObjectMapper();
        try {
            CalculatorCommand command = mapper.readValue(message, CalculatorCommand.class);
            switch (command.getOperator()) {
                case "+":
                    total += command.getValue();
                    break;
                case "-":
                    total -= command.getValue();
                    break;
                case "*":
                    total *= command.getValue();
                    break;
                default:
                    System.out.println("Unknown operator: " + command.getOperator());
                    return;
            }
            System.out.println("Receiver porcessed: " + command.getOperator() + " " + command.getValue() +
                    " → Total = " + total);

        }catch (Exception e){
            System.err.println("Error converting message: " + e.getMessage());
            e.printStackTrace();
        }

    }



}
