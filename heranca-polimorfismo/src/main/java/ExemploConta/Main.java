package ExemploConta;

public class Main {


        public static void main(String[] args) {

            Conta acc = new Conta(1001, "Alex", 0.0);
            ContaEmpresarial bacc = new ContaEmpresarial(1002, "Maria", 0.0, 500.0);

            // UPCASTING

            Conta acc1 = bacc;
            Conta acc2 = new ContaEmpresarial(1003, "Bob", 0.0, 200.0);
            Conta acc3 = new ContaPoupanca(1004, "Anna", 0.0, 0.01);

            // DOWNCASTING

            ContaEmpresarial acc4 = (ContaEmpresarial) acc2;
            acc4.loan(100.0);

            // BusinessAccount acc5 = (BusinessAccount)acc3;
            if (acc3 instanceof ContaEmpresarial) {
                ContaEmpresarial acc5 = (ContaEmpresarial) acc3;
                acc5.loan(200.0);
                System.out.println("Loan!");
            }

            if (acc3 instanceof ContaPoupanca) {
                ContaPoupanca acc5 = (ContaPoupanca) acc3;
                acc5.updateBalance();
                System.out.println("Update!");
            }
        }
    }

