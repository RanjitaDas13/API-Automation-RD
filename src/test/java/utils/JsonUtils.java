package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {

    private static JsonNode jsonData;

    static {
        try {
            File file = new File("src/test/resources/testdata.json");
            ObjectMapper mapper = new ObjectMapper();
            jsonData = mapper.readTree(file);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load testdata.json file", e);
        }
    }

    public static String getValue(String path) {
        String[] keys = path.split("\\.");
        JsonNode currentNode = jsonData;
        for (String key : keys) {
            currentNode = currentNode.get(key);
        }
        return currentNode.asText();
    }
}
