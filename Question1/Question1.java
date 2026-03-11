import java.util.*;

public class Question1 {
    static class Letter {
        String name;
        int duration;
        int priority;

        Letter(String name, int duration, int priority) {
            this.name = name;
            this.duration = duration;
            this.priority = priority;
        }

        // Fungsi untuk singkatan nama (ambil huruf pertama + angka terakhir)
        String singkatan() {
            String[] parts = name.split("(?<=\\D)(?=\\d)|(?<=\\d)(?=\\D)");
            if (parts.length >= 2) {
                return "P" + parts[1]; // misal OrangPertama → P1
            }
            return name.substring(0,1).toUpperCase(); // fallback
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input jumlah surat
        int n = sc.nextInt();
        sc.nextLine();

        List<Letter> pending = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\\s+");
            String name = parts[0];
            int duration = Integer.parseInt(parts[1]);
            int priority = Integer.parseInt(parts[2]);
            pending.add(new Letter(name,duration,priority));
        }

        // Sort pending berdasarkan prioritas ascending
        pending.sort(Comparator.comparingInt(l -> l.priority));

        Queue<Letter> queue = new LinkedList<>();
        List<Letter> sent = new ArrayList<>();
        int step = 1;

        while (!pending.isEmpty() || !queue.isEmpty()) {

            // Masukkan surat dari pending ke queue satu per satu
            if (!pending.isEmpty()) {
                queue.add(pending.remove(0));
            }

            // Proses satu surat di queue
            if (!queue.isEmpty()) {
                Letter l = queue.remove();
                sent.add(l);

                // Cetak status
                System.out.print(step + " ");
                System.out.print("pending: ");
                for (Letter p : pending) System.out.print(p.singkatan() + " ");
                System.out.print("| queued: ");
                for (Letter q : queue) System.out.print(q.singkatan() + " ");
                System.out.print("| sent: ");
                for (Letter s : sent) System.out.print(s.singkatan() + " ");
                System.out.println();

                step++;
            }
        }
    }
}