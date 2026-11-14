void main() throws IOException {

    Scanner keyboard = new Scanner(System.in);

    int start;
    int last;
    int even = 0;
    int odd = 0;

    while (true) {
        System.out.print("어디부터 더할까요? ");
        start = keyboard.nextInt();

        System.out.printf("어디까지 더할까요 (최소값 : %d) ? ", start + 5);
        last = keyboard.nextInt();

        if (last >= start + 5)
            break;
        else {
            System.err.print("ERROR : 입력 오류");
            System.in.read();
        }
    }

    for (int i = start; i <= last; i++) {
        if (i % 2 == 0) {
            even += i;
        } else {
            odd += i;
        }
    }

    System.out.printf("%d ~ %d까지의 합\n", start, last);
    System.out.printf("\t짝수의 합 = %,d\n", even);
    System.out.printf("\t홀수의 합 = %,d\n", odd);
}