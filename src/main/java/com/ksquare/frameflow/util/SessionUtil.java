package com.ksquare.frameflow.util;

import com.ksquare.frameflow.exception.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

@Component
public class SessionUtil {

    public Long getLoggedInUserId(
            HttpServletRequest request) {

        HttpSession session =
                request.getSession(false);

        if (session == null) {
            throw new UnauthorizedException(
                    "Session Expired");
        }

        return (Long)
                session.getAttribute(
                        "USER_ID");
    }
}