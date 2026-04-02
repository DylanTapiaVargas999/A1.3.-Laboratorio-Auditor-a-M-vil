package w0;

import android.content.Context;
import android.os.AsyncTask;
import android.os.storage.StorageManager;
/* loaded from: classes.dex */
public final class e {
    public static void a(Context context, ru.zdevs.zarchiver.a aVar) {
        aVar.f2059a = new d(aVar);
        ((StorageManager) context.getSystemService("storage")).registerStorageVolumeCallback(AsyncTask.THREAD_POOL_EXECUTOR, (StorageManager.StorageVolumeCallback) aVar.f2059a);
    }
}
