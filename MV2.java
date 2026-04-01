import java.util.Scanner;

public class MV2 {

    // Function to find GCD + inverse using Extended Euclidean
    static int modInverse(int a, int m) {
        int m0 = m, t, q;
        int x0 = 0, x1 = 1;

        if (m == 1) return 0;

        while (a > 1) {
            q = a / m;

            t = m;
            m = a % m;
            a = t;

            t = x0;
            x0 = x1 - q * x0;
            x1 = t;
        }

        if (x1 < 0)
            x1 += m0;

        return x1;
    }

    // Determinant of 3x3 matrix
    static int determinant(int[][] a, int mod) {
        int det = a[0][0]*(a[1][1]*a[2][2] - a[1][2]*a[2][1])
                - a[0][1]*(a[1][0]*a[2][2] - a[1][2]*a[2][0])
                + a[0][2]*(a[1][0]*a[2][1] - a[1][1]*a[2][0]);

        return ((det % mod) + mod) % mod;
    }

    // Adjoint matrix
    static int[][] adjoint(int[][] a, int mod) {
        int[][] adj = new int[3][3];

        adj[0][0] = (a[1][1]*a[2][2] - a[1][2]*a[2][1]) % mod;
        adj[0][1] = (a[0][2]*a[2][1] - a[0][1]*a[2][2]) % mod;
        adj[0][2] = (a[0][1]*a[1][2] - a[0][2]*a[1][1]) % mod;

        adj[1][0] = (a[1][2]*a[2][0] - a[1][0]*a[2][2]) % mod;
        adj[1][1] = (a[0][0]*a[2][2] - a[0][2]*a[2][0]) % mod;
        adj[1][2] = (a[0][2]*a[1][0] - a[0][0]*a[1][2]) % mod;

        adj[2][0] = (a[1][0]*a[2][1] - a[1][1]*a[2][0]) % mod;
        adj[2][1] = (a[0][1]*a[2][0] - a[0][0]*a[2][1]) % mod;
        adj[2][2] = (a[0][0]*a[1][1] - a[0][1]*a[1][0]) % mod;

        return adj;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] A = new int[3][3];
        int[] B = new int[3];

        System.out.println("Enter mod:");
        int mod = sc.nextInt();

        System.out.println("Enter 3x3 matrix:");
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                A[i][j] = sc.nextInt() % mod;

        System.out.println("Enter constants:");
        for(int i=0;i<3;i++)
            B[i] = sc.nextInt() % mod;

        int det = determinant(A, mod);
        int detInv = modInverse(det, mod);

        int[][] adj = adjoint(A, mod);
        int[] X = new int[3];

        for(int i=0;i<3;i++) {
            X[i] = 0;
            for(int j=0;j<3;j++) {
                X[i] += adj[i][j] * B[j];
            }
            X[i] = ((X[i] % mod) * detInv) % mod;
        }

        System.out.println("Solution:");
        for(int i=0;i<3;i++)
            System.out.println("x" + (i+1) + " = " + X[i]);

        sc.close();
    }
}