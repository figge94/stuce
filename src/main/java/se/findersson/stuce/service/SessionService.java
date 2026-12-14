package se.findersson.stuce.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class SessionService {

    private static final String USER_ID = "userId";

    // Sparar användarens ID i sessionen
    public void setCurrentUser(HttpSession session, Long userId) {
        session.setAttribute(USER_ID, userId);
    }

    // Hämtar användarens ID från sessionen
    public Long getCurrentUserId(HttpSession session) {
        return (Long) session.getAttribute(USER_ID);
    }

    // Kontrollerar om sessionen har en användare
    public boolean hasCurrentUser(HttpSession session) {
        return getCurrentUserId(session) != null;
    }

    // Avslutar sessionen
    public void clearSession(HttpSession session) {
        session.invalidate();
    }
}