package com.eu.habbo.phbcommands.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RoomCacheManager {

    private static RoomCacheManager instance;
    private static final Object monitor = new Object();
    private final Map<String, Object> cache = Collections.synchronizedMap(new HashMap<String, Object>());

    private RoomCacheManager() {
    }

    public void put(String cacheKey, Object value) {
        cache.put(cacheKey, value);
    }

    public Object get(String cacheKey) {
        return cache.get(cacheKey);
    }

    public void clear(String cacheKey) {
        cache.put(cacheKey, null);
    }

    public void clear() {
        cache.clear();
    }

    public static RoomCacheManager getInstance() {
        if (instance == null) {
            synchronized (monitor) {
                if (instance == null) {
                    instance = new RoomCacheManager();
                }
            }
        }
        return instance;
    }

}