package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtil {
    private static final String JSON_PATH = System.getProperty("user.dir")+"/src/test/java/resources/";

    public static JsonNode readData(String key, String fileName) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(new File(JSON_PATH+fileName));
        return node.get(key);
    }

    public static void writeData(String key, String value) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(new File(JSON_PATH));
        ((com.fasterxml.jackson.databind.node.ObjectNode) node).put(key, value);
        mapper.writeValue(new File(JSON_PATH), node);
    }
}
