package ExemploConta;

public class ContaEmpresarial extends ExemploConta.Conta{

    private Double loanLimit;

    public ContaEmpresarial() {
        super();

    }

    public ContaEmpresarial(Integer number, String holder, Double balance, Double loanLimit) {
        super(number, holder, balance);
        this.loanLimit = loanLimit;
    }

    public ContaEmpresarial(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loan(double amount) {
        if (amount <= loanLimit) {
            balance += amount - 10.0;
        }
    }
}
