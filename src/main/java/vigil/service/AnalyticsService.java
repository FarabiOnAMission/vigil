package vigil.service;

import vigil.model.Exam;
import vigil.model.Question;
import java.io.IOException;
import java.util.Map;

/** Owner: member 1. */
public class AnalyticsService {

    /** Class level: average, highest, lowest and pass rate, by name. */
    public Map<String, Double> report(Exam exam) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    /** Question level: average marks and the share of students who earned full marks, by name. */
    public Map<String, Double> report(Exam exam, Question question) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
