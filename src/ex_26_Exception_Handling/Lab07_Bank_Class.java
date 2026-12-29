package ex_26_Exception_Handling;

public class Lab07_Bank_Class {

    private String currency;
    private Integer amount;

    //getter and setter methods
    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    //parameterized constructor
    public Lab07_Bank_Class(String currency, Integer amount) {
        this.currency = currency;
        this.amount = amount;
    }

    public Integer add(Lab07_Bank_Class bankName) {
        if (bankName.currency.equals("INR"))
            return bankName.amount + this.amount; // here, bankName.amount=ICICI -------  this.amount=SBI
        else {
            try {
                throw new CurrencyMisMatchCustomException("Currency MisMatch!");
            } catch (CurrencyMisMatchCustomException e) {
                System.out.println(e.getMessage());
            }
        }
        return 0;
    }

    class CurrencyMisMatchCustomException extends Exception{
        CurrencyMisMatchCustomException(String msg){
            super(msg);
        }
    }

}










