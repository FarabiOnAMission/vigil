package vigil.service;

import vigil.exception.AuthenticationException;
import vigil.exception.InvalidInputException;
import vigil.exception.ItemNotFoundException;
import vigil.exception.UnauthorizedActionException;
import vigil.model.Course;
import vigil.model.User;
import java.io.IOException;

/** Owner: member 1. */
public class AuthService {

    public User login(String email, String password) throws AuthenticationException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public void logout() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public User currentUser() throws AuthenticationException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public User register(String name, String email, String password) throws InvalidInputException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public void updateProfile(User user) throws InvalidInputException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public void saveCourse(Course course) throws UnauthorizedActionException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public void deleteUser(String userId) throws UnauthorizedActionException, ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
