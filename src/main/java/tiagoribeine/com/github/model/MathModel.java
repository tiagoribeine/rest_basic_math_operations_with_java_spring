package tiagoribeine.com.github.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class MathModel {
    private String Operation;
    private Double numberOne;
    private Double numberTwo;
    private String timestamp;
    private Double result;

    public MathModel() {
        this.timestamp = LocalDateTime.now().toString();
    }

    public String getOperation() {
        return Operation;
    }

    public void setOperation(String operation) {
        Operation = operation;
    }

    public Double getNumberOne() {
        return numberOne;
    }

    public void setNumberOne(Double numberOne) {
        this.numberOne = numberOne;
    }

    public Double getNumberTwo() {
        return numberTwo;
    }

    public void setNumberTwo(Double numberTwo) {
        this.numberTwo = numberTwo;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MathModel mathModel)) return false;
        return Objects.equals(getOperation(), mathModel.getOperation()) && Objects.equals(getNumberOne(), mathModel.getNumberOne()) && Objects.equals(getNumberTwo(), mathModel.getNumberTwo()) && Objects.equals(getTimestamp(), mathModel.getTimestamp()) && Objects.equals(getResult(), mathModel.getResult());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getOperation(), getNumberOne(), getNumberTwo(), getTimestamp(), getResult());
    }
}

