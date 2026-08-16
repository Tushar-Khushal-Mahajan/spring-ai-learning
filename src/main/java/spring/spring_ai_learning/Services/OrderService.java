package spring.spring_ai_learning.Services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

  private final Map<String, Integer> items = new HashMap<>();

  public OrderService() {

    items.put("Samsang", 2);
    items.put("Iphone", 10);
    items.put("Poco", 20);
  }

  @Tool(description = "Get the available list of items with their quantity")
  public List<Map<String, Object>> getItems() {

    return items.entrySet()
        .stream()
        .map(entry -> {
          Map<String, Object> item = new HashMap<>();
          item.put("name", entry.getKey());
          item.put("quantity", entry.getValue());
          return item;
        })
        .toList();
  }

}
