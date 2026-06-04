package Salario;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;
import java.util.Date;

public class Programa {

    static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner entrada = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Digite o nome do departamento: ");
        String nomeDepartamento = entrada.nextLine();

        System.out.println("Digite os dados do trabalhador: ");
        System.out.print("Nome: ");
        String nomeTrabalhador = entrada.nextLine();

        System.out.print("Nível: ");
        String nivelTrabalhador = entrada.nextLine();

        System.out.print("Salário base: ");
        double salarioBase = entrada.nextDouble();

        Trabalhador trabalhador = new Trabalhador(
                nomeTrabalhador,
                NivelTrabalhador.valueOf(nivelTrabalhador),
                salarioBase,
                new Departamento(nomeDepartamento)
        );

        System.out.print("Quantos contratos este trabalhador possui? ");
        int n = entrada.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("Digite os dados do contrato #" + i + ":");

            System.out.print("Data (DD/MM/AAAA): ");
            Date dataContrato = sdf.parse(entrada.next());

            System.out.print("Valor por hora: ");
            double valorPorHora = entrada.nextDouble();

            System.out.print("Duração (horas): ");
            int horas = entrada.nextInt();

            ContratoHora contrato = new ContratoHora(dataContrato, valorPorHora, horas);

            trabalhador.adicionarContrato(contrato);
        }

        System.out.println();
        System.out.print("Digite o mês e ano para calcular a renda (MM/AAAA): ");
        String mesEAno = entrada.next();

        int mes = Integer.parseInt(mesEAno.substring(0, 2));
        int ano = Integer.parseInt(mesEAno.substring(3));

        System.out.println("Nome: " + trabalhador.getNome());
        System.out.println("Departamento: " + trabalhador.getDepartamento().getNome());
        System.out.println("Renda para " + mesEAno + ": "
                + String.format("%.2f", trabalhador.renda(ano, mes)));

        entrada.close();
    }
}