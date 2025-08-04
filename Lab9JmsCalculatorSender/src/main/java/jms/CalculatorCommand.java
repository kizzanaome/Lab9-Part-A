package jms;

import java.io.Serializable;

public class CalculatorCommand  implements Serializable {
    private  String operator;
    private  int value;

    public CalculatorCommand() {}

    public CalculatorCommand(String operator, int value) {
        this.operator = operator;
        this.value = value;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
