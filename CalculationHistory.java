public class CalculationHistory {
    private String[] entries = new String[10];
    private int count = 0;

    public void add(String entry) {
        if (count == entries.length) {
            // The history is full, so remove the oldest entry
            for (int i = 1; i < entries.length; i++) {
                entries[i - 1] = entries[i];
            }
            count--;
        }
        entries[count] = entry;
        count++;
    }

    public void print() {
        System.out.println("History:");
        for (int i = 0; i < count; i++) {
            System.out.println(entries[i]);
        }
    }
}
