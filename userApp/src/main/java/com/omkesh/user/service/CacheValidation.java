package com.omkesh.user.service;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CacheValidation {

    private final CacheManager cacheManager;

    public CacheValidation(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    public void printCache(String cacheName){
        Cache cache = cacheManager.getCache(cacheName);
        if(cache != null){
            System.out.println("cache contents : ");
            System.out.println(Objects.requireNonNull(cache.getNativeCache()));
        }else {
            System.out.println("no such cache");
        }
    }
}
