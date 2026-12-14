package kr.ac.sejong.cedpt.cctvconsent;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.test.web.server.LocalServerPort;

/** 스캐너가 보내는 이름 없는 파라미터(?=phpinfo)는 MockMvc로는 재현되지 않아 실제 Tomcat으로 확인한다 */
@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InvalidParameterTest extends PostgresTestSupport {

	@LocalServerPort
	int port;

	@Test
	void malformedQueryIsBadRequestWithoutErrorLog(CapturedOutput output) throws Exception {
		HttpResponse<String> response = HttpClient.newHttpClient()
			.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/login?=phpinfo"))
					.header("Accept", "text/html")
					.build(),
					HttpResponse.BodyHandlers.ofString());
		assertThat(response.statusCode()).isEqualTo(400);
		assertThat(response.body()).contains("요청을 처리할 수 없습니다");
		assertThat(output).doesNotContain("InvalidParameterException");
	}

}
