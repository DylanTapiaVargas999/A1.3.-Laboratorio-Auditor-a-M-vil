package com.sonyericsson.music.metadata;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.PicassoUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.metadata.EditMusicInfoBaseFragment;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
/* loaded from: classes.dex */
public class EditMusicInfoAlbumFragment extends EditMusicInfoBaseFragment {
    private static final String MULTIPLE_YEARS = "MULTIPLE_YEARS";
    private TextView mHeaderAlbumTextView;
    private final Target mTarget = new Target() { // from class: com.sonyericsson.music.metadata.EditMusicInfoAlbumFragment.1
        @Override // com.squareup.picasso.Target
        public void onBitmapFailed(Exception exc, Drawable drawable) {
            EditMusicInfoAlbumFragment.this.setDefaultAlbumArt();
        }

        @Override // com.squareup.picasso.Target
        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
            EditMusicInfoAlbumFragment.this.mHeaderArtImageView.setImageBitmap(bitmap);
            EditMusicInfoAlbumFragment editMusicInfoAlbumFragment = EditMusicInfoAlbumFragment.this;
            editMusicInfoAlbumFragment.mEditMusicInfo.setHasRemovableAlbumArt(!bitmap.sameAs(editMusicInfoAlbumFragment.mTempEmbeddedAlbumArt));
        }

        @Override // com.squareup.picasso.Target
        public void onPrepareLoad(Drawable drawable) {
        }
    };
    private String mVariousYearsString;

    /* loaded from: classes.dex */
    private static class FetchAlbumInfoTask extends FetchInfoTask {
        FetchAlbumInfoTask(Activity activity, String str, long j) {
            super(activity, str, j);
        }

        @Override // com.sonyericsson.music.metadata.FetchInfoTask
        public Pair<EditMusicInfo, Bitmap> populateInfo(Context context, long j) {
            EditMusicInfo editMusicInfo = new EditMusicInfo();
            if (PermissionUtils.isReadStoragePermissionGranted(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                editMusicInfo.setAlbumId(j);
                Pair<String, String> artistAndAlbumByAlbumId = DBUtils.getArtistAndAlbumByAlbumId(contentResolver, j);
                String str = artistAndAlbumByAlbumId != null ? (String) artistAndAlbumByAlbumId.first : null;
                String str2 = artistAndAlbumByAlbumId != null ? (String) artistAndAlbumByAlbumId.second : null;
                if (!StringUtils.isEmptyOrUnknown(context, str)) {
                    editMusicInfo.setArtist(str);
                    editMusicInfo.setOriginalArtist(str);
                }
                if (!StringUtils.isEmptyOrUnknown(context, str2)) {
                    editMusicInfo.setAlbum(str2);
                }
                String[] albumYears = DBUtils.getAlbumYears(contentResolver, j);
                editMusicInfo.setYear(albumYears.length > 0 ? albumYears.length > 1 ? EditMusicInfoAlbumFragment.MULTIPLE_YEARS : albumYears[0] : GoogleAnalyticsConstants.EMPTY_LABEL);
                Uri albumArtUri = AlbumArtUtils.getAlbumArtUri(str, str2);
                if (albumArtUri != null) {
                    editMusicInfo.setAlbumArt(DBUtils.getArtDataFile(context, albumArtUri.buildUpon().appendQueryParameter(MusicInfoStore.Albums.QUERY_PARAM_FORCE_IF_NO_RESULT, "true").build(), "art_path"));
                }
                editMusicInfo.setHasEmbeddedAlbumArt(false);
                return new Pair<>(editMusicInfo, null);
            }
            return new Pair<>(editMusicInfo, null);
        }
    }

    /* loaded from: classes.dex */
    private static class SaveAlbumInfoTask extends SaveInfoTask {
        SaveAlbumInfoTask(Activity activity, String str, EditMusicInfo editMusicInfo, long j) {
            super(activity, str, editMusicInfo, j);
        }

        @Override // com.sonyericsson.music.metadata.SaveInfoTask
        public EditMusicInfo saveInfo(Context context, long j, EditMusicInfo editMusicInfo) {
            long j2;
            if (PermissionUtils.isStoragePermissionGranted(context)) {
                j2 = EditMusicInfoUtils.saveAlbumData(context, j, editMusicInfo);
                editMusicInfo.setAlbumId(j2);
            } else {
                j2 = -1;
            }
            if (j2 != -1) {
                return editMusicInfo;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static EditMusicInfoAlbumFragment newInstance(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("id", j);
        EditMusicInfoAlbumFragment editMusicInfoAlbumFragment = new EditMusicInfoAlbumFragment();
        editMusicInfoAlbumFragment.setArguments(bundle);
        return editMusicInfoAlbumFragment;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected Intent createReturnIntent(EditMusicInfo editMusicInfo) {
        Intent intent = new Intent();
        Uri albumArtUri = AlbumArtUtils.getAlbumArtUri(editMusicInfo.getArtist(), editMusicInfo.getAlbum());
        intent.putExtra("id", editMusicInfo.getAlbumId());
        intent.putExtra(EditMusicInfoUtils.ART_URI, albumArtUri);
        intent.putExtra("name", editMusicInfo.getAlbum());
        return intent;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected ImageView getAlbumImageView() {
        return this.mHeaderArtImageView;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected FetchInfoTask getFetchInfoTask(Activity activity, String str, long j) {
        return new FetchAlbumInfoTask(activity, str, j);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected EditMusicInfoBaseFragment.ImageClickListener getHeaderImageClickListener() {
        if (this.mImageClickListener == null) {
            this.mImageClickListener = new EditMusicInfoBaseFragment.ImageClickListener(EditMusicInfoUtils.ImageType.ALBUM);
        }
        return this.mImageClickListener;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected int getInsufficientImageSaveInformationMessage(EditMusicInfoUtils.ImageType imageType) {
        return R.string.metadatacleanup_cannot_add_image_album_artist;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected int getSaveErrorToastMessage() {
        return R.string.metadatacleanup_save_album_fail_toast;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected SaveInfoTask getSaveInfoTask(Activity activity, String str, EditMusicInfo editMusicInfo, long j) {
        return new SaveAlbumInfoTask(activity, str, editMusicInfo, j);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean hasFieldsChanged() {
        boolean z = false;
        if (this.mEditMusicInfo == null) {
            return false;
        }
        String value = getValue(this.mAlbum);
        if (TextUtils.isEmpty(value) && StringUtils.isEmptyOrUnknown(this.mActivity, this.mEditMusicInfo.getAlbum())) {
            z = true;
        }
        if (value == null || value.equals(this.mEditMusicInfo.getAlbum()) || z) {
            String value2 = getValue(this.mYear);
            if (value2 == null || value2.equals(this.mEditMusicInfo.getYear()) || (value2.equals(GoogleAnalyticsConstants.EMPTY_LABEL) && this.mEditMusicInfo.getYear().equals(MULTIPLE_YEARS))) {
                return this.mEditMusicInfo.hasChanged();
            }
            return true;
        }
        return true;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean hasImageData(EditMusicInfoUtils.ImageType imageType) {
        return !TextUtils.isEmpty(getValue(this.mAlbum));
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean isAlbumImageModifiable() {
        return false;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = (ViewGroup) layoutInflater.inflate(R.layout.edit_music_info_artist_album, viewGroup, false);
        this.mVariousYearsString = getResources().getString(R.string.metadatacleanup_album_various_years);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void saveChanges() {
        if (hasFieldsChanged() && TextUtils.isEmpty(this.mAlbum.getText().toString().trim())) {
            MusicToast.show(this.mActivity, R.string.edit_music_info_feedback_album_not_empty, 1);
        } else {
            super.saveChanges();
        }
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void setValues(Context context, boolean z, boolean z2) {
        this.mHeaderTextView.setText(R.string.edit_music_info_header_album_information);
        this.mHeaderAlbumTextView.setText(R.string.edit_music_info_header_album_input);
        if (!z) {
            if (!StringUtils.isEmptyOrUnknown(context, this.mEditMusicInfo.getAlbum())) {
                EditMusicInfoBaseFragment.setIfEmpty(this.mAlbum, this.mEditMusicInfo.getAlbum());
            }
            String year = this.mEditMusicInfo.getYear();
            if (year != null) {
                if (year.equals(MULTIPLE_YEARS)) {
                    this.mYear.setHint(this.mVariousYearsString);
                } else {
                    EditMusicInfoBaseFragment.setIfEmpty(this.mYear, year);
                }
            }
        }
        if (this.mEditMusicInfo.getAlbumArt() != null) {
            PicassoUtils.loadBitmapNoStore(context, this.mEditMusicInfo.getAlbumArt(), this.mTarget);
        } else {
            setDefaultAlbumArt();
        }
        super.setValues(context, z, z2);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void setupView(Context context) {
        super.setupView(context);
        this.mHeaderAlbumTextView = (TextView) this.mRootView.findViewById(R.id.edit_album_header);
        this.mAlbum.setVisibility(0);
        this.mAlbum.setImeOptions(5);
        this.mHeaderAlbumTextView.setVisibility(0);
        EditText editText = (EditText) this.mRootView.findViewById(R.id.edit_year);
        this.mYear = editText;
        editText.setVisibility(0);
        this.mRootView.findViewById(R.id.edit_year_header).setVisibility(0);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void updateAndValidateFields() {
        String value = getValue(this.mAlbum);
        boolean z = TextUtils.isEmpty(value) && this.mEditMusicInfo.getAlbum() == null;
        if (value != null && !value.equals(this.mEditMusicInfo.getAlbum()) && !z) {
            this.mEditMusicInfo.setAlbumChanged(true);
            this.mEditMusicInfo.setAlbum(value);
        }
        String value2 = getValue(this.mYear);
        if (value2 != null && !value2.equals(this.mEditMusicInfo.getYear())) {
            this.mEditMusicInfo.setYearChanged(true);
            this.mEditMusicInfo.setYear(value2);
        }
        if (this.mEditMusicInfo.isAlbumArtChanged()) {
            this.mActivity.resetMiniPlayer();
        }
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean verifyArtRelatedInfoExists(Context context) {
        if (this.mEditMusicInfo.isAlbumArtChanged()) {
            EditMusicInfoUtils.ImageType imageType = EditMusicInfoUtils.ImageType.ALBUM;
            if (!hasImageData(imageType)) {
                MusicToast.show(context, getInsufficientImageSaveInformationMessage(imageType), 1);
                return false;
            }
        }
        return true;
    }
}
