package com.sonyericsson.music.landingpage;

import android.content.Context;
import android.net.Uri;
import com.sonyericsson.music.common.ArtObservingBackgroundLoader;
/* loaded from: classes.dex */
class CategoryLoader extends ArtObservingBackgroundLoader {
    private final int mUpperLimit;

    public CategoryLoader(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, boolean z, String str3) {
        this(context, uri, strArr, str, strArr2, str2, z, str3, -1);
    }

    public CategoryLoader(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, boolean z, String str3, int i) {
        super(context, uri, strArr, str, strArr2, str2, z, str3);
        this.mUpperLimit = i;
    }

    public int getUpperLimit() {
        return this.mUpperLimit;
    }

    @Override // com.sonyericsson.music.common.ArtObservingBackgroundLoader
    public void playlistArtChanged(Uri uri) {
        super.playlistArtChanged(uri);
        LandingPageArtUriCache.getInstance().removeFromCache(uri);
    }
}
