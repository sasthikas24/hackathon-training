
package com.hackathon.cms.content.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.cache.transaction.TransactionAwareCacheManagerProxy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {

        ConcurrentMapCacheManager cacheManager =
                new ConcurrentMapCacheManager(
                        "publishedPosts",
                        "publishedPost",
                        "publishedPostsByCategory",
                        "publishedPostsByTag"
                );

        return new TransactionAwareCacheManagerProxy(cacheManager);
    }
}
