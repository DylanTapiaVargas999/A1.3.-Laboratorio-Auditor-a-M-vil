package com.sonyericsson.music.common;

import android.content.Context;
import com.sonyericsson.music.common.RetainedAsyncTask;
/* loaded from: classes.dex */
public class ListenerBasedRetainedAsyncTask<Params, Progress, Result> extends RetainedAsyncTask<Params, Progress, Result> {
    protected RetainedAsyncTaskListener mListener;
    boolean mResultReturned;

    /* loaded from: classes.dex */
    public interface RetainedAsyncTaskListener {
        void onTaskDone(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask, Object obj);

        void onTaskPreExecute(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask);
    }

    public ListenerBasedRetainedAsyncTask(Context context, String str) {
        super(context, str);
        this.mResultReturned = false;
    }

    private void returnResultToListener() {
        if (this.mListener == null || this.mAppContext == null || this.mResultReturned || getState() != RetainedAsyncTask.RetainedAsyncTaskState.PROCESSED_RESULT_STATE) {
            return;
        }
        this.mListener.onTaskDone(this, this.mResult);
        this.mResultReturned = true;
        removeTask();
    }

    @Override // com.sonyericsson.music.common.RetainedAsyncTask
    protected Result doTaskInBackground(Params... paramsArr) {
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        RetainedAsyncTaskListener retainedAsyncTaskListener = this.mListener;
        if (retainedAsyncTaskListener != null) {
            retainedAsyncTaskListener.onTaskPreExecute(this);
        }
    }

    @Override // com.sonyericsson.music.common.RetainedAsyncTask
    protected boolean processTaskResult() {
        RetainedAsyncTaskListener retainedAsyncTaskListener = this.mListener;
        if (retainedAsyncTaskListener != null) {
            retainedAsyncTaskListener.onTaskDone(this, this.mResult);
            this.mResultReturned = true;
            return true;
        }
        return false;
    }

    public void setListener(RetainedAsyncTaskListener retainedAsyncTaskListener) {
        this.mListener = retainedAsyncTaskListener;
        returnResultToListener();
    }
}
