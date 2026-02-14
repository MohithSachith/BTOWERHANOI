public class Main {
    public static void main(String[] args) {

        int n = 3;

        Tower start = new SimpleTower(1);
        Tower help  = new SimpleTower(2);
        Tower end   = new SimpleTower(3);

        for (int i = n; i >= 1; i--) {
            start.push(i);
        }

        HanoiSolver.solve(n, start, help, end);
    }
}
