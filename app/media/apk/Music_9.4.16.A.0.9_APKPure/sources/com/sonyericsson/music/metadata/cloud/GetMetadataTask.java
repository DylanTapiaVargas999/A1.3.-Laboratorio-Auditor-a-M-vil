package com.sonyericsson.music.metadata.cloud;

import android.content.Context;
import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class GetMetadataTask extends AsyncTask<Void, Void, Void> {
    private static final CloudSyncExecutor CLOUD_SYNC_EXECUTOR = new CloudSyncExecutor();
    private final int mAccountId;
    private final Context mAppContext;
    private final String mFolderId;
    private final int mServiceId;

    /* loaded from: classes.dex */
    private static class CloudSyncExecutor implements Executor {
        Runnable mActive;
        final ArrayDeque<Runnable> mTasks;

        private CloudSyncExecutor() {
            this.mTasks = new ArrayDeque<>();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.mTasks.offer(new Runnable() { // from class: com.sonyericsson.music.metadata.cloud.GetMetadataTask.CloudSyncExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        CloudSyncExecutor.this.scheduleNext();
                    }
                }
            });
            if (this.mActive == null) {
                scheduleNext();
            }
        }

        protected synchronized void scheduleNext() {
            Runnable poll = this.mTasks.poll();
            this.mActive = poll;
            if (poll != null) {
                AsyncTask.THREAD_POOL_EXECUTOR.execute(poll);
            }
        }
    }

    private GetMetadataTask(Context context, String str, int i, int i2) {
        this.mAppContext = context.getApplicationContext();
        this.mFolderId = str;
        this.mAccountId = i;
        this.mServiceId = i2;
    }

    public static void start(Context context, String str, int i, int i2) {
        new GetMetadataTask(context, str, i, i2).executeOnExecutor(CLOUD_SYNC_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... voidArr) {
        if (this.mServiceId != 1) {
            return null;
        }
        GoogleDrive.fetchAndUpdateMetadataForFolder(this.mAppContext, this.mAccountId, this.mFolderId);
        return null;
    }
}
