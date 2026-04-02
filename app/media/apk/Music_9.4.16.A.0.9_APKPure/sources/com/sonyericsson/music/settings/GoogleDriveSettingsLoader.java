package com.sonyericsson.music.settings;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.loader.content.CursorLoader;
import com.sonyericsson.music.R;
import com.sonyericsson.music.authentication.GoogleProfile;
import com.sonyericsson.music.common.SettingsProviderWrapper;
/* loaded from: classes.dex */
public class GoogleDriveSettingsLoader extends CursorLoader {
    public static final String COLUMN_ACCOUNT_NAME = "account_name";
    public static final String COLUMN_DOWNLOAD_CONNECTION = "download_connection";
    public static final String COLUMN_IS_SIGNED_IN = "is_signed_in";

    public GoogleDriveSettingsLoader(Context context) {
        super(context);
    }

    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Context context = getContext();
        String string = context.getString(R.string.pref_key_music_settings_google_drive_download_connection);
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{COLUMN_DOWNLOAD_CONNECTION, COLUMN_ACCOUNT_NAME, COLUMN_IS_SIGNED_IN});
        GoogleProfile googleProfile = GoogleProfile.get(context);
        matrixCursor.addRow(new Object[]{Integer.valueOf(SettingsProviderWrapper.get(context, string, 100)), googleProfile.getAccountName(), Integer.valueOf(googleProfile.isSignedIn() ? 1 : 0)});
        return matrixCursor;
    }
}
