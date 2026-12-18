package application;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Date;
import model.entities.Contract;
import model.entities.Installment;

public class Exercice1 {
    public static void main(String[] args) {
        /* Enunciado: */
        /*
         * Uma empresa deseja automatizar o processamento de seus contratos. O
         * processamento de um contrato consiste em gerar as parce-
         * las a serem pagas para aquele contrato, com base no número de meses desejado.
         * A empresa utiliza um SERVIÇO DE PAGAMENTO online para realizar o pagamento
         * das parcelas. Os serviços de pagamento online ti-
         * picamente combram um juro mensal, bem como uma taxa por pagamento. Por
         * enquanto, o serviço contratado pela empresa é o do
         * PayPal, que aplica JUROS SIMPLES de 1% a cada parcela, mais uma TAXA de
         * pagamento de 2%.
         * Fazer um programa para ler os dados de um contrato (número do contrato, data
         * do contrato e o valor total do contrato). Em se-
         * guida, o programa deve ler o número de meses para parcelamento do contrato, e
         * daí gerar os registros de parcelas a serem
         * pagas (data e valor), sendo a primeira parcela a ser paga um mês após a data
         * do contrato, a segunda parcela dois meses após
         * o contrato e assim por diante. Mostrar os dados das parcelas na tela.
         * Veja exemplo na próxima página.
         */
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.println("Entre os dados do contrato:");
        try {
            System.out.print("Numero: ");
            int idContrato = sc.nextInt();
            sc.nextLine();
            System.out.print("Data (dd/MM/yyyy): ");
            String date = sc.nextLine();
            Date dayOne = String.format(date, "dd/MM/yyyy");
            System.out.print("Valor do contrato: ");
            double contractValue = sc.nextDouble();
            System.out.print("Entre com o numero de parcelas: ");
            int installment = sc.nextInt();

            Installment installments = new Installment(dayOne, contractValue);
            Contract contract = new Contract(idContrato, dayOne, contractValue, installments);
        } catch (InputMismatchException e) {
            System.out.print("Erro: " + e.getMessage());
        }

        sc.close();
    }
}
