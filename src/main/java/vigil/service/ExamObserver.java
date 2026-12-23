package vigil.service;

import vigil.model.Attempt;

/** Agreed by all, owner: member 3. Observer pattern. Called on a background thread. */
public interface ExamObserver {
    void update(Attempt attempt);
}
