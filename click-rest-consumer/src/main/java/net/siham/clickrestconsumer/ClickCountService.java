package net.siham.clickrestconsumer;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ClickCountService {
    private final Map<String, Long> clickCounts = new ConcurrentHashMap<>();

    public void updateCount(String userId, Long count) {
        clickCounts.put(userId, count);
    }

    public Map<String, Long> getAllCounts() {
      return clickCounts;
    }



}

