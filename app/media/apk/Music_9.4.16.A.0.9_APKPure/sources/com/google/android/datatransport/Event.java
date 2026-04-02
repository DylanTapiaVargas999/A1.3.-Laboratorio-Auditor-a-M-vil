package com.google.android.datatransport;
/* loaded from: classes.dex */
public abstract class Event {
    public static Event ofData(Object obj) {
        return new AutoValue_Event(null, obj, Priority.DEFAULT, null, null);
    }

    public static Event ofUrgent(Object obj) {
        return new AutoValue_Event(null, obj, Priority.HIGHEST, null, null);
    }

    public abstract Integer getCode();

    public abstract EventContext getEventContext();

    public abstract Object getPayload();

    public abstract Priority getPriority();

    public abstract ProductData getProductData();
}
