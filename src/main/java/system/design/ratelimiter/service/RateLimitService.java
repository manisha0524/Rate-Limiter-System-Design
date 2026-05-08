package system.design.ratelimiter.service;

import org.springframework.stereotype.Service;
import system.design.ratelimiter.model.RequestInfo;

import java.util.HashMap;
import java.util.Map;

@Service
public class RateLimitService {

    private static final int LIMIT = 5;
    private static final long WINDOW_SIZE = 60*1000;
    private Map<String, RequestInfo> requestMap = new HashMap<>();

    public boolean allowRequest(String userId) {
        long currentTime = System.currentTimeMillis();

        if(requestMap.containsKey(userId)) {
            RequestInfo requestInfo = requestMap.get(userId);
            if(currentTime - requestInfo.getWindowStartTime() >= WINDOW_SIZE) {
                requestInfo.setWindowStartTime(currentTime);
                requestInfo.setRequestCount(1);
            } else {
                if(requestInfo.getRequestCount() >= LIMIT) {
                    return false;
                } else {
                    requestInfo.setRequestCount(requestInfo.getRequestCount() + 1);
                }
            }
        } else {
            requestMap.put(userId, new RequestInfo(currentTime, 1));
        }
        return true;
    }
}
