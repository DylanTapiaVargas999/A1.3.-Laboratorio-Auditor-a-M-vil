package com.sonyericsson.music.common;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class ArtistInfo {
    private final Uri mArtistArtUri;
    private final long mArtistId;
    private final String mArtistName;
    private final Uri mArtistUri;
    private final Uri mTrackUri;

    public ArtistInfo(Context context, String str, long j, Uri uri) {
        this.mArtistName = StringUtils.replaceUnknownArtistWithLocalizedString(context, str);
        this.mArtistId = j;
        this.mTrackUri = uri;
        this.mArtistArtUri = ArtistImageUtils.getArtistArtUri(str);
        this.mArtistUri = ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArtistInfo) {
            ArtistInfo artistInfo = (ArtistInfo) obj;
            return TextUtils.equals(this.mArtistName, artistInfo.getArtistName()) && this.mArtistId == artistInfo.getArtistId();
        }
        return false;
    }

    public Uri getArtistArtUri() {
        return this.mArtistArtUri;
    }

    public long getArtistId() {
        return this.mArtistId;
    }

    public String getArtistName() {
        return this.mArtistName;
    }

    public Uri getArtistUri() {
        return this.mArtistUri;
    }

    public Uri getTrackUri() {
        return this.mTrackUri;
    }

    public int hashCode() {
        return this.mArtistUri.hashCode();
    }
}
