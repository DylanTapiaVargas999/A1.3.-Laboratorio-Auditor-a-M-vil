package com.sonyericsson.music;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.QuickPlayUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseQuickPlaySelectionTask;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.picker.MusicPickerActivity;
import com.sonyericsson.music.playlist.PlaylistOperation;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class QuickPlaySelectionActivity extends BaseSettingsActivity implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private static final int QUICKPLAY_PICK_PLAYLIST_REQ = 23;
    public static final String TAG = "quickplay_selection";
    private static final Map<QuickPlayUtils.Type, Integer> sButtonsMap;
    private View mAllTracksGroup;
    private RadioButton mAllTracksRadioButton;
    private View mHideGroup;
    private RadioButton mHideRadioButton;
    private View mPlaylistGroup;
    private RadioButton mPlaylistRadioButton;
    private View mSelectPlaylistGroup;
    private String mSelectedPlaylistName;
    private TextView mSelectedPlaylistNameView;
    private QuickPlayUtils.Type mSelectedType = null;
    private final OnBackPressedCallback mOnBackPressedCallback = new OnBackPressedCallback(true) { // from class: com.sonyericsson.music.QuickPlaySelectionActivity.1
        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            QuickPlaySelectionActivity.this.updateQuickPlayType();
            QuickPlaySelectionActivity.this.finish();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.QuickPlaySelectionActivity$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType;

        static {
            int[] iArr = new int[QuickPlayUtils.Type.values().length];
            $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type = iArr;
            try {
                iArr[QuickPlayUtils.Type.ALL_TRACKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.USER_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.HIDE_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.FAVORITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.NEWLY_ADDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.RECENTLY_PLAYED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[QuickPlayUtils.Type.MOST_PLAYED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[SmartPlaylistUtils.SmartPlaylistType.values().length];
            $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType = iArr2;
            try {
                iArr2[SmartPlaylistUtils.SmartPlaylistType.FAVOURITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* loaded from: classes.dex */
    private static class GetPlaylistNameTask extends AsyncTask<Uri, Void, String> {
        private WeakReference<QuickPlaySelectionActivity> mActivity;

        GetPlaylistNameTask(QuickPlaySelectionActivity quickPlaySelectionActivity) {
            this.mActivity = new WeakReference<>(quickPlaySelectionActivity);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(Uri... uriArr) {
            QuickPlaySelectionActivity quickPlaySelectionActivity = this.mActivity.get();
            if (quickPlaySelectionActivity == null || quickPlaySelectionActivity.isFinishing()) {
                return null;
            }
            Uri uri = uriArr[0];
            return DBUtils.getPlaylistName(quickPlaySelectionActivity.getContentResolver(), MusicInfoStore.isMediaStoreUri(uri) ? PlaylistOperation.convertMediastoreUriId(quickPlaySelectionActivity.getContentResolver(), uri) : MusicInfoStore.AUTHORITY.equals(uri.getAuthority()) ? MusicInfoStore.Playlists.getPlaylistIdParam(uri) : -1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            QuickPlaySelectionActivity quickPlaySelectionActivity = this.mActivity.get();
            if (quickPlaySelectionActivity == null || quickPlaySelectionActivity.isFinishing() || str == null) {
                return;
            }
            quickPlaySelectionActivity.setPlaylistName(str);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        sButtonsMap = hashMap;
        hashMap.put(QuickPlayUtils.Type.ALL_TRACKS, Integer.valueOf(R.id.all_tracks_btn));
        hashMap.put(QuickPlayUtils.Type.USER_PLAYLIST, Integer.valueOf(R.id.playlist_btn));
        hashMap.put(QuickPlayUtils.Type.HIDE_BUTTON, Integer.valueOf(R.id.hide_btn));
    }

    private void checkAllTracksRadioOption() {
        this.mAllTracksRadioButton.setChecked(true);
        this.mPlaylistRadioButton.setChecked(false);
        this.mHideRadioButton.setChecked(false);
    }

    private void checkHideRadioOption() {
        this.mAllTracksRadioButton.setChecked(false);
        this.mPlaylistRadioButton.setChecked(false);
        this.mHideRadioButton.setChecked(true);
    }

    private void checkPlaylistRadioOption() {
        this.mAllTracksRadioButton.setChecked(false);
        this.mPlaylistRadioButton.setChecked(true);
        this.mHideRadioButton.setChecked(false);
    }

    private int getRadioButtonId(QuickPlayUtils.Type type) {
        int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[type.ordinal()];
        if (i == 2 || i == 4 || i == 5 || i == 6 || i == 7) {
            type = QuickPlayUtils.Type.USER_PLAYLIST;
        }
        Integer num = sButtonsMap.get(type);
        return num != null ? num.intValue() : R.id.all_tracks_btn;
    }

    private void setUpOptions(View view) {
        int i;
        for (Map.Entry<QuickPlayUtils.Type, Integer> entry : sButtonsMap.entrySet()) {
            QuickPlayUtils.Type key = entry.getKey();
            int i2 = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[key.ordinal()];
            if (i2 == 1) {
                i = R.id.all_tracks_btn_text;
            } else if (i2 == 2) {
                i = R.id.playlist_btn_text;
            } else if (i2 == 3) {
                i = R.id.hide_btn_text;
            }
            ((TextView) view.findViewById(i)).setText(key.getRadioButtonTextResId());
        }
    }

    public static void start(Activity activity) {
        Intent intent = new Intent();
        intent.setClass(activity, QuickPlaySelectionActivity.class);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateQuickPlayType() {
        QuickPlayUtils.Type type = this.mSelectedType;
        if (type != null) {
            ActivityProcessPreferenceUtils.setQuickPlayType(this, type.getSharedPrefsValue());
            new FirebaseQuickPlaySelectionTask(this).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        int i3;
        if (i2 != -1 || i != 23 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        SmartPlaylistUtils.SmartPlaylistType translateSmartPlaylistContainerUriToType = QuickPlayUtils.translateSmartPlaylistContainerUriToType(data);
        if (translateSmartPlaylistContainerUriToType != null) {
            int i4 = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[translateSmartPlaylistContainerUriToType.ordinal()];
            if (i4 == 1) {
                this.mSelectedType = QuickPlayUtils.Type.FAVORITES;
                i3 = R.string.music_playlist_music_favourites;
            } else if (i4 == 2) {
                this.mSelectedType = QuickPlayUtils.Type.RECENTLY_PLAYED;
                i3 = R.string.music_recently_played_playlist;
            } else if (i4 == 3) {
                this.mSelectedType = QuickPlayUtils.Type.NEWLY_ADDED;
                i3 = R.string.music_playlist_newly_added_txt;
            } else if (i4 != 4) {
                throw new IllegalArgumentException("Unexpected QuickPlay type: " + translateSmartPlaylistContainerUriToType.toString());
            } else {
                this.mSelectedType = QuickPlayUtils.Type.MOST_PLAYED;
                i3 = R.string.music_playlist_most_played_txt;
            }
            this.mSelectedPlaylistName = getString(i3);
            this.mSelectedPlaylistNameView.setText(this.mSelectedPlaylistName);
            ActivityProcessPreferenceUtils.setQuickPlayPlaylistUri(this, data);
        } else {
            try {
                this.mSelectedType = QuickPlayUtils.Type.USER_PLAYLIST;
                ActivityProcessPreferenceUtils.setQuickPlayPlaylistUri(this, data);
                new GetPlaylistNameTask(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, data);
            } catch (NumberFormatException unused) {
            }
        }
        checkPlaylistRadioOption();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        RadioButton radioButton;
        QuickPlayUtils.Type type;
        RadioButton radioButton2;
        int id = compoundButton.getId();
        if (id != R.id.all_tracks_btn) {
            if (id == R.id.playlist_btn) {
                if (!z) {
                    return;
                }
                this.mSelectedType = QuickPlayUtils.Type.ALL_TRACKS;
                Uri quickPlayPlaylistUri = ActivityProcessPreferenceUtils.getQuickPlayPlaylistUri(this);
                if (quickPlayPlaylistUri != null) {
                    SmartPlaylistUtils.SmartPlaylistType translateSmartPlaylistContainerUriToType = QuickPlayUtils.translateSmartPlaylistContainerUriToType(quickPlayPlaylistUri);
                    if (translateSmartPlaylistContainerUriToType != null) {
                        int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[translateSmartPlaylistContainerUriToType.ordinal()];
                        if (i == 1) {
                            type = QuickPlayUtils.Type.FAVORITES;
                        } else if (i == 2) {
                            type = QuickPlayUtils.Type.RECENTLY_PLAYED;
                        } else if (i != 3) {
                            if (i == 4) {
                                type = QuickPlayUtils.Type.MOST_PLAYED;
                            }
                            radioButton2 = this.mAllTracksRadioButton;
                        } else {
                            type = QuickPlayUtils.Type.NEWLY_ADDED;
                        }
                    } else {
                        type = QuickPlayUtils.Type.USER_PLAYLIST;
                    }
                    this.mSelectedType = type;
                    radioButton2 = this.mAllTracksRadioButton;
                } else {
                    startPlaylistPicker();
                }
            } else if (id != R.id.hide_btn || !z) {
                return;
            } else {
                this.mSelectedType = QuickPlayUtils.Type.HIDE_BUTTON;
                this.mAllTracksRadioButton.setChecked(false);
            }
            radioButton = this.mPlaylistRadioButton;
            radioButton.setChecked(false);
        } else if (!z) {
            return;
        } else {
            this.mSelectedType = QuickPlayUtils.Type.ALL_TRACKS;
            radioButton2 = this.mPlaylistRadioButton;
        }
        radioButton2.setChecked(false);
        radioButton = this.mHideRadioButton;
        radioButton.setChecked(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.all_tracks_group) {
            checkAllTracksRadioOption();
        } else if (id != R.id.playlist_group) {
            if (id == R.id.hide_group) {
                checkHideRadioOption();
            }
        } else if (ActivityProcessPreferenceUtils.getQuickPlayPlaylistUri(this) == null) {
            startPlaylistPicker();
        } else {
            checkPlaylistRadioOption();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.BaseSettingsActivity, com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(this, R.layout.quick_play_selection, null);
        inflateView(inflate);
        this.mAllTracksRadioButton = (RadioButton) inflate.findViewById(R.id.all_tracks_btn);
        this.mPlaylistRadioButton = (RadioButton) inflate.findViewById(R.id.playlist_btn);
        this.mHideRadioButton = (RadioButton) inflate.findViewById(R.id.hide_btn);
        this.mSelectedPlaylistNameView = (TextView) inflate.findViewById(R.id.playlist_name);
        this.mSelectPlaylistGroup = inflate.findViewById(R.id.button_group);
        this.mAllTracksGroup = inflate.findViewById(R.id.all_tracks_group);
        this.mPlaylistGroup = inflate.findViewById(R.id.playlist_group);
        this.mHideGroup = inflate.findViewById(R.id.hide_group);
        this.mAllTracksGroup.setOnClickListener(this);
        this.mPlaylistGroup.setOnClickListener(this);
        this.mHideGroup.setOnClickListener(this);
        this.mAllTracksRadioButton.setOnClickListener(this);
        this.mPlaylistRadioButton.setOnClickListener(this);
        this.mHideRadioButton.setOnClickListener(this);
        this.mAllTracksRadioButton.setOnCheckedChangeListener(this);
        this.mPlaylistRadioButton.setOnCheckedChangeListener(this);
        this.mHideRadioButton.setOnCheckedChangeListener(this);
        setUpOptions(inflate);
        int radioButtonId = getRadioButtonId(ActivityProcessPreferenceUtils.getQuickPlayType(this));
        if (radioButtonId == R.id.all_tracks_btn) {
            checkAllTracksRadioOption();
        } else if (radioButtonId == R.id.playlist_btn) {
            checkPlaylistRadioOption();
        } else if (radioButtonId == R.id.hide_btn) {
            checkHideRadioOption();
        }
        Uri quickPlayPlaylistUri = ActivityProcessPreferenceUtils.getQuickPlayPlaylistUri(this);
        if (quickPlayPlaylistUri == null || Uri.EMPTY.equals(quickPlayPlaylistUri)) {
            setPlaylistName(getString(R.string.quick_play_no_playlist_selected));
        } else {
            SmartPlaylistUtils.SmartPlaylistType translateSmartPlaylistContainerUriToType = QuickPlayUtils.translateSmartPlaylistContainerUriToType(quickPlayPlaylistUri);
            if (translateSmartPlaylistContainerUriToType == null) {
                new GetPlaylistNameTask(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, quickPlayPlaylistUri);
            } else {
                int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[translateSmartPlaylistContainerUriToType.ordinal()];
                if (i != 1 && i != 2 && i != 3 && i != 4) {
                    throw new IllegalArgumentException("Unexpected QuickPlay type: " + translateSmartPlaylistContainerUriToType);
                }
                this.mSelectedPlaylistNameView.setText(translateSmartPlaylistContainerUriToType.getNameResourceId());
            }
        }
        this.mSelectPlaylistGroup.setOnClickListener(new View.OnClickListener() { // from class: com.sonyericsson.music.QuickPlaySelectionActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuickPlaySelectionActivity.this.startPlaylistPicker();
            }
        });
        getOnBackPressedDispatcher().addCallback(this, this.mOnBackPressedCallback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        OnBackPressedCallback onBackPressedCallback = this.mOnBackPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.setEnabled(false);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            updateQuickPlayType();
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        updateQuickPlayType();
    }

    void setPlaylistName(String str) {
        this.mSelectedPlaylistName = str;
        this.mSelectedPlaylistNameView.setText(str);
    }

    void startPlaylistPicker() {
        Intent intent = new Intent(MusicPickerActivity.ACTION_QUICK_PLAY_PICK);
        intent.setClass(this, MusicPickerActivity.class);
        intent.setType(MusicPickerActivity.PLAYLIST_TYPE);
        startActivityForResult(intent, 23, null);
    }
}
