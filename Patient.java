public class Patient {
    int id;
    String name;
    int age;
    int heartRate;
    int systolicBP;
    int diastolicBP;
    int spo2;
    double temperature;
    String symptoms;

    public Patient(int id, String name, int age, int heartRate,
                   int systolicBP, int diastolicBP, int spo2,
                   double temperature, String symptoms) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.heartRate = heartRate;
        this.systolicBP = systolicBP;
        this.diastolicBP = diastolicBP;
        this.spo2 = spo2;
        this.temperature = temperature;
        this.symptoms = symptoms.toLowerCase();
    }
}
