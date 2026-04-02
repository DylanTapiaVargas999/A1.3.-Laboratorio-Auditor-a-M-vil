package com.sonyericsson.music.artdecoder;

import android.content.Context;
import android.text.TextUtils;
import com.sonyericsson.music.artdecoder.FileSizeLruCache;
import com.sonyericsson.music.common.IOUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
/* loaded from: classes.dex */
public class DiskCache implements FileSizeLruCache.FileSizeLruCacheListener {
    private static final long CACHE_REINITIALIZATION_INTERVAL = 86400000;
    private static final long MILLISECONDS_UNTIL_AUTO_EVICTION = 604800000;
    private static final String SERVICE_CACHE_DIR = "/service_cache/";
    private static final String UI_CACHE_DIR = "/cache/";
    private final Context mAppContext;
    private long mInitializedDate;
    private final boolean mIsServiceProcess;
    private FileSizeLruCache mLruCache;
    private final int mMaxSize;

    public DiskCache(Context context, int i, boolean z) {
        this.mAppContext = context.getApplicationContext();
        this.mMaxSize = i;
        this.mLruCache = new FileSizeLruCache(i, this);
        this.mIsServiceProcess = z;
    }

    private String getCachePath() {
        Context context;
        String str;
        try {
            if (this.mIsServiceProcess) {
                context = this.mAppContext;
                str = SERVICE_CACHE_DIR;
            } else {
                context = this.mAppContext;
                str = UI_CACHE_DIR;
            }
            File externalFilesDir = context.getExternalFilesDir(str);
            if (externalFilesDir == null) {
                return null;
            }
            return externalFilesDir.getPath();
        } catch (NullPointerException unused) {
            return null;
        }
    }

    private synchronized File initAsNeeded() {
        File file;
        try {
            String cachePath = getCachePath();
            file = !TextUtils.isEmpty(cachePath) ? new File(cachePath) : null;
            if (file != null) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = this.mInitializedDate;
                if (currentTimeMillis > CACHE_REINITIALIZATION_INTERVAL + j || currentTimeMillis < j) {
                    this.mInitializedDate = currentTimeMillis;
                    this.mLruCache = new FileSizeLruCache(this.mMaxSize, this);
                    file.mkdirs();
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        Arrays.sort(listFiles, new Comparator<File>() { // from class: com.sonyericsson.music.artdecoder.DiskCache.1
                            @Override // java.util.Comparator
                            public int compare(File file2, File file3) {
                                return Long.valueOf(file2 == null ? 0L : file2.lastModified()).compareTo(Long.valueOf(file3 != null ? file3.lastModified() : 0L));
                            }
                        });
                        for (File file2 : listFiles) {
                            try {
                                if (file2.isDirectory()) {
                                    IOUtils.deleteRecursive(file2);
                                } else {
                                    if (currentTimeMillis <= file2.lastModified() + MILLISECONDS_UNTIL_AUTO_EVICTION && currentTimeMillis >= file2.lastModified()) {
                                        this.mLruCache.put(Integer.valueOf(Integer.parseInt(file2.getName())), Integer.valueOf((int) file2.length()));
                                    }
                                    file2.delete();
                                }
                            } catch (NumberFormatException unused) {
                                file2.delete();
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return file;
    }

    public synchronized void evictAll() {
        initAsNeeded();
        this.mLruCache.evictAll();
    }

    public synchronized byte[] get(int i) {
        File initAsNeeded = initAsNeeded();
        if (initAsNeeded != null) {
            this.mLruCache.get(Integer.valueOf(i));
            File file = new File(initAsNeeded, Integer.toString(i));
            file.setLastModified(System.currentTimeMillis());
            return IOUtils.readFileFully(file);
        }
        return null;
    }

    @Override // com.sonyericsson.music.artdecoder.FileSizeLruCache.FileSizeLruCacheListener
    public synchronized void onEntryRemoved(boolean z, Integer num, Integer num2, Integer num3) {
        if (z || num3 == null) {
            String cachePath = getCachePath();
            if (!TextUtils.isEmpty(cachePath)) {
                new File(cachePath, num.toString()).delete();
            }
        }
    }

    public synchronized void put(int i, byte[] bArr) {
        File initAsNeeded = initAsNeeded();
        if (initAsNeeded != null) {
            this.mLruCache.put(Integer.valueOf(i), Integer.valueOf(bArr.length));
            IOUtils.writeFileFully(new File(initAsNeeded, Integer.toString(i)), bArr);
        }
    }
}
