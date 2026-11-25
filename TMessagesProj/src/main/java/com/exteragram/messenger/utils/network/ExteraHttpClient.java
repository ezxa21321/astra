package com.exteragram.messenger.utils.network;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/** Shared HTTP client for optional player providers. */
public final class ExteraHttpClient {
    public static final ExteraHttpClient INSTANCE = new ExteraHttpClient();
    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .build();
    private ExteraHttpClient() { }
    public OkHttpClient getClient() { return client; }
}
