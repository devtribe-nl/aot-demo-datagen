package nl.devtribe.datagen;

import jakarta.enterprise.inject.Produces;
import net.datafaker.Faker;

public class FakerConfig {

    @Produces
    public Faker faker() {
        return new Faker();
    }

}
