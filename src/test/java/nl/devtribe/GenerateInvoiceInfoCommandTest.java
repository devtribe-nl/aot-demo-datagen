package nl.devtribe;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.quarkus.test.junit.TestProfile;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder.responseDefinition;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.verify;
import static org.assertj.core.api.Assertions.assertThat;

@QuarkusMainTest
@DisplayNameGeneration(ReplaceUnderscores.class)
class GenerateInvoiceInfoCommandTest {

    WireMockServer wireMockServer;

    @BeforeEach
    void setUp() {
        wireMockServer = new WireMockServer(8090);
        wireMockServer.start();
    }

    @AfterEach
    void tearDown() {
        wireMockServer.stop();
    }

    @Test
    void it_should_generate_and_upload_an_invoice(QuarkusMainLauncher launcher) {
        wireMockServer.stubFor(post(urlEqualTo("/invoice")).willReturn(responseDefinition().withStatus(200))
        );

        LaunchResult result = launcher.launch("--count=1");
        assertThat(result.exitCode()).isEqualTo(0);
    }




}