package nl.devtribe;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/invoice")
@RegisterRestClient(configKey = "invoice-endpoint")
public interface InvoiceClient {

    @POST
    void create(InvoiceInfo invoice);

}
