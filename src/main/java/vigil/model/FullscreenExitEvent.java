package vigil.model;

import java.time.LocalDateTime;

/** Owner: member 3. */
public class FullscreenExitEvent extends ProctorEvent {

    public FullscreenExitEvent(LocalDateTime time, String studentId, String examId) {
        super(time, studentId, examId);
    }

    @Override
    public int getSeverity() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    @Override
    public String toFileLine() {
        throw new UnsupportedOperationException("TODO member 3");
    }
}
