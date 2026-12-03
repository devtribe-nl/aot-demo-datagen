package nl.devtribe;

import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator.ReplaceUnderscores;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

@QuarkusMainTest
@DisplayNameGeneration(ReplaceUnderscores.class)
class GenerateInvoiceInfoCommandTest {

    @Test
    void it_should_generate_and_upload_an_invoice(QuarkusMainLauncher launcher) {
        LaunchResult result = launcher.launch("--target=localhost:8080", "--count=2");
        assertThat(result.exitCode()).isEqualTo(0);
    }




}