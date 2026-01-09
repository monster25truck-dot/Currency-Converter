package PrinceOtto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What currency are you trying to convert American Dollars into? (Yen, Euros, Rupees, or Pesos)");
        String currency = scanner.next().toLowerCase();

        System.out.println("How much American Dollars are you trying to convert?");
        double americanMoney = scanner.nextInt();

        double yenRate = 156.02;
        double euroRate = .85;
        double rupeeRate = 89.83;
        double pesosRate = 17.94;

        double result = 0;
        switch(currency) {
                case "yen":
                    result = americanMoney * yenRate;
                    System.out.println("You converted " + americanMoney + " American Dollars into " + result + " Yen.");
                    break;

                case "pesos":
                    result = americanMoney * pesosRate;
                    System.out.println("You converted " + americanMoney + " American Dollars into " + result + " Pesos.");
                    break;

                case "rupees":
                    result = americanMoney * rupeeRate;
                    System.out.println("You converted " + americanMoney + " American Dollars into " + result + " Rupees.");
                    break;

                case "euro":
                    result = americanMoney * euroRate;
                    System.out.println("You converted " + americanMoney + " American Dollars into " + result + " Euros.");
                    break;

            default:
                System.out.println("Please input a valid currency.");
        }
    }
}

