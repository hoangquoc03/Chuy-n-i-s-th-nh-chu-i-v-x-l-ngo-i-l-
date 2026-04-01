package service;

import java.util.ArrayList;

public class convertService {

    private ArrayList<Integer> validNumbers = new ArrayList<>();
    private int invalidCount = 0;

    // Xử lý danh sách chuỗi
    public void process(ArrayList<String> inputList) {

        for (String str : inputList) {
            try {
                int number = Integer.parseInt(str);
                validNumbers.add(number);
            } catch (NumberFormatException e) {
                invalidCount++;
                System.out.println("Không hợp lệ: " + str);
            }
        }
    }

    // Hiển thị kết quả
    public void displayResult() {
        System.out.println("\n===== KẾT QUẢ =====");
        System.out.println("Số chuỗi hợp lệ: " + validNumbers.size());
        System.out.println("Số chuỗi không hợp lệ: " + invalidCount);
        System.out.println("Danh sách số hợp lệ: " + validNumbers);
    }
}