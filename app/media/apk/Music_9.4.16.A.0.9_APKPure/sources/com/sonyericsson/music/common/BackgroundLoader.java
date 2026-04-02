package com.sonyericsson.music.common;

import android.content.Context;
import androidx.loader.content.AsyncTaskLoader;
/* loaded from: classes.dex */
public abstract class BackgroundLoader<D> extends AsyncTaskLoader {
    private D mData;

    public BackgroundLoader(Context context) {
        super(context);
    }

    public abstract void close(D d);

    @Override // androidx.loader.content.Loader
    public void deliverResult(D d) {
        if (isReset()) {
            if (d != null) {
                close(d);
                return;
            }
            return;
        }
        D d2 = this.mData;
        this.mData = d;
        if (isStarted()) {
            super.deliverResult(packageResult(d));
        }
        if (d2 != null && d2 != d) {
            close(d2);
        }
        commitContentChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public D getCachedData() {
        return this.mData;
    }

    public boolean isClosed(D d) {
        return false;
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public abstract D loadInBackground();

    @Override // androidx.loader.content.AsyncTaskLoader
    public void onCanceled(D d) {
        if (d != null) {
            close(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
        onStopLoading();
        D d = this.mData;
        if (d != null) {
            close(d);
        }
        this.mData = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        if (useTestStaledataExceptionFixCode() && isClosed(this.mData)) {
            this.mData = null;
        }
        D d = this.mData;
        if (d != null) {
            deliverResult(d);
        }
        if (takeContentChanged() || this.mData == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        rollbackContentChanged();
        cancelLoad();
    }

    protected D packageResult(D d) {
        return d;
    }

    protected void redeliverResult() {
        deliverResult(this.mData);
    }

    protected boolean useTestStaledataExceptionFixCode() {
        return false;
    }
}
