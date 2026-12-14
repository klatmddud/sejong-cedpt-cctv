package kr.ac.sejong.cedpt.cctvconsent;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.apache.tomcat.util.http.InvalidParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * 스캐너가 보내는 깨진 쿼리(?=phpinfo 등)는 Tomcat이 파라미터를 읽을 때 예외를 던진다.
 * 응답은 원래도 400이지만 ERROR 로그와 스택이 남으므로, 여기서 조용히 400 오류 화면으로 보낸다.
 */
@ControllerAdvice
class InvalidParameterAdvice {

	@ExceptionHandler(InvalidParameterException.class)
	void badRequest(HttpServletResponse response) throws IOException {
		response.sendError(HttpServletResponse.SC_BAD_REQUEST);
	}

}
