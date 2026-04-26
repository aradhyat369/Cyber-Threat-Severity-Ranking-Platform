import java.util.Scanner;

// Severity Constants
class Severity {
    public static final int LOW = 1;
    public static final int MEDIUM = 2;
    public static final int HIGH = 3;
    public static final int CRITICAL = 4;

    // Convert int → String
    public static String getSeverityName(int level) {
        switch (level) {
            case 1: return "LOW";
            case 2: return "MEDIUM";
            case 3: return "HIGH";
            case 4: return "CRITICAL";
            default: return "UNKNOWN";
        }
    }
}

// Threat Class
class Threat {
    String description;
    int severity;

    Threat(String description, int severity) {
        this.description = description;
        this.severity = severity;
    }

    public String toString() {
        return "\nThreat Detected: " + description +
               "\nAssigned Severity: " + Severity.getSeverityName(severity) +
               "\nPriority Level: " + severity;
    }
}

// Manual Priority Queue Implementation
class ManualPriorityQueue {

    private Threat[] queue;
    private int size;

    public ManualPriorityQueue(int capacity) {
        queue = new Threat[capacity];
        size = 0;
    }

    // Insert based on priority (Highest first)
    public void insert(Threat threat) {
        int i = size - 1;

        while (i >= 0 && queue[i].severity < threat.severity) {
            queue[i + 1] = queue[i];
            i--;
        }

        queue[i + 1] = threat;
        size++;
    }

    // Remove highest priority
    public Threat remove() {
        if (size == 0) return null;

        Threat top = queue[0];

        // shift left
        for (int i = 1; i < size; i++) {
            queue[i - 1] = queue[i];
        }

        size--;
        return top;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

// Main Class
public class CyberThreatSeverityRankingPlatform {

    public static int analyzeThreat(String desc) {
        desc = desc.toLowerCase();
        if (desc == null) return Severity.LOW;
        //desc = desc.toLowerCase();
        

        // CRITICAL
        if (desc.contains("breach") || desc.contains("hack") || desc.contains("ransomware") || 
            desc.contains("exfiltration") || desc.contains("rootkit") || desc.contains("zero-day") || 
            desc.contains("sql injection") || desc.contains("unauthorized access")) {
            return Severity.CRITICAL;
        } 
        
        // HIGH
        else if (desc.contains("phishing") || desc.contains("malware") || desc.contains("spyware") || 
                 desc.contains("trojan") || desc.contains("brute force") || desc.contains("backdoor") || 
                 desc.contains("vulnerability") || desc.contains("exploit")) {
            return Severity.HIGH;
        } 
        
        // MEDIUM
        else if (desc.contains("server") || desc.contains("network") || desc.contains("ddos") || 
                 desc.contains("firewall") || desc.contains("latency") || desc.contains("port scan") || 
                 desc.contains("unusual traffic") || desc.contains("overflow")) {
            return Severity.MEDIUM;
        } 
        
        // LOW
        else {
            return Severity.LOW;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== CYBER THREAT SEVERITY RANKING PLATFORM ===");
        System.out.print("How many threats do you want to enter? ");
        int n = sc.nextInt();
        sc.nextLine();

        ManualPriorityQueue queue = new ManualPriorityQueue(n);

        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter Threat " + i + ": ");
            String desc = sc.nextLine();

            int sev = analyzeThreat(desc);
            Threat threat = new Threat(desc, sev);

            queue.insert(threat);
        }

        System.out.println("\n--- Threat Processing Order (Highest Priority First) ---");

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }

        sc.close();
    }
}