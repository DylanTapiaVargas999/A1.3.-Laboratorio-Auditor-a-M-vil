package com.sonyericsson.music.artdecoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.sonyericsson.music.common.BitmapUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.GawUtils;
import com.sonyericsson.music.common.IOUtils;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.ThreadingUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class ArtDecoder {
    private static final int DEFAULT_MEMORY_HEAP_CACHE_SIZE = 4194304;
    private static final int DISC_CACHE_SIZE = 20971520;
    private static final String DOWNLOAD_AUTHORITY = "download";
    private static final String MEDIA_STORE_AUTHORITY = "media";
    private static DiskCache sDiskCache;
    private static ThreadPoolExecutor sExecutor;
    private static int sInitCounter;
    private static BitmapMemoryCache sMemoryCache;
    private final WeakReference<Context> mContext;
    private final ThreadPoolExecutor mPreProcessExecutor;
    private final boolean mResultsInMainThread;

    /* loaded from: classes.dex */
    public static abstract class CachingColorOnDecodedListener extends OnDecodedListener {
        protected final Uri mBitmapUri;
        protected volatile Integer mCachedColor;
        protected final Context mContext;
        protected final int mHashCode;
        protected final boolean mIsColorCached;

        public CachingColorOnDecodedListener(Uri uri, int i, Context context) {
            if (uri == null) {
                throw new IllegalArgumentException("bitmapUri must not be null.");
            }
            this.mBitmapUri = uri;
            this.mHashCode = i;
            this.mContext = context.getApplicationContext();
            this.mCachedColor = PaletteUtils.getColorPick(uri, i);
            this.mIsColorCached = this.mCachedColor != null;
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public void onDecoded(Bitmap bitmap) {
            if (this.mCachedColor != null) {
                PaletteUtils.addColorPick(this.mBitmapUri, this.mHashCode, this.mCachedColor.intValue());
            }
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public Bitmap preProcess(Bitmap bitmap) {
            if (!this.mIsColorCached) {
                this.mCachedColor = Integer.valueOf(PaletteUtils.getBackgroundColor(bitmap, this.mContext));
            }
            return super.preProcess(bitmap);
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public boolean preProcessSynchronous(Bitmap bitmap) {
            super.preProcessSynchronous(bitmap);
            return this.mIsColorCached;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class OnDecodedListener {
        public abstract void onDecoded(Bitmap bitmap);

        public Bitmap preProcess(Bitmap bitmap) {
            return bitmap;
        }

        public boolean preProcessSynchronous(Bitmap bitmap) {
            return true;
        }
    }

    public ArtDecoder(Context context) {
        this(context, true);
    }

    public ArtDecoder(Context context, boolean z) {
        this.mPreProcessExecutor = new ThreadPoolExecutor(0, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardOldestPolicy());
        if (context == null) {
            throw new IllegalArgumentException("parent must not be null");
        }
        this.mContext = new WeakReference<>(context);
        this.mResultsInMainThread = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callOnDecodedMain(final Bitmap bitmap, final OnDecodedListener onDecodedListener) {
        onUiThread(new Runnable() { // from class: com.sonyericsson.music.artdecoder.ArtDecoder.5
            @Override // java.lang.Runnable
            public void run() {
                onDecodedListener.onDecoded(bitmap);
            }
        });
    }

    public static void clearDefaultCache() {
        DiskCache diskCache = sDiskCache;
        if (diskCache != null) {
            diskCache.evictAll();
        }
        BitmapMemoryCache bitmapMemoryCache = sMemoryCache;
        if (bitmapMemoryCache != null) {
            bitmapMemoryCache.evictAll();
        }
    }

    public static synchronized void deinit() {
        ThreadPoolExecutor threadPoolExecutor;
        synchronized (ArtDecoder.class) {
            int i = sInitCounter - 1;
            sInitCounter = i;
            if (i == 0 && (threadPoolExecutor = sExecutor) != null) {
                threadPoolExecutor.shutdownNow();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap getBitmapFromSource(Uri uri, int i, Context context, Rect rect, boolean z) {
        InputStream inputStream;
        byte[] bArr;
        if (context == null) {
            return null;
        }
        try {
            String scheme = uri.getScheme();
            if (FirebaseConstants.EventParams.LANDINGPAGE_CONTENT.equals(scheme)) {
                inputStream = context.getContentResolver().openInputStream(uri);
            } else {
                if (!"http".equals(scheme) && !"https".equals(scheme)) {
                    inputStream = null;
                }
                URLConnection openConnection = new URL(uri.toString()).openConnection();
                openConnection.setUseCaches(false);
                inputStream = openConnection.getInputStream();
            }
            try {
                bArr = IOUtils.readInputStreamFully(inputStream);
            } catch (OutOfMemoryError unused) {
                bArr = null;
            }
            if (bArr != null) {
                if (z && bArr.length > 0) {
                    sDiskCache.put(i, bArr);
                }
                return BitmapUtils.decodeBitmap(bArr, rect);
            }
            return null;
        } catch (IOException unused2) {
            IOUtils.closeQuietly(null);
            return null;
        } catch (IllegalStateException unused3) {
            IOUtils.closeQuietly(null);
            return null;
        } catch (SecurityException e) {
            IOUtils.closeQuietly(null);
            String str = Build.TYPE;
            if (str.equalsIgnoreCase("eng") || str.equalsIgnoreCase("userdebug")) {
                throw new SecurityException(e.getMessage());
            }
            return null;
        } catch (Exception e2) {
            IOUtils.closeQuietly(null);
            String str2 = Build.TYPE;
            if (str2.equalsIgnoreCase("eng") || str2.equalsIgnoreCase("userdebug")) {
                throw new RuntimeException(e2.getMessage());
            }
            return null;
        }
    }

    public static synchronized void init(Context context, boolean z) {
        synchronized (ArtDecoder.class) {
            int i = sInitCounter;
            sInitCounter = i + 1;
            if (i == 0) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 10L, TimeUnit.SECONDS, new BlockingStack());
                sExecutor = threadPoolExecutor;
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                sExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardOldestPolicy());
                sDiskCache = new DiskCache(context, DISC_CACHE_SIZE, z);
                long maxMemory = Runtime.getRuntime().maxMemory();
                sMemoryCache = new BitmapMemoryCache(maxMemory < Long.MAX_VALUE ? (int) (maxMemory * 0.1d) : DEFAULT_MEMORY_HEAP_CACHE_SIZE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onImageRetrieveFail(final OnDecodedListener onDecodedListener) {
        onUiThread(new Runnable() { // from class: com.sonyericsson.music.artdecoder.ArtDecoder.4
            @Override // java.lang.Runnable
            public void run() {
                onDecodedListener.onDecoded(null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onImageRetrieveSuccess(final Bitmap bitmap, final OnDecodedListener onDecodedListener) {
        Bitmap bitmap2;
        if (bitmap == null) {
            bitmap2 = null;
        } else if (!onDecodedListener.preProcessSynchronous(bitmap) && ThreadingUtils.isMain()) {
            this.mPreProcessExecutor.execute(new Runnable() { // from class: com.sonyericsson.music.artdecoder.ArtDecoder.3
                @Override // java.lang.Runnable
                public void run() {
                    ArtDecoder.this.callOnDecodedMain(onDecodedListener.preProcess(bitmap), onDecodedListener);
                }
            });
            return false;
        } else {
            bitmap2 = onDecodedListener.preProcess(bitmap);
        }
        callOnDecodedMain(bitmap2, onDecodedListener);
        return true;
    }

    private void onUiThread(Runnable runnable) {
        if (!this.mResultsInMainThread || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
            return;
        }
        Context context = this.mContext.get();
        if (context != null) {
            new Handler(context.getMainLooper()).post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean useDiskCacheForUri(String str) {
        Uri parse = Uri.parse(str);
        if (FirebaseConstants.EventParams.LANDINGPAGE_CONTENT.equals(parse.getScheme())) {
            return (MEDIA_STORE_AUTHORITY.equals(parse.getAuthority()) || "download".equals(parse.getAuthority()) || MusicInfoStore.AUTHORITY.equals(parse.getAuthority())) ? false : true;
        }
        return true;
    }

    public void destroy() {
        this.mContext.clear();
        this.mPreProcessExecutor.shutdownNow();
    }

    public boolean isDestroyed() {
        return this.mContext.get() == null;
    }

    public boolean load(String str, int i, int i2, int i3, OnDecodedListener onDecodedListener) {
        return load(str, i, i2, i3, null, onDecodedListener);
    }

    public boolean load(final String str, int i, int i2, int i3, final String str2, final OnDecodedListener onDecodedListener) {
        if (str == null) {
            onImageRetrieveFail(onDecodedListener);
            return true;
        } else if (onDecodedListener != null) {
            final Rect rect = new Rect(0, 0, Math.max(1, i2), Math.max(1, i3));
            final int hashCode = str.hashCode() + (i * 31);
            final int makeHash = BitmapMemoryCache.makeHash(hashCode, rect);
            Bitmap bitmap = sMemoryCache.get(Integer.valueOf(makeHash));
            if (bitmap != null) {
                return onImageRetrieveSuccess(bitmap, onDecodedListener);
            }
            sExecutor.execute(new Runnable() { // from class: com.sonyericsson.music.artdecoder.ArtDecoder.2
                @Override // java.lang.Runnable
                public void run() {
                    String str3;
                    boolean useDiskCacheForUri = ArtDecoder.useDiskCacheForUri(str);
                    Bitmap decodeBitmap = useDiskCacheForUri ? BitmapUtils.decodeBitmap(ArtDecoder.sDiskCache.get(hashCode), rect) : null;
                    Context context = (Context) ArtDecoder.this.mContext.get();
                    if (decodeBitmap == null && context != null) {
                        Uri parse = Uri.parse(str);
                        boolean isMediaStoreUri = DBUtils.isMediaStoreUri(parse);
                        boolean isMediaExtraStoreUri = DBUtils.isMediaExtraStoreUri(parse);
                        boolean isMusicInfoStoreUri = DBUtils.isMusicInfoStoreUri(parse);
                        boolean isUriCloudFileType = DBUtils.isUriCloudFileType(parse);
                        boolean z = false;
                        boolean z2 = !(isMediaStoreUri || isMediaExtraStoreUri || isMusicInfoStoreUri) || isUriCloudFileType;
                        boolean z3 = isMediaStoreUri && PermissionUtils.isReadStoragePermissionGranted(context);
                        if (isMusicInfoStoreUri && !isUriCloudFileType && PermissionUtils.isReadStoragePermissionGranted(context)) {
                            z = true;
                        }
                        if (z2 || z3 || z) {
                            decodeBitmap = ArtDecoder.getBitmapFromSource(parse, hashCode, context, rect, useDiskCacheForUri);
                        }
                    }
                    if (decodeBitmap == null && (str3 = str2) != null) {
                        decodeBitmap = GawUtils.generateArtwork(str3, rect.width());
                    }
                    if (decodeBitmap == null) {
                        ArtDecoder.this.onImageRetrieveFail(onDecodedListener);
                        return;
                    }
                    ArtDecoder.sMemoryCache.put(Integer.valueOf(makeHash), decodeBitmap);
                    ArtDecoder.this.onImageRetrieveSuccess(decodeBitmap, onDecodedListener);
                }
            });
            return false;
        } else {
            throw new IllegalArgumentException("OnDecodedListener must not be null");
        }
    }

    public void loadIntoFixedSizeImageViewWithGaw(ImageView imageView, Uri uri, String str, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        int i;
        int i2;
        if (uri == null) {
            imageView.setImageDrawable(bitmapDrawable2);
            return;
        }
        final WeakReference weakReference = new WeakReference(imageView);
        final String uri2 = uri.toString();
        imageView.setTag(uri2);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null || (i = layoutParams.width) < 0 || (i2 = layoutParams.height) < 0) {
            imageView.setImageDrawable(bitmapDrawable2);
        } else if (load(uri2, 0, i, i2, str, new OnDecodedListener() { // from class: com.sonyericsson.music.artdecoder.ArtDecoder.1
            @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
            public void onDecoded(Bitmap bitmap) {
                String str2;
                ImageView imageView2 = (ImageView) weakReference.get();
                if (imageView2 == null || (str2 = (String) imageView2.getTag()) == null || !str2.equals(uri2)) {
                    return;
                }
                imageView2.setImageBitmap(bitmap);
            }
        })) {
        } else {
            imageView.setImageDrawable(bitmapDrawable);
        }
    }
}
