package com.sonyericsson.music;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public class PlayerActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(getIntent());
        intent.setComponent(new ComponentName(this, MusicActivity.class));
        if (FirebaseConstants.EventParams.LANDINGPAGE_CONTENT.equals(intent.getScheme())) {
            intent.addFlags(8388608);
        }
        startActivity(intent);
        finish();
    }
}
