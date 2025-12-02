
import java.util.Scanner;

public class reverseLine {

    private final int maxSize;
    private final String[] sarray;
    private int top;

    public reverseLine(int size) {
        maxSize = size;
        sarray = new String[maxSize];
        top = -1;
    }

    public void push(String line) {
        if (top < maxSize - 1) {
            sarray[++top] = line;
        } else {
            System.out.println("Stack Overflow");
        }
    }

    public String pop() {
        if (top >= 0) {
            return sarray[top--];
        } else {
            System.out.println("Stack Underflow");
            return null;
        }
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            reverseLine stack = new reverseLine(100);
            System.out.println("Enter lines of text (blank line to stop):");
            while (true) {
                String line = sc.nextLine();
                if (line.isEmpty()) {
                    break;
                }
                stack.push(line);
            }

            System.out.println("\nLines in reverse order:");
            while (!stack.isEmpty()) {
                System.out.println(stack.pop());
            }
        }
    }
}
