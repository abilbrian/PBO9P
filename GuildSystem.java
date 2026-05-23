import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // ==============================
        // IMPLEMENTASI SET
        // Pencegah ID/KTP Dobel
        // ==============================

        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // data dobel otomatis ditolak

        // Print ukuran Set
        System.out.println("Jumlah Registered ID: " + registeredID.size());


        // ==============================
        // IMPLEMENTASI LIST
        // History Login Member
        // ==============================

        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        System.out.println("\nLogin History:");

        for (String log : loginHistory) {
            System.out.println(log);
        }


        // ==============================
        // IMPLEMENTASI MAP
        // Database Cepat Member
        // ==============================

        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");


        // Mengambil Job berdasarkan ID "A02" secara instan menggunakan HashMap.get()
        String job = memberJob.get("A02");

        System.out.println("\nJob dari ID A02: " + job);
    }
}