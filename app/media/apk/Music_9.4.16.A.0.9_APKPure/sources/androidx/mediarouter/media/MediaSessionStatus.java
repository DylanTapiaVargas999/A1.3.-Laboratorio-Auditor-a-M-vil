package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.util.TimeUtils;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
/* loaded from: classes.dex */
public final class MediaSessionStatus {
    final Bundle mBundle;

    /* loaded from: classes.dex */
    public static final class Builder {
        private final Bundle mBundle = new Bundle();

        public Builder(int i) {
            setTimestamp(SystemClock.elapsedRealtime());
            setSessionState(i);
        }

        public MediaSessionStatus build() {
            return new MediaSessionStatus(this.mBundle);
        }

        public Builder setSessionState(int i) {
            this.mBundle.putInt("sessionState", i);
            return this;
        }

        public Builder setTimestamp(long j) {
            this.mBundle.putLong(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP, j);
            return this;
        }
    }

    MediaSessionStatus(Bundle bundle) {
        this.mBundle = bundle;
    }

    public static MediaSessionStatus fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new MediaSessionStatus(bundle);
        }
        return null;
    }

    private static String sessionStateToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? Integer.toString(i) : "invalidated" : "ended" : "active";
    }

    public Bundle asBundle() {
        return this.mBundle;
    }

    public Bundle getExtras() {
        return this.mBundle.getBundle("extras");
    }

    public int getSessionState() {
        return this.mBundle.getInt("sessionState", 2);
    }

    public long getTimestamp() {
        return this.mBundle.getLong(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP);
    }

    public boolean isQueuePaused() {
        return this.mBundle.getBoolean("queuePaused");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MediaSessionStatus{ ");
        sb.append("timestamp=");
        TimeUtils.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), sb);
        sb.append(" ms ago");
        sb.append(", sessionState=");
        sb.append(sessionStateToString(getSessionState()));
        sb.append(", queuePaused=");
        sb.append(isQueuePaused());
        sb.append(", extras=");
        sb.append(getExtras());
        sb.append(" }");
        return sb.toString();
    }
}
