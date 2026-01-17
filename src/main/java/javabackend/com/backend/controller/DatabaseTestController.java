package javabackend.com.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DatabaseTestController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/db-test")
    public Map<String, Object> testDatabaseConnection() {
        Map<String, Object> result = new HashMap<>();

        try (Connection connection = dataSource.getConnection()) {
            result.put("status", "SUCCESS");
            result.put("message", "Kết nối database thành công!");
            result.put("databaseName", connection.getCatalog());
            result.put("databaseURL", connection.getMetaData().getURL());
            result.put("databaseUser", connection.getMetaData().getUserName());
        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Lỗi kết nối database: " + e.getMessage());
        }

        return result;
    }
}
