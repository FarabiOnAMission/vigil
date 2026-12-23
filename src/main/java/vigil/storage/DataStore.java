package vigil.storage;

import vigil.exception.ItemNotFoundException;
import vigil.model.Attempt;
import vigil.model.Course;
import vigil.model.Exam;
import vigil.model.ExamPaper;
import vigil.model.Question;
import vigil.model.Result;
import vigil.model.User;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Owner: member 1. Singleton pattern: one shared copy per window.
 * There is deliberately no saveAll(). Each save writes one record, through FileHandler.upsert().
 */
public final class DataStore {

    private static DataStore instance;

    /** Tests can use another folder: System.setProperty("vigil.data", ...) before getInstance(). */
    private final Path folder = Path.of(System.getProperty("vigil.data", "data"));

    private DataStore() { }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    /** Reads every shared file again. Call it at start-up and when a screen opens. */
    public synchronized void reload() throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<User> getUsers() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<Course> getCourses() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<Question> getQuestions() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<Exam> getExams() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<Result> getResults() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveUser(User user) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveCourse(Course course) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveQuestion(Question question) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveExam(Exam exam) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveResult(Result result) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    /** kind is users, courses, questions, exams or results. */
    public synchronized void delete(String kind, String id) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized ExamPaper loadPaper(String examId, String studentId) throws IOException, ItemNotFoundException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void savePaper(ExamPaper paper) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized List<Attempt> loadAttempts(String examId) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public synchronized void saveAttempt(Attempt attempt) throws IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
