package vigil.util;

/**
 * Makes ids such as Q-mj3k2x9a-5f1-1. A plain counter would restart in every window,
 * so two windows would both create Q-1 and one question would replace the other.
 */
public final class IdGenerator {

    private static final String WINDOW =
            Long.toString(System.currentTimeMillis(), 36) + "-" + Long.toString(ProcessHandle.current().pid(), 36);
    private static int counter = 0;

    private IdGenerator() { }

    public static synchronized String nextId(String prefix) {
        counter++;
        return prefix + "-" + WINDOW + "-" + counter;
    }
}
