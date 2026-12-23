package vigil.model;

/** Agreed by all. Returns the marks earned, from 0 up to the question's marks. */
public interface Gradable {
    double grade(Answer answer);
}
