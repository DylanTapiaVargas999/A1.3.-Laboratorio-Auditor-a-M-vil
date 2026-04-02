package com.sonyericsson.music.common;

import android.content.Context;
import android.os.AsyncTask;
import com.sonyericsson.music.RetainManager;
/* loaded from: classes.dex */
public abstract class RetainedAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    protected Context mAppContext;
    protected Result mResult;
    protected final String mRetainKey;
    protected RetainedAsyncTaskState mState = RetainedAsyncTaskState.NOT_STARTED_STATE;

    /* loaded from: classes.dex */
    public enum RetainedAsyncTaskState {
        NOT_STARTED_STATE,
        BACKGROUND_JOB_IN_PROGRESS_STATE,
        BACKGROUND_JOB_DONE_STATE,
        PROCESSED_RESULT_STATE
    }

    public RetainedAsyncTask(Context context, String str) {
        this.mAppContext = context.getApplicationContext();
        this.mRetainKey = str;
    }

    public void cancelAndRemoveTask() {
        cancel(true);
        removeTask();
    }

    @Override // android.os.AsyncTask
    protected Result doInBackground(Params... paramsArr) {
        synchronized (this) {
            this.mState = RetainedAsyncTaskState.BACKGROUND_JOB_IN_PROGRESS_STATE;
        }
        return doTaskInBackground(paramsArr);
    }

    protected abstract Result doTaskInBackground(Params... paramsArr);

    public Result getResult() {
        return this.mResult;
    }

    public String getRetainKey() {
        return this.mRetainKey;
    }

    public RetainedAsyncTaskState getState() {
        RetainedAsyncTaskState retainedAsyncTaskState;
        synchronized (this) {
            retainedAsyncTaskState = this.mState;
        }
        return retainedAsyncTaskState;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled(Result result) {
        this.mResult = result;
        this.mState = RetainedAsyncTaskState.BACKGROUND_JOB_DONE_STATE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Result result) {
        this.mResult = result;
        this.mState = RetainedAsyncTaskState.BACKGROUND_JOB_DONE_STATE;
        processResult();
    }

    public void processResult() {
        if (isCancelled()) {
            return;
        }
        boolean processTaskResult = processTaskResult();
        this.mState = RetainedAsyncTaskState.PROCESSED_RESULT_STATE;
        if (processTaskResult) {
            removeTask();
        }
    }

    protected abstract boolean processTaskResult();

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeTask() {
        RetainManager.getInstance().remove(this.mRetainKey);
    }
}
