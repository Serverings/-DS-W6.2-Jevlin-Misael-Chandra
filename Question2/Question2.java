import java.util.*;

public class Question2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            int numberOfOperations = scanner.nextInt();
            scanner.nextLine();

            if (numberOfOperations <= 0 || numberOfOperations > 1000) {
                System.out.println("tidak ada");
                continue;
            }

            int[] operationType = new int[numberOfOperations];
            int[] operationValue = new int[numberOfOperations];

            for (int i = 0; i < numberOfOperations; i++) {
                operationType[i] = scanner.nextInt();
                operationValue[i] = scanner.nextInt();
            }

            Stack<Integer> stackStructure = new Stack<>();
            Queue<Integer> queueStructure = new LinkedList<>();

            boolean isStack = true;
            boolean isQueue = true;

            for (int i = 0; i < numberOfOperations; i++) {
                int opType = operationType[i];
                int opValue = operationValue[i];

                if (opType == 1) {
                    stackStructure.push(opValue);
                    queueStructure.offer(opValue);
                } else if (opType == 2) {
                    if (stackStructure.isEmpty() || stackStructure.pop() != opValue) {
                        isStack = false;
                    }
                    if (queueStructure.isEmpty() || queueStructure.poll() != opValue) {
                        isQueue = false;
                    }
                } else {
                    isStack = false;
                    isQueue = false;
                }
            }

            if (isStack && !isQueue) {
                System.out.println("stack");
            } else if (!isStack && isQueue) {
                System.out.println("queue");
            } else if (isStack && isQueue) {
                System.out.println("tidak yakin");
            } else {
                System.out.println("tidak ada");
            }
        }

        scanner.close();
    }
}