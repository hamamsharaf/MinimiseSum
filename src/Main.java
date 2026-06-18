import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

    import java.util.Scanner;
        public class Main {
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                int t = sc.nextInt();
                for (int testCase = 0; testCase < t; testCase++) {
                    int n = sc.nextInt();
                    int[] a = new int[n];
                    for (int i = 0; i < n; i++) {
                        a[i] = sc.nextInt();
                    }

                    int result = Math.min(2 * a[0], a[0] + a[1]);
                    System.out.println(result);
                }

                sc.close();
            }
        }