public class Patient {
    private int PatientId;
    private static int unique = 10100;

    {
        PatientId = ++unique;
        System.out.println("Unique Value from IIB: " + PatientId);
    }

    private String Name;

    public Patient(String Name) {
        this.Name = Name;
    }
}
