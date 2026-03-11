import java.util.*;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = -1;
        // Validasi panjang queue
        while (n <= 5 || n >= 20) {
            System.out.print("Masukkan jumlah mahasiswa (6-19): ");
            if (input.hasNextInt()) {
                n = input.nextInt();
                if (n <= 5 || n >= 20) {
                    System.out.println("Error: jumlah harus antara 6 dan 19!");
                }
            } else {
                System.out.println("Error: masukkan angka!");
                input.next(); // buang input invalid
            }
        }
        input.nextLine(); // buang newline

        String[] names = new String[n];
        while (true) {
            System.out.print("Masukkan nama mahasiswa (pisahkan spasi): ");
            String line = input.nextLine();
            String[] tempNames = line.split(" ");
            if (tempNames.length != n) {
                System.out.println("Error: jumlah nama harus sama dengan jumlah antrian!");
                continue;
            }

            boolean valid = true;
            for (String name : tempNames) {
                if (!name.matches("[a-zA-Z]+")) { // hanya huruf
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Error: nama hanya boleh huruf!");
                continue;
            }
            names = tempNames;
            break;
        }

        int[] chances = new int[n];
        while (true) {
            System.out.print("Masukkan jumlah kesempatan untuk masing-masing mahasiswa: ");
            String[] tempChances = input.nextLine().split(" ");
            if (tempChances.length != n) {
                System.out.println("Error: jumlah kesempatan harus sama dengan jumlah mahasiswa!");
                continue;
            }

            boolean valid = true;
            for (int i = 0; i < n; i++) {
                try {
                    chances[i] = Integer.parseInt(tempChances[i]);
                    if (chances[i] < 1 || chances[i] > 10) { // constraint chances
                        valid = false;
                        break;
                    }
                } catch (NumberFormatException e) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Error: setiap kesempatan harus angka antara 1-10!");
                continue;
            }
            break;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            queue.add(i);
        }

        while (!queue.isEmpty()) {
            int idx = queue.remove();
            chances[idx]--;
            if (chances[idx] > 0) {
                System.out.println(names[idx] + "|Try Again|" + chances[idx]);
                queue.add(idx);
            } else {
                System.out.println(names[idx] + "|Get Out|0");
            }
        }
    }
}