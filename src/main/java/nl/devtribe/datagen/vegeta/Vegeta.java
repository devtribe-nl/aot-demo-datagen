package nl.devtribe.datagen.vegeta;

import jakarta.enterprise.context.ApplicationScoped;
import nl.devtribe.datagen.InvoiceInfo;
import tools.jackson.databind.ObjectMapper;

import java.io.PrintStream;
import java.util.Base64;
import java.util.List;
import java.util.Map;

public class Vegeta {

    private final VegetaConfig.VegetaOptions vegetaOptions;
    private final ObjectMapper objectMapper;
    private final PrintStream os;

    public Vegeta(VegetaConfig.VegetaOptions vegetaOptions, ObjectMapper objectMapper, PrintStream os) {
        this.vegetaOptions = vegetaOptions;
        this.objectMapper = objectMapper;
        this.os = os;
    }

    public void attack(InvoiceInfo invoiceInfo) {
        String body = Base64.getEncoder().encodeToString(objectMapper.writeValueAsBytes(invoiceInfo));

        VegetaAttack attack = new VegetaAttack("POST", vegetaOptions.target(), Map.of("Content-Type", List.of("application/json")), body);

        os.println(objectMapper.writeValueAsString(attack));
    }
}
