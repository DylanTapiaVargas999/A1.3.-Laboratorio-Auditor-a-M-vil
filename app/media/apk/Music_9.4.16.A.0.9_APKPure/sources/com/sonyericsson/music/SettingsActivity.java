package com.sonyericsson.music;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.MenuItem;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.proxyservice.aidl.IMediaPlayback;
/* loaded from: classes.dex */
public class SettingsActivity extends BaseSettingsActivity {
    private boolean mHasServiceBinder;
    IMediaPlayback mMediaPlayback;
    private final ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.sonyericsson.music.SettingsActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (SettingsActivity.this.isFinishing()) {
                return;
            }
            try {
                SettingsActivity.this.mMediaPlayback = IMediaPlayback.Stub.asInterface(iBinder);
            } catch (RemoteException e) {
                Debug debug = Debug.DEBUG;
                debug.logE(SettingsActivity.class, "Error in onServiceConnected: " + e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SettingsActivity.this.mMediaPlayback = null;
        }
    };

    public IMediaPlayback getMediaPlayback() {
        return this.mMediaPlayback;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.BaseSettingsActivity, com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mHasServiceBinder = MusicUtils.startAndBindMediaPlaybackService(this, this.mServiceConnection, false);
        if (bundle == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.settings_content_place_holder, SettingsFragment.newInstance(), SettingsFragment.TAG_SETTINGS_FRAGMENT).commit();
        }
        setVolumeControlStream(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mHasServiceBinder) {
            unbindService(this.mServiceConnection);
        }
        this.mHasServiceBinder = false;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
