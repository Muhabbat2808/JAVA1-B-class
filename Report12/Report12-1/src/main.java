import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] class1 = {{"0501003", "홍길동"}, {"0501007", "최순실"}, {"0501013", "박주영"},
                {"0501024", "박찬호"}, {"0501026", "이순신"}};
        String[][] class2 = {{"0502003", "김철수"}, {"0502007", "이영희"}, {"0502013", "강감찬"},
                {"0502024", "유관순"}, {"0502026", "안중근"}};

        String[][][] grade = {class1, class2};
        String[] subject = {"국어", "영어", "수학"};

        int[][][] score = new int[2][5][3];
        int[][][] result = new int[2][5][3];   // 0: 총점, 1: 학급 등수, 2: 학년 등수
        float[][] avg = new float[2][5];

        // 1. 성적 입력
        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length; j++) {
                for (int k = 0; k < subject.length; k++) {
                    System.out.print("[" + (i + 1) + "반] " + grade[i][j][1]
                            + " 학생의 " + subject[k] + " 성적 : ");
                    score[i][j][k] = sc.nextInt();
                }
                System.out.println();
            }
        }

        // 2. 총점, 평균
        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length; j++) {
                int sum = 0;
                for (int k = 0; k < subject.length; k++) {
                    sum += score[i][j][k];
                }
                result[i][j][0] = sum;
                avg[i][j] = sum / 3.0f;
            }
        }

        // 3. 학급 등수, 학년 등수
        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length; j++) {
                int classRank = 1;
                int gradeRank = 1;
                for (int a = 0; a < grade.length; a++) {
                    for (int b = 0; b < grade[a].length; b++) {
                        if (result[a][b][0] > result[i][j][0]) {
                            gradeRank++;
                            if (a == i) {
                                classRank++;
                            }
                        }
                    }
                }
                result[i][j][1] = classRank;
                result[i][j][2] = gradeRank;
            }
        }

        // 4. 출력 (학급 등수 순으로 정렬)
        for (int i = 0; i < grade.length; i++) {
            int[] order = {0, 1, 2, 3, 4};
            for (int x = 0; x < order.length - 1; x++) {
                for (int y = 0; y < order.length - 1 - x; y++) {
                    if (result[i][order[y]][1] > result[i][order[y + 1]][1]) {
                        int temp = order[y];
                        order[y] = order[y + 1];
                        order[y + 1] = temp;
                    }
                }
            }

            System.out.println((i + 1) + "반");
            System.out.println("*****************************************************");
            System.out.println(" 학번    이름   국어  영어  수학  총점  평균   반석차 학년석차");
            System.out.println("*****************************************************");

            float total = 0;
            for (int x = 0; x < order.length; x++) {
                int j = order[x];
                System.out.printf("%-8s%-6s%-6d%-6d%-6d%-6d%-7.2f%-6d%-6d%n",
                        grade[i][j][0], grade[i][j][1],
                        score[i][j][0], score[i][j][1], score[i][j][2],
                        result[i][j][0], avg[i][j],
                        result[i][j][1], result[i][j][2]);
                total += avg[i][j];
            }

            System.out.println("*****************************************************");
            System.out.println("          학급 평균 : " + total / grade[i].length);
            System.out.println();
        }
    }
}