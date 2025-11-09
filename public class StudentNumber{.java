public class StudentNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your student number");
        int number = sc.nextInt();
        System.out.println("Your student number is: " +number);
        sc.close();
}
