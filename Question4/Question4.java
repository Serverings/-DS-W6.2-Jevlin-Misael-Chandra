import java.util.*;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = -1;
        while (n <= 1 || n >= 1000) {
            System.out.print("Masukkan jumlah pengunjung (2-999): ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n <= 1 || n >= 1000) {
                    System.out.println("Error: jumlah pengunjung harus antara 2-999!");
                }
            } else {
                System.out.println("Error: masukkan angka!");
                sc.next();
            }
        }
        sc.nextLine(); 


        String[] names = new String[n];
        while (true) {
            System.out.print("Masukkan nama pengunjung, pisahkan dengan koma: ");
            String line = sc.nextLine();
            String[] tempNames = line.split(",\\s*");
            if (tempNames.length != n) {
                System.out.println("Error: jumlah nama harus sama dengan jumlah pengunjung!");
                continue;
            }

            boolean valid = true;
            for (String name : tempNames) {
                if (!name.matches("[a-zA-Z]+")) {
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

        // Baca jumlah uang
        int[] money = new int[n];
        while (true) {
            System.out.print("Masukkan jumlah uang, pisahkan dengan koma: ");
            String line = sc.nextLine();
            String[] tempMoney = line.split(",\\s*");
            if (tempMoney.length != n) {
                System.out.println("Error: jumlah uang harus sama dengan jumlah pengunjung!");
                continue;
            }

            boolean valid = true;
            for (int i = 0; i < n; i++) {
                try {
                    money[i] = Integer.parseInt(tempMoney[i]);
                    if (money[i] <= 1 || money[i] >= 100) {
                        valid = false;
                        break;
                    }
                } catch (NumberFormatException e) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Error: jumlah uang harus angka antara 2-99!");
                continue;
            }
            break;
        }

        List<Visitor> visitors = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            visitors.add(new Visitor(names[i], money[i]));
        }

        visitors.sort((a, b) -> Integer.compare(b.money, a.money));

        List<String> sortedNames = new ArrayList<>();
        for (Visitor v : visitors) {
            sortedNames.add(v.name);
        }

        System.out.println(sortedNames);
    }

    static class Visitor {
        String name;
        int money;

        Visitor(String name, int money) {
            this.name = name;
            this.money = money;
        }
    }
}