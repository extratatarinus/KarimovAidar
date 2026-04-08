public class Address {
    private String firstLine;
    private String secondLine;
    private Integer pinCode;

    public Address(String firstLine, String secondLine, Integer pinCode) {
        this.firstLine = firstLine;
        this.secondLine = secondLine;
        this.pinCode = pinCode;
    }

    public Address(Address other) {
        this.firstLine = other.firstLine;
        this.secondLine = other.secondLine;
        this.pinCode = other.pinCode;
    }

    public String getFirstLine() {
        return firstLine;
    }
    public void setFirstLine(String firstLine) {
        this.firstLine = firstLine;
    }
    public String getSecondLine() {
        return secondLine;
    }
    public void setSecondLine(String secondLine) {
        this.secondLine = secondLine;
    }
    public Integer getPinCode() {
        return pinCode;
    }
    public void setPinCode(Integer pinCode) {
        this.pinCode = pinCode;
    }

}