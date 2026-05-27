// Q6 — JWT Filter
// ---------------------------------------------------------------
// (a) What this filter does (2 lines):
//     It reads the "Authorization" header from every HTTP request,
//     extracts the JWT that follows the "Bearer " prefix, and parses
//     the username from it.  If valid, it sets the authenticated user
//     in Spring Security's SecurityContextHolder so the request is
//     treated as authenticated for the rest of the chain.
//
// (b) The Bug:
//     Original line:  String token = header.substring(6);
//     "Bearer " is 7 characters (B-e-a-r-e-r-SPACE), not 6.
//     substring(6) leaves the leading space attached to the token,
//     making every JWT invalid when passed to jwtUtil.extractUsername().
//
//     Corrected line: String token = header.substring(7);
// ---------------------------------------------------------------

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import java.io.IOException;

public class JwtAuthFilter extends GenericFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String header = req.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            chain.doFilter(req, res);
            return;
        }

        String token = header.substring(7); // FIXED: was 6, must be 7 to skip "Bearer "

        String username = jwtUtil.extractUsername(token);

        if (username != null) {
            UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(username, null, null);
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        chain.doFilter(req, res);
    }
}
