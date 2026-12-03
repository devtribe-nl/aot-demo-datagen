package nl.devtribe.datagen.vegeta;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import picocli.CommandLine;
import tools.jackson.databind.ObjectMapper;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class VegetaConfig {

    public record VegetaOptions(String target){}


    @Produces
    @ApplicationScoped
    public Vegeta vegeta(VegetaOptions vegetaOptions, ObjectMapper objectMapper, PrintStream vegetaOutputStream) {
        return new Vegeta(vegetaOptions, objectMapper, vegetaOutputStream);
    }

    @Produces
    public VegetaOptions vegetaOptions(CommandLine.ParseResult parseResult) {
        String target = parseResult.matchedOption("--target").getValue().toString();
        return new VegetaOptions(target);
    }

    @Produces
    public PrintStream vegetaOutputStream() {
        return new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8);
    }

}
