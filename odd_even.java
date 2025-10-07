import java.util.Scanner;
class sample {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Integer:");
        n = sc.nextInt();
        if (n%2==0){
            System.out.print("It is even");
        }
        else{
            System.out.print("It is odd");
        }
    }
}