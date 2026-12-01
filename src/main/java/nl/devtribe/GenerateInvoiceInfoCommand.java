package nl.devtribe;

import jakarta.inject.Inject;
import net.datafaker.Faker;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.IntStream;

@Command(name = "generate", mixinStandardHelpOptions = true)
public class GenerateInvoiceInfoCommand implements Runnable {

    @CommandLine.Option(names = { "-c", "--count" }, description = "Number of fake invoice to generate", defaultValue = "10")
    int count;

    @Inject
    Faker faker;

    @Inject
    ObjectMapper objectMapper;

    @Inject
    @RestClient
    InvoiceClient invoiceClient;

    @Override
    public void run() {
        for(int i =0; i < count; i++) {
            List<InvoiceInfo.Product> invoicedProducts = IntStream.range(0, faker.random().nextInt(1, 10))
                    .mapToObj(_ -> new InvoiceInfo.Product(faker.appliance().brand(), faker.appliance().equipment(), new BigDecimal(faker.random().nextDouble(10.0, 250.0)).setScale(2, RoundingMode.HALF_EVEN)))
                    .toList();

            String fullName = faker.name().fullName();
            String emailAddress = faker.internet().emailAddress(fullName);

            String street = faker.address().streetAddress() + " " + faker.address().streetAddressNumber();
            String city = faker.address().city();
            InvoiceInfo.Address address = new InvoiceInfo.Address(street, city);

            invoiceClient.create(new InvoiceInfo(fullName, emailAddress, address, invoicedProducts));
        }
    }

}
