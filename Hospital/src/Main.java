public class Main {
    public static void main(String[] args) {
        Patient Pat1 = new Patient("Aaron");
        Patient Pat2 = new Patient("Mellisa");
        Patient Pat3 = new Patient("Jacob");
        Patient Pat4 = new Patient("Francis");

        System.out.println();
        System.out.println("First Patient: " + Pat1.getPatientId() + " " + Pat1.getName());
        System.out.println("Second Patient: " + Pat2.getPatientId() + " " + Pat2.getName());
        System.out.println("Third Patient: " + Pat3.getPatientId() + " " + Pat3.getName());
        System.out.println("Fourth Patient: " + Pat4.getPatientId() + " " + Pat4.getName());
    }
}
