package com.sonyericsson.music.datacollection.firebase;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class FirebaseAnalyticsProvider extends ContentProvider {
    private Context mAppContext;

    /* loaded from: classes.dex */
    public static class Extras {
        public static final String USER_PROPERTY_NAME = "user-property-name";
        public static final String USER_PROPERTY_VALUE = "user-property-value";

        private Extras() {
        }
    }

    /* loaded from: classes.dex */
    public static class Methods {
        public static final String LOG_EVENT = "log-event";
        public static final String PROVIDER_CHECK = "provider_check";
        public static final String SET_USER_PROPERTY = "set-user-property";

        private Methods() {
        }
    }

    public static Uri getUri(Context context) {
        return Uri.parse("content://" + context.getString(R.string.firebase_analytics_provider));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 850634449:
                if (str.equals(Methods.LOG_EVENT)) {
                    c = 0;
                    break;
                }
                break;
            case 1305105722:
                if (str.equals(Methods.PROVIDER_CHECK)) {
                    c = 1;
                    break;
                }
                break;
            case 2025284460:
                if (str.equals(Methods.SET_USER_PROPERTY)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                FirebaseHelper.logEvent(this.mAppContext, str2, bundle);
                return bundle2;
            case 1:
                break;
            case 2:
                if (bundle != null) {
                    FirebaseHelper.setUserProperty(this.mAppContext, bundle.getString(Extras.USER_PROPERTY_NAME), bundle.getString(Extras.USER_PROPERTY_VALUE));
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mAppContext = getContext().getApplicationContext();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
