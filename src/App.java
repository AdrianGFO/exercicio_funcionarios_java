import Entities.*;
import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> trabalhadores = new ArrayList<Employee>();

        System.out.print("Quantos usuarios pretende cadastrar: ");
        int aux1 = sc.nextInt();

        for(int i = 0; i < aux1; i++){
            System.out.print("Outsourced (y/n)?");

            char c = sc.next().toLowerCase().charAt(0);

            
                System.out.print("Name: ");
                String nome = sc.next();
                System.out.print("Hours: ");
                Integer horas = sc.nextInt();
                System.out.print("Value per hour: ");
                Double valorPorHora = sc.nextDouble();
                
                if (c == 'y') {
                System.out.print("Adittional Charge: ");
                Double aditionalCharge = sc.nextDouble();

                Employee emp = new OutsourcedEmployee(nome, horas, valorPorHora, aditionalCharge);

                trabalhadores.add(emp);

            } else {
                Employee emp = new Employee(nome, horas, valorPorHora);
                trabalhadores.add(emp);
            }
        }

        System.out.println("\n\nPAYMENTS:");

for (Employee emp : trabalhadores) {
    System.out.printf(
        "%s - $ %.2f%n",
        emp.getName(),
        emp.payment()
    );
}


    }
}



