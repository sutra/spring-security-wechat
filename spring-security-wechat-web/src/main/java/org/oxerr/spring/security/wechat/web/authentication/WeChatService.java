package org.oxerr.spring.security.wechat.web.authentication;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface WeChatService {

	/**
	 * Redirect to WeChat server to authorize.
	 *
	 * @param request the HTTP request.
	 * @param response the HTTP response.
	 * @throws ServletException indicates servlet exception.
	 * @throws IOException indicates I/O exception.
	 */
	void redirectToAuthorize(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException;

}
