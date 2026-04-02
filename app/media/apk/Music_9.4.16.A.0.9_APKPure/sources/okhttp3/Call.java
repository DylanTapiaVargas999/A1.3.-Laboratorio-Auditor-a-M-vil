package okhttp3;

import okio.Timeout;
/* loaded from: classes2.dex */
public interface Call extends Cloneable {

    /* loaded from: classes2.dex */
    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    void enqueue(Callback callback);

    Response execute();

    boolean isCanceled();

    Request request();

    Timeout timeout();
}
