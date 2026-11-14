package Midterm;

public class Task1 {
    public static void main(String[] args) {
        // 테스트 값
        int attend = 85, report = 75;
        boolean cheating = false;
        int age = 30, salary = 6000;      // 연봉 단위는 만원 (6000 = 6천만원)
        boolean debt = true;
        int licenseYears = 2;
        boolean drunk = false;
        boolean registered = true, authSuccess = true, exemployee = false;
        int purchase = 2500000, count = 25, member = 3;
        boolean blacklist = false;

        // 1) 온라인 시험 응시 가능 여부
        boolean q1 = attend >= 80 && report >= 70 && !cheating;

        // 2) 나이 25~39세, 연봉 5천만원 이상, 빚 있음
        boolean q2 = age >= 25 && age < 40 && salary >= 5000 && debt;

        // 3) 차량 렌트 가능 여부
        boolean q3 = age >= 21 && licenseYears >= 1 && !drunk;

        // 4) 보안 시스템 출입 허가
        boolean q4 = registered && authSuccess && !exemployee;

        // 5) VIP 고객
        boolean q5 = ((purchase >= 2000000 && count >= 20) || member >= 5) && !blacklist;

        System.out.println("문제 1: " + q1);
        System.out.println("문제 2: " + q2);
        System.out.println("문제 3: " + q3);
        System.out.println("문제 4: " + q4);
        System.out.println("문제 5: " + q5);
    }
}