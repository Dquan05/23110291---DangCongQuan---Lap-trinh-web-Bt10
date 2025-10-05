package vn.iotstar.demo.interceptor;

import vn.iotstar.demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");
        String requestURI = request.getRequestURI();

        // Nếu chưa đăng nhập
        if (currentUser == null) {
            session.setAttribute("redirect-uri", requestURI);
            response.sendRedirect("/login");
            return false;
        }

        // Nếu là trang admin mà không phải ADMIN
        if (requestURI.startsWith("/admin") && !"ADMIN".equals(currentUser.getRole())) {
            response.sendRedirect("/login?error=unauthorized");
            return false;
        }

        // Cho phép đi tiếp
        return true;
    }
}
