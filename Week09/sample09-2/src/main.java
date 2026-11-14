void main() {
    final int LINE = 10;
    final int STAR = 23;

    System.out.println("*************************");
    System.out.println("*************************");
    System.out.println("*************************");
    System.out.println("*************************");
    System.out.println("*************************");
    System.out.println();

    for (int i = 0; i < 5; i++) {
        System.out.println("*************************");
    }
    System.out.println();

    for (int i = 0; i < LINE; i++) {
        for (int j = 0; j < STAR; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}