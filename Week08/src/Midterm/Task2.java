package Midterm;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int age, fee;

        System.out.println("**** 시내 버스 요금 계산 ****");
        System.out.print("\t\t나이 : ");
        age = keyboard.nextInt();

        // 조건 연산자만 사용
        fee = (age < 7) ? 0
                : (age <= 18) ? 1000
                : (age <= 64) ? 1500
                : 0;

        String group = (age < 7) ? "어린이"
                : (age <= 18) ? "청소년"
                : (age <= 64) ? "성인"
                : "경로 우대";

        System.out.println("\t\t구분 : " + group);
        System.out.printf("\t\t요금 : %,d원\n", fee);
    }
}