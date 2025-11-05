package accenture.example.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Loader {
    private static Loader instance;
    private final ObjectMapper mapper;

    private Loader() {
        this.mapper = new ObjectMapper();
    }

    public static Loader getInstance() {
        if (instance == null) {
            instance = new Loader();
        }
        return instance;
    }

    public <T> List<T> loadFromJson(String fileName, String jsonArrayField, Class<T> targetClass) throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new IOException("File not found: " + fileName);
        }

        JsonNode jsonNode = mapper.readTree(inputStream);
        return mapper.convertValue(jsonNode.get(jsonArrayField),
                mapper.getTypeFactory().constructCollectionType(List.class, targetClass));
    }

    public <T> List<T> loadFromJson(String fileName, Class<T> targetClass) throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new IOException("File not found: " + fileName);
        }

        JsonNode jsonNode = mapper.readTree(inputStream);
        return mapper.convertValue(jsonNode,
                mapper.getTypeFactory().constructCollectionType(List.class, targetClass));
    }
}