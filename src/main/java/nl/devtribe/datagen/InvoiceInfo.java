package nl.devtribe.datagen;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;
import java.util.List;

@RegisterForReflection
public record InvoiceInfo(String fullName, String emailAddress, Address address, List<Product> products) {

    @RegisterForReflection
    public record Address(String street, String city){}

    @RegisterForReflection
    public record Product(String brand, String equipment, BigDecimal price) {
    }

}
