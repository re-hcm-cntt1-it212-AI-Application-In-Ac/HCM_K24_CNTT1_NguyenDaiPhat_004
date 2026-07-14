package security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException)
            throws IOException {
        String errorCode;
        String message;

        if (authException instanceof InsufficientAuthenticationException) {
            errorCode = ErrorCode.MISSING_TOKEN;
            message = "Authorization header is missing";
        } else if (authException instanceof BadCredentialsException) {
            errorCode = ErrorCode.INVALID_TOKEN;
            message = "Invalid or expired token";
        } else {
            errorCode = ErrorCode.INVALID_TOKEN;
            message = authException.getMessage();
        }

        ErrorResponse errorResponse = new ErrorResponse(errorCode, message);

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.setHeader("WWW-Authenticate", "Bearer");

        objectMapper.writeValue(response.getWriter(), errorResponse);
    }
}
