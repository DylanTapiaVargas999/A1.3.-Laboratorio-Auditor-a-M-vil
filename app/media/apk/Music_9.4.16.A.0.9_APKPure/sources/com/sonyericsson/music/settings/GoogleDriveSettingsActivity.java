package com.sonyericsson.music.settings;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.sonyericsson.music.BaseSettingsActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ThemedActivity;
import com.sonyericsson.music.authentication.GoogleSignInSignOutActivity;
import com.sonyericsson.music.common.IntentConstants;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.dialogs.GoogleDriveConnectionSettingsDialog;
/* loaded from: classes.dex */
public class GoogleDriveSettingsActivity extends BaseSettingsActivity implements View.OnClickListener, GoogleDriveConnectionSettingsDialog.GoogleDriveConnectionSettingListener, LoaderManager.LoaderCallbacks {
    private static final String KEY_ACCOUNT_NAME = "account_name";
    private static final String KEY_IS_SIGNED_IN = "is_signed_in";
    private static final int REQUEST_CODE_SIGN_OUT = 1;
    private static final int SETTINGS_LOADER = 0;
    public static final String TAG = "GoogleDriveSettingsActivity";
    private String mAccountName;
    private View mGoogleDriveConnection;
    private TextView mGoogleDriveConnectionSubtitle;
    private View mGoogleDriveSignInSignOut;
    private TextView mGoogleDriveSignInSignOutSubtitle;
    private TextView mGoogleDriveSignInSignOutTitle;
    private int mPreferredDownloadConnectionSetting = -1;
    private boolean msIsSignedIn;

    private static void backOutOfGoogleDriveFragment(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(IntentConstants.EXTRA_POP_GOOGLE_DRIVE, true);
        activity.setResult(-1, intent);
    }

    private void destroyLoader() {
        getSupportLoaderManager().destroyLoader(0);
    }

    private static void finishAndLaunchGoogleDrive(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(IntentConstants.EXTRA_LAUNCH_GOOGLE_DRIVE, true);
        activity.setResult(-1, intent);
        activity.finish();
    }

    private void initLoader() {
        getSupportLoaderManager().initLoader(0, null, this);
    }

    private void setGoogleDriveConnectionSettingListener(GoogleDriveConnectionSettingsDialog.GoogleDriveConnectionSettingListener googleDriveConnectionSettingListener) {
        Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(GoogleDriveConnectionSettingsDialog.TAG);
        if (findFragmentByTag == null || !(findFragmentByTag instanceof GoogleDriveConnectionSettingsDialog)) {
            return;
        }
        ((GoogleDriveConnectionSettingsDialog) findFragmentByTag).setGoogleDriveConnectionSettingListener(googleDriveConnectionSettingListener);
    }

    private void signOutFromGoogleDrive() {
        GoogleSignInSignOutActivity.startForResult(this, GoogleSignInSignOutActivity.LaunchAction.SETTINGS_SIGN_OUT, 1);
    }

    private void updateGoogleDriveConnectionSetting(int i) {
        TextView textView;
        int i2;
        if (this.mGoogleDriveConnection != null) {
            if (i == 100) {
                textView = this.mGoogleDriveConnectionSubtitle;
                i2 = R.string.music_settings_download_songs_wifi_subtitle;
            } else if (i != 200) {
                this.mGoogleDriveConnectionSubtitle.setText((CharSequence) null);
                return;
            } else {
                textView = this.mGoogleDriveConnectionSubtitle;
                i2 = R.string.music_settings_download_songs_wifi_mobile_subtitle;
            }
            textView.setText(i2);
        }
    }

    private void updateGoogleDriveSignInSignOutSetting(boolean z, String str) {
        if (this.mGoogleDriveSignInSignOut != null) {
            if (z) {
                this.mGoogleDriveSignInSignOutTitle.setText(R.string.music_settings_sign_out_title);
                this.mGoogleDriveSignInSignOutSubtitle.setText(str);
                return;
            }
            this.mGoogleDriveSignInSignOutTitle.setText(R.string.music_settings_sign_in_title);
            this.mGoogleDriveSignInSignOutSubtitle.setText(R.string.music_settings_google_drive_sign_in_subtitle);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            backOutOfGoogleDriveFragment(this);
            this.msIsSignedIn = false;
            getSupportLoaderManager().restartLoader(0, null, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.preferred_download_connection_group) {
            if (isFinishing()) {
                return;
            }
            GoogleDriveConnectionSettingsDialog newInstance = GoogleDriveConnectionSettingsDialog.newInstance(this.mPreferredDownloadConnectionSetting);
            newInstance.setGoogleDriveConnectionSettingListener(this);
            newInstance.show(getSupportFragmentManager(), GoogleDriveConnectionSettingsDialog.TAG);
        } else if (id == R.id.signin_signout_group) {
            if (!this.msIsSignedIn) {
                finishAndLaunchGoogleDrive(this);
            } else if (isFinishing()) {
            } else {
                signOutFromGoogleDrive();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.BaseSettingsActivity, com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        inflateLayout(R.layout.google_drive_settings);
        View findViewById = findViewById(R.id.preferred_download_connection_group);
        this.mGoogleDriveConnection = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = findViewById(R.id.signin_signout_group);
        this.mGoogleDriveSignInSignOut = findViewById2;
        findViewById2.setOnClickListener(this);
        this.mGoogleDriveConnectionSubtitle = (TextView) findViewById(R.id.preferred_download_connection_text2);
        this.mGoogleDriveSignInSignOutTitle = (TextView) findViewById(R.id.signin_signout_text1);
        this.mGoogleDriveSignInSignOutSubtitle = (TextView) findViewById(R.id.signin_signout_text2);
        int secondaryText = ThemeColor.secondaryText(this);
        this.mGoogleDriveConnectionSubtitle.setTextColor(secondaryText);
        this.mGoogleDriveSignInSignOutSubtitle.setTextColor(secondaryText);
        if (bundle != null) {
            this.msIsSignedIn = bundle.getBoolean("is_signed_in");
            this.mAccountName = bundle.getString("account_name");
        }
        updateGoogleDriveConnectionSetting(-1);
        updateGoogleDriveSignInSignOutSetting(this.msIsSignedIn, this.mAccountName);
        setGoogleDriveConnectionSettingListener(this);
        initLoader();
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        return new GoogleDriveSettingsLoader(getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        setGoogleDriveConnectionSettingListener(null);
        destroyLoader();
        super.onDestroy();
    }

    @Override // com.sonyericsson.music.dialogs.GoogleDriveConnectionSettingsDialog.GoogleDriveConnectionSettingListener
    public void onGoogleDriveConnectionSet() {
        getSupportLoaderManager().restartLoader(0, null, this);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        if (cursor == null || !cursor.moveToFirst()) {
            return;
        }
        this.mPreferredDownloadConnectionSetting = cursor.getInt(cursor.getColumnIndex(GoogleDriveSettingsLoader.COLUMN_DOWNLOAD_CONNECTION));
        this.msIsSignedIn = cursor.getInt(cursor.getColumnIndex("is_signed_in")) == 1;
        this.mAccountName = cursor.getString(cursor.getColumnIndex("account_name"));
        updateGoogleDriveConnectionSetting(this.mPreferredDownloadConnectionSetting);
        updateGoogleDriveSignInSignOutSetting(this.msIsSignedIn, this.mAccountName);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        View view = this.mGoogleDriveConnection;
        if (view != null) {
            view.setOnClickListener(null);
        }
        View view2 = this.mGoogleDriveSignInSignOut;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        View view = this.mGoogleDriveConnection;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view2 = this.mGoogleDriveSignInSignOut;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_signed_in", this.msIsSignedIn);
        bundle.putString("account_name", this.mAccountName);
    }

    @Override // com.sonyericsson.music.BaseSettingsActivity, com.sonyericsson.music.ThemedActivity
    protected ThemedActivity.Theme provideTheme() {
        return ThemedActivity.Theme.SETTINGS;
    }
}
