package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.util.TimeUtils;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
/* loaded from: classes.dex */
public final class MediaItemStatus {
    final Bundle mBundle;

    /* loaded from: classes.dex */
    public static final class Builder {
        private final Bundle mBundle = new Bundle();

        public Builder(int i) {
            setTimestamp(SystemClock.elapsedRealtime());
            setPlaybackState(i);
        }

        public MediaItemStatus build() {
            return new MediaItemStatus(this.mBundle);
        }

        public Builder setContentDuration(long j) {
            this.mBundle.putLong("contentDuration", j);
            return this;
        }

        public Builder setContentPosition(long j) {
            this.mBundle.putLong("contentPosition", j);
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            if (bundle == null) {
                this.mBundle.putBundle("extras", null);
            } else {
                this.mBundle.putBundle("extras", new Bundle(bundle));
            }
            return this;
        }

        public Builder setPlaybackState(int i) {
            this.mBundle.putInt("playbackState", i);
            return this;
        }

        public Builder setTimestamp(long j) {
            this.mBundle.putLong(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP, j);
            return this;
        }
    }

    MediaItemStatus(Bundle bundle) {
        this.mBundle = bundle;
    }

    public static MediaItemStatus fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new MediaItemStatus(bundle);
        }
        return null;
    }

    private static String playbackStateToString(int i) {
        switch (i) {
            case 0:
                return "pending";
            case 1:
                return "playing";
            case 2:
                return "paused";
            case 3:
                return "buffering";
            case 4:
                return "finished";
            case 5:
                return "canceled";
            case 6:
                return "invalidated";
            case 7:
                return "error";
            default:
                return Integer.toString(i);
        }
    }

    public Bundle asBundle() {
        return this.mBundle;
    }

    public long getContentDuration() {
        return this.mBundle.getLong("contentDuration", -1L);
    }

    public long getContentPosition() {
        return this.mBundle.getLong("contentPosition", -1L);
    }

    public Bundle getExtras() {
        return this.mBundle.getBundle("extras");
    }

    public int getPlaybackState() {
        return this.mBundle.getInt("playbackState", 7);
    }

    public long getTimestamp() {
        return this.mBundle.getLong(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MediaItemStatus{ ");
        sb.append("timestamp=");
        TimeUtils.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), sb);
        sb.append(" ms ago");
        sb.append(", playbackState=");
        sb.append(playbackStateToString(getPlaybackState()));
        sb.append(", contentPosition=");
        sb.append(getContentPosition());
        sb.append(", contentDuration=");
        sb.append(getContentDuration());
        sb.append(", extras=");
        sb.append(getExtras());
        sb.append(" }");
        return sb.toString();
    }
}
