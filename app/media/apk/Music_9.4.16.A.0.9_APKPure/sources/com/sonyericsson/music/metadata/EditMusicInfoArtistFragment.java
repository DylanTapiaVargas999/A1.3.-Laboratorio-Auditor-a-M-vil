package com.sonyericsson.music.metadata;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.PicassoUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.squareup.picasso.Callback;
/* loaded from: classes.dex */
public class EditMusicInfoArtistFragment extends EditMusicInfoBaseFragment {
    private TextView mHeaderArtistTextView;

    /* loaded from: classes.dex */
    private static class GetArtistInfoTask extends FetchInfoTask {
        GetArtistInfoTask(Activity activity, String str, long j) {
            super(activity, str, j);
        }

        @Override // com.sonyericsson.music.metadata.FetchInfoTask
        public Pair<EditMusicInfo, Bitmap> populateInfo(Context context, long j) {
            EditMusicInfo editMusicInfo = new EditMusicInfo();
            if (PermissionUtils.isReadStoragePermissionGranted(context)) {
                editMusicInfo.setArtistId(j);
                String artistName = DBUtils.getArtistName(context.getContentResolver(), editMusicInfo.getArtistId());
                editMusicInfo.setArtistArt(DBUtils.getArtDataFile(context, ArtistImageUtils.getArtistArtUri(artistName), "art_path"));
                if (!StringUtils.isEmptyOrUnknown(context, artistName)) {
                    editMusicInfo.setArtist(artistName);
                    editMusicInfo.setOriginalArtist(artistName);
                }
                return new Pair<>(editMusicInfo, null);
            }
            return new Pair<>(editMusicInfo, null);
        }
    }

    /* loaded from: classes.dex */
    private static class SaveArtistInfoTask extends SaveInfoTask {
        SaveArtistInfoTask(Activity activity, String str, EditMusicInfo editMusicInfo, long j) {
            super(activity, str, editMusicInfo, j);
        }

        @Override // com.sonyericsson.music.metadata.SaveInfoTask
        public EditMusicInfo saveInfo(Context context, long j, EditMusicInfo editMusicInfo) {
            if (!PermissionUtils.isStoragePermissionGranted(context) || ((int) EditMusicInfoUtils.saveArtistData(context, j, editMusicInfo)) == -1) {
                return null;
            }
            return editMusicInfo;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static EditMusicInfoArtistFragment newInstance(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("id", j);
        EditMusicInfoArtistFragment editMusicInfoArtistFragment = new EditMusicInfoArtistFragment();
        editMusicInfoArtistFragment.setArguments(bundle);
        return editMusicInfoArtistFragment;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected Intent createReturnIntent(EditMusicInfo editMusicInfo) {
        Intent intent = new Intent();
        Uri artistArtUri = ArtistImageUtils.getArtistArtUri(editMusicInfo.getArtist());
        intent.putExtra("id", editMusicInfo.getArtistId());
        intent.putExtra(EditMusicInfoUtils.ART_URI, artistArtUri);
        intent.putExtra("name", editMusicInfo.getArtist());
        return intent;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected FetchInfoTask getFetchInfoTask(Activity activity, String str, long j) {
        return new GetArtistInfoTask(activity, str, j);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected int getInsufficientImageSaveInformationMessage(EditMusicInfoUtils.ImageType imageType) {
        return R.string.metadatacleanup_cannot_add_image_artist;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected int getSaveErrorToastMessage() {
        return R.string.metadatacleanup_save_artist_fail_toast;
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected SaveInfoTask getSaveInfoTask(Activity activity, String str, EditMusicInfo editMusicInfo, long j) {
        return new SaveArtistInfoTask(activity, str, editMusicInfo, j);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean hasFieldsChanged() {
        if (this.mEditMusicInfo == null) {
            return false;
        }
        String value = getValue(this.mArtist);
        return !(value == null || value.equals(this.mEditMusicInfo.getArtist()) || (TextUtils.isEmpty(value) && StringUtils.isEmptyOrUnknown(this.mActivity, this.mEditMusicInfo.getArtist()))) || this.mEditMusicInfo.hasChanged();
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean hasImageData(EditMusicInfoUtils.ImageType imageType) {
        return !TextUtils.isEmpty(getValue(this.mArtist));
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = (ViewGroup) layoutInflater.inflate(R.layout.edit_music_info_artist_album, viewGroup, false);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void saveChanges() {
        if (hasFieldsChanged() && TextUtils.isEmpty(this.mArtist.getText().toString().trim())) {
            MusicToast.show(this.mActivity, R.string.edit_music_info_feedback_artist_not_empty, 1);
        } else {
            super.saveChanges();
        }
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void setValues(final Context context, final boolean z, final boolean z2) {
        this.mHeaderTextView.setText(R.string.edit_music_info_header_artist_information);
        this.mHeaderArtistTextView.setText(R.string.edit_music_info_header_artist_input);
        if (!z && !StringUtils.isEmptyOrUnknown(context, this.mEditMusicInfo.getArtist())) {
            EditMusicInfoBaseFragment.setIfEmpty(this.mArtist, StringUtils.replaceUnknownArtistWithLocalizedString(context, this.mEditMusicInfo.getArtist()));
        }
        if (this.mEditMusicInfo.getArtistArt() != null) {
            PicassoUtils.loadBitmapNoStore(context, this.mEditMusicInfo.getArtistArt(), this.mHeaderArtImageView, new Callback() { // from class: com.sonyericsson.music.metadata.EditMusicInfoArtistFragment.1
                @Override // com.squareup.picasso.Callback
                public void onError(Exception exc) {
                    if (z2) {
                        EditMusicInfoArtistFragment.this.setValues(context, z, false);
                        return;
                    }
                    EditMusicInfoArtistFragment editMusicInfoArtistFragment = EditMusicInfoArtistFragment.this;
                    editMusicInfoArtistFragment.mHeaderArtImageView.setImageBitmap(EditMusicInfoUtils.getDefaultArtistArt(context, editMusicInfoArtistFragment.mEditMusicInfo.getArtist()));
                }

                @Override // com.squareup.picasso.Callback
                public void onSuccess() {
                }
            });
        } else {
            this.mHeaderArtImageView.setImageBitmap(EditMusicInfoUtils.getDefaultArtistArt(context, TextUtils.isEmpty(this.mEditMusicInfo.getArtist()) ? context.getString(R.string.edit_music_info_unknown_artist) : this.mEditMusicInfo.getArtist()));
        }
        super.setValues(context, z, z2);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void setupView(Context context) {
        super.setupView(context);
        this.mHeaderArtistTextView = (TextView) this.mRootView.findViewById(R.id.edit_artist_header);
        this.mArtist.setVisibility(0);
        this.mHeaderArtistTextView.setVisibility(0);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected void updateAndValidateFields() {
        String value = getValue(this.mArtist);
        boolean z = TextUtils.isEmpty(value) && this.mEditMusicInfo.getArtist() == null;
        if (value == null || value.equals(this.mEditMusicInfo.getArtist()) || z) {
            return;
        }
        this.mEditMusicInfo.setArtistChanged(true);
        this.mEditMusicInfo.setArtist(value);
    }

    @Override // com.sonyericsson.music.metadata.EditMusicInfoBaseFragment
    protected boolean verifyArtRelatedInfoExists(Context context) {
        if (this.mEditMusicInfo.isArtistArtChanged()) {
            EditMusicInfoUtils.ImageType imageType = EditMusicInfoUtils.ImageType.ARTIST;
            if (!hasImageData(imageType)) {
                MusicToast.show(context, getInsufficientImageSaveInformationMessage(imageType), 1);
                return false;
            }
        }
        return true;
    }
}
