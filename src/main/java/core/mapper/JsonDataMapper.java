package core.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public final class JsonDataMapper {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataMapper() {}

    public static <T> T fromJson(String resourcePath, Class<T> clazz) {
        try (InputStream is =
                     JsonDataMapper.class
                             .getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (is == null) {
                throw new RuntimeException("Test data file not found: " + resourcePath);
            }
            return MAPPER.readValue(is, clazz);

        } catch (Exception e) {
            System.out.print(e.getMessage());
            throw new RuntimeException("Failed to map JSON → POJO: " + resourcePath, e);
        }
    }
}

