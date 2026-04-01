package org.example;
import service.convertService;
import java.util.ArrayList;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        convertService service = new convertService();
        ArrayList<String> inputList = new ArrayList<>();

        System.out.println("Nhập các chuỗi (gõ 'exit' để kết thúc):");

        while (true) {
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            inputList.add(input);
        }
        service.process(inputList);
        service.displayResult();
        sc.close();
    }
}