import java.util.Scanner;

class User_Inputs {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);


    System.out.print("Enter your name: ");
    String name = scanner.nextLine(); // Read and discard the name input

    System.out.print(name);

    scanner.close();
  }
}
