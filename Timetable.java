public class Timetable {

    static String[] subjects = {"Math", "Physics", "CS"};
    static String[] teachers = {"A", "B", "C"};
    static String[] rooms = {"R1", "R2", "R3"};

    static String[] timetable = new String[subjects.length];

    // Check if safe to assign subject to slot
    static boolean isSafe(int slot, int subjectIndex) {

        // Check if subject already assigned
        for (int i = 0; i < slot; i++) {
            if (timetable[i] != null && timetable[i].equals(subjects[subjectIndex])) {
                return false;
            }
        }

        return true;
    }

    // Backtracking function
    static boolean generateTimetable(int slot) {

        if (slot == subjects.length) {
            return true;
        }

        for (int i = 0; i < subjects.length; i++) {

            if (isSafe(slot, i)) {

                timetable[slot] = subjects[i];

                if (generateTimetable(slot + 1)) {
                    return true;
                }

                // Backtrack
                timetable[slot] = null;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        if (generateTimetable(0)) {

            System.out.println("Generated Timetable:");
            for (int i = 0; i < timetable.length; i++) {
                System.out.println("Slot " + (i + 1) + ": " + timetable[i]);
            }

        } else {
            System.out.println("No valid timetable found.");
        }
    }
}
