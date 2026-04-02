package com.sonyericsson.music;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import com.sonyericsson.music.ThemedActivity;
import com.sonyericsson.music.common.UIUtils;
/* loaded from: classes.dex */
public class BaseSettingsActivity extends ThemedActivity {
    protected void adjustEdgeToEdge() {
        UIUtils.adjustEdgeToEdge(getWindow(), getWindow().getDecorView(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void inflateLayout(int i) {
        getLayoutInflater().inflate(i, (LinearLayout) findViewById(R.id.settings_content_place_holder));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void inflateView(View view) {
        ((LinearLayout) findViewById(R.id.settings_content_place_holder)).addView(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        adjustEdgeToEdge();
        UIUtils.setDefaultLightSystemUI(this);
        setContentView(R.layout.settings_activity_layout);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setElevation(0.0f);
        }
    }

    @Override // com.sonyericsson.music.ThemedActivity
    protected ThemedActivity.Theme provideTheme() {
        return ThemedActivity.Theme.SETTINGS;
    }
}
