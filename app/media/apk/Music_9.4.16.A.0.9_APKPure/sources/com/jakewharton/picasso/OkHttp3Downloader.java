package com.jakewharton.picasso;

import com.squareup.picasso.Downloader;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
/* loaded from: classes.dex */
public final class OkHttp3Downloader implements Downloader {
    private final Cache cache;
    private final Call.Factory client;

    public OkHttp3Downloader(OkHttpClient okHttpClient) {
        this.client = okHttpClient;
        this.cache = okHttpClient.cache();
    }
}
