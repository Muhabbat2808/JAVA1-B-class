import java.io.*;

public class main {

    static int[] readData(String[] names) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] scores = new int[names.length];
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + " 점수 입력 : ");
            scores[i] = Integer.parseInt(br.readLine());
        }
        return scores;
    }

    static void printStudentScores(String[] names, int[] scores) {
        System.out.println("\n===== 학생 점수 =====");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " : " + scores[i]);
        }
    }

    static double calculateAverage(int[] scores) {
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.length;
    }

    static int getMaxScoreIndex(int[] scores) {
        int maxIdx = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[maxIdx]) maxIdx = i;
        }
        return maxIdx;
    }

    public static void main(String[] args) throws IOException {
        String[] names = {"홍길동", "김철수", "이영희", "박민수", "최지우"};
        int[] scores;

        scores = readData(names);

        printStudentScores(names, scores);
        double avg = calculateAverage(scores);
        System.out.printf("\n전체 평균 점수 : %.2f\n", avg);
        int maxIdx = getMaxScoreIndex(scores);
        System.out.println("최고 점수 : " + scores[maxIdx] +
                " (" + names[maxIdx] + ")");
    }
}