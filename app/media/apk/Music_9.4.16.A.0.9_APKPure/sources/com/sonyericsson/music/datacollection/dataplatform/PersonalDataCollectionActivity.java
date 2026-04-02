package com.sonyericsson.music.datacollection.dataplatform;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ThemedActivity;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.dialogs.ChinaTypeApprovalDialog;
import com.sonyericsson.music.proxyservice.aidl.IMediaPlayback;
/* loaded from: classes.dex */
public class PersonalDataCollectionActivity extends ThemedActivity implements View.OnClickListener, ServiceConnection {
    private static final String ENTRANCE_PROTOCOL = "entrance://";
    private static final String PERSONAL_DATA_URI = "personaldata";
    public static final String TITLE_RES_ID = "title";
    private TextView mFinePrint;
    private boolean mHasServiceBinder;
    private ImageView mHeaderImage;
    private IMediaPlayback mMediaPlayback;
    private Button mNegative;
    private Button mPositive;
    private TextView mTitleText;

    private void backPressed() {
        if (MusicUtils.SUPPORT_SDK_W_API) {
            getOnBackPressedDispatcher().onBackPressed();
        } else {
            onBackPressed();
        }
    }

    private CharSequence createClickableText(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (final URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, charSequence.length(), URLSpan.class)) {
            if (uRLSpan.getURL().startsWith(ENTRANCE_PROTOCOL)) {
                ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.sonyericsson.music.datacollection.dataplatform.PersonalDataCollectionActivity.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view) {
                        if (uRLSpan.getURL().equals("entrance://personaldata")) {
                            PersonalDataCollectionDialog.newInstance().show(PersonalDataCollectionActivity.this.getSupportFragmentManager(), PersonalDataCollectionDialog.TAG);
                        }
                    }
                };
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                int spanFlags = spannableStringBuilder.getSpanFlags(uRLSpan);
                spannableStringBuilder.removeSpan(uRLSpan);
                spannableStringBuilder.setSpan(clickableSpan, spanStart, spanEnd, spanFlags);
            }
        }
        return spannableStringBuilder;
    }

    private void enableButtons() {
        boolean z = this.mMediaPlayback != null;
        this.mPositive.setEnabled(z);
        this.mNegative.setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityProcessPreferenceUtils.setPersonalDataCollectionCardDismissed(this, true);
        int id = view.getId();
        if (id == R.id.btn_positive) {
            if (!PermissionUtils.isDataAllowed(getApplicationContext()) && ChinaTypeApprovalDialog.showCtaAcceptanceDialog(this, this.mMediaPlayback, true)) {
                return;
            }
            setConsent(true);
        } else if (id != R.id.btn_negative) {
            return;
        } else {
            setConsent(false);
        }
        backPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UIUtils.setDefaultLightSystemUI(this);
        setContentView(R.layout.personal_data_collection_activity);
        UIUtils.adjustEdgeToEdge(getWindow(), findViewById(16908290), false);
        this.mHeaderImage = (ImageView) findViewById(R.id.header_image);
        this.mTitleText = (TextView) findViewById(R.id.title_text);
        this.mFinePrint = (TextView) findViewById(R.id.fine_print);
        this.mPositive = (Button) findViewById(R.id.btn_positive);
        this.mNegative = (Button) findViewById(R.id.btn_negative);
        this.mPositive.setOnClickListener(this);
        this.mNegative.setOnClickListener(this);
        this.mPositive.requestFocus();
        enableButtons();
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("title")) {
            this.mTitleText.setText(intent.getIntExtra("title", R.string.music_personal_data_collection_title));
        }
        this.mHasServiceBinder = MusicUtils.startAndBindMediaPlaybackService(this, this, false);
        if (UIUtils.isPhoneLandscape(this)) {
            this.mHeaderImage.setVisibility(8);
            return;
        }
        this.mHeaderImage.setVisibility(0);
        if (UIUtils.isEteEnabled()) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.personal_data_layout_main);
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom() + UIUtils.getNavigationBarHeight(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mHasServiceBinder) {
            unbindService(this);
        }
        this.mHasServiceBinder = false;
        this.mPositive.setOnClickListener(null);
        this.mNegative.setOnClickListener(null);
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
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.mFinePrint.setMovementMethod(LinkMovementMethod.getInstance());
        this.mFinePrint.setLinkTextColor(ThemeColor.primaryText(this));
        this.mFinePrint.setText(createClickableText(getResources().getText(MusicUtils.isUsVariant() ? R.string.personal_data_collection_screen_fine_print_us : MusicUtils.isJpVariant() ? R.string.personal_data_collection_screen_fine_print_jp : R.string.personal_data_collection_screen_fine_print)));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (isFinishing()) {
            return;
        }
        try {
            this.mMediaPlayback = IMediaPlayback.Stub.asInterface(iBinder);
        } catch (RemoteException e) {
            Debug debug = Debug.DEBUG;
            debug.logE(PersonalDataCollectionActivity.class, "Error in onServiceConnected: " + e.getMessage());
        }
        enableButtons();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.mMediaPlayback = null;
        enableButtons();
    }

    @Override // com.sonyericsson.music.ThemedActivity
    protected ThemedActivity.Theme provideTheme() {
        return ThemedActivity.Theme.SETTINGS_FULLSCREEN_DIALOG;
    }

    public void setConsent(boolean z) {
        ActivityProcessPreferenceUtils.setPersonalDataCollectionConsented(this, z ? 1 : 0);
        IMediaPlayback iMediaPlayback = this.mMediaPlayback;
        if (iMediaPlayback != null) {
            try {
                iMediaPlayback.setPersonalDataCollectionConsented(z);
            } catch (RemoteException unused) {
            }
        }
    }
}
