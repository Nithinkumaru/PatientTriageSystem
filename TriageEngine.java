public class TriageEngine {

    public static TriageResult classify(Patient p) {

        if (p.spo2 < 90 || p.symptoms.contains("unconscious")
                || p.symptoms.contains("chest pain")
                || p.symptoms.contains("bleeding")
                || p.heartRate > 130) {

            return new TriageResult(
                "CRITICAL",
                "Low oxygen level or severe symptoms detected (chest pain / unconsciousness / heavy bleeding)."
            );
        }

        else if ((p.spo2 >= 90 && p.spo2 <= 94)
                || p.symptoms.contains("breathlessness")
                || p.temperature > 39
                || p.systolicBP < 90) {

            return new TriageResult(
                "HIGH PRIORITY",
                "Breathing difficulty, low oxygen, high fever, or low blood pressure detected."
            );
        }

        else if (p.temperature >= 37.5 || p.age > 65) {

            return new TriageResult(
                "MEDIUM PRIORITY",
                "Moderate fever or elderly patient requiring monitoring."
            );
        }

        else {
            return new TriageResult(
                "LOW PRIORITY",
                "Stable vital signs and mild or no emergency symptoms."
            );
        }
    }
}
