package controller;
import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebFilter(urlPatterns="/*")
public class CharacterEncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {

    }

    @Override
	public void doFilter(ServletRequest req, ServletResponse res, 
			FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest httpReq = (HttpServletRequest) req;
		HttpServletResponse httpRes = (HttpServletResponse) res;
		req.setCharacterEncoding("UTF-8");
		res.setCharacterEncoding("UTF-8");
		boolean userLogged = httpReq.getSession().getAttribute("usuario_logado") 
				!= null;
		
		String url = httpReq.getRequestURI();
		boolean isPublicPage = url.endsWith("login.jsp") || url.endsWith("login");
		
		boolean isPublicRes = url.matches(".*\\.(css|js|png|jpg|jpeg|gif|woff|woff2|ttf|svg)$");
		
		if (userLogged || isPublicPage || isPublicRes)
			chain.doFilter(req, res);
		else httpRes.sendRedirect("/crud-manager/login.jsp");
	}

    @Override
    public void destroy() {

    }
}
