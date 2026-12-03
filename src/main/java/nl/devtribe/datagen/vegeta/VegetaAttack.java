package nl.devtribe.datagen.vegeta;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.util.List;
import java.util.Map;

@RegisterForReflection
record VegetaAttack(String method, String url, Map<String, List<String>> header, String body) {
}
