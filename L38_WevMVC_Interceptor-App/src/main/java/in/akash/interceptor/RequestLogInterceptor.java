package in.akash.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RequestLogInterceptor implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// TODO Auto-generated method stub
		System.out.println("PreHandler () method called...");

		long startTime = System.currentTimeMillis();
		request.setAttribute("startTime", startTime);
		
		
		String clintId = request.getParameter("clientid");
		
		if("akash".equals(clintId)) {
			return true;
		}
		
		response.getWriter().print("Invalid Request");
		return false;
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
		// TODO Auto-generated method stub
		System.out.println("PostHandler () method called...");
		
		long endTime = System.currentTimeMillis();
		long startTime = (long) request.getAttribute("startTime");
		
		long time = (endTime-startTime);
		System.out.println("Total time taken (MS) :"+time);
		
		HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
	}
	
}
