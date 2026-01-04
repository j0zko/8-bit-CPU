import java.util.Scanner;

public class VirtualCPU {

  public static void main(String[] args) {
    System.out.println("Welcome to the awesome CPU program");

    Program factorial_tail = new Program(
        "01000010", "00010000", "01001010", "00010000", "00001100", "11001000",
        "00010010", "00001111", "00110010", "00000111", "10001100", "00011001",
        "00110101", "00000010", "00100010", "00110010", "00010111", "00100001",
        "00001100", "10001000");

    Machine machine = new Machine();
    machine.load(factorial_tail);
    machine.print(System.out);

    Scanner scanner = new Scanner(System.in);
    String input = "";

    // Loop until the user types 'quit' or the machine halts
    while (!input.equalsIgnoreCase("quit")) {
      System.out.println("\n-> Press [ENTER] to run next instruction (or type 'quit')");
      input = scanner.nextLine();

      if (input.equalsIgnoreCase("quit")) {
        break;
      }

      machine.tick();

      if (!machine.getCpu().isRunning()) {
        System.out.println("!!! MACHINE HALTED !!!");
        machine.print(System.out);
        break;
      }

      machine.print(System.out);
    }

    System.out.println("Exiting...");
    scanner.close(); // This MUST stay outside the while loop
  }
}
