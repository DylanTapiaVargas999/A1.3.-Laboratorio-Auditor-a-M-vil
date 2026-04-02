package com.sonyericsson.music.library.artist;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.HDAudioUtils;
import com.sonyericsson.music.common.HighResAttachedCursor;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.TextStyleUtil;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import java.util.HashSet;
/* loaded from: classes.dex */
public class ArtistTracksAdapter extends CursorAdapter {
    private ArtDecoder mArtDecoder;
    private String mArtistName;
    private Context mContext;
    private final View.OnClickListener mContextMenuTouchAreaListener;
    private final BitmapDrawable mDefaultAlbumIcon;
    private HashSet<String> mHighResTracksIds;
    private IndexCache mLocalIndexCache;
    private NowPlayingUpdater.NowPlayingInfo mNowPlayingInfo;
    private final BitmapDrawable mPlaceHolderIcon;

    /* loaded from: classes.dex */
    private static class IndexCache {
        int albumNameColIndex;
        int trackIdColIndex;
        int trackNameColIndex;

        private IndexCache() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewHolder {
        ImageView contextMenuIcon;
        FrameLayout contextMenuTouchArea;
        ImageView highResAudioIndicator;
        ImageView image;
        TextView text1;
        TextView text2;

        private ViewHolder() {
        }
    }

    public ArtistTracksAdapter(Context context, ArtDecoder artDecoder, String str) {
        super(context, (Cursor) null, 0);
        this.mLocalIndexCache = null;
        this.mContextMenuTouchAreaListener = new View.OnClickListener() { // from class: com.sonyericsson.music.library.artist.ArtistTracksAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                view.showContextMenu();
            }
        };
        this.mArtistName = str;
        this.mContext = context;
        this.mArtDecoder = artDecoder;
        this.mDefaultAlbumIcon = (BitmapDrawable) context.getResources().getDrawable(R.drawable.music_list_default_album);
        this.mPlaceHolderIcon = (BitmapDrawable) context.getResources().getDrawable(R.drawable.list_icon_empty);
    }

    private void enableListItem(View view, ViewHolder viewHolder, boolean z) {
        view.setClickable(!z);
        viewHolder.text1.setEnabled(z);
        viewHolder.text2.setEnabled(z);
        viewHolder.contextMenuIcon.setEnabled(z);
        viewHolder.contextMenuTouchArea.setEnabled(z);
        viewHolder.highResAudioIndicator.setEnabled(z);
    }

    private boolean isNowPlayingTrack(int i, int i2) {
        Uri trackUri;
        NowPlayingUpdater.NowPlayingInfo nowPlayingInfo = this.mNowPlayingInfo;
        return nowPlayingInfo != null && i == nowPlayingInfo.getPlayOrder() && (trackUri = this.mNowPlayingInfo.getTrackUri()) != null && MusicInfoStore.isMediaStoreUri(trackUri) && Integer.parseInt(trackUri.getLastPathSegment()) == i2;
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        int i = cursor.getInt(this.mLocalIndexCache.trackIdColIndex);
        String string = cursor.getString(this.mLocalIndexCache.trackNameColIndex);
        String string2 = cursor.getString(this.mLocalIndexCache.albumNameColIndex);
        enableListItem(view, viewHolder, true);
        viewHolder.text1.setText(string);
        viewHolder.text2.setText(StringUtils.replaceUnknownAlbumWithLocalizedString(this.mContext, string2));
        this.mArtDecoder.loadIntoFixedSizeImageViewWithGaw(viewHolder.image, AlbumArtUtils.getAlbumArtUri(this.mArtistName, string2), string2, this.mPlaceHolderIcon, this.mDefaultAlbumIcon);
        viewHolder.highResAudioIndicator.setVisibility(HDAudioUtils.isHighResContent((long) i, this.mHighResTracksIds) ? 0 : 8);
        boolean isNowPlayingTrack = isNowPlayingTrack(cursor.getPosition(), i);
        TextStyleUtil.setTextStyle(this.mContext, isNowPlayingTrack, viewHolder.text1, TextStyleUtil.TextStyle.MEDIUM);
        TextStyleUtil.setTextStyle(this.mContext, isNowPlayingTrack, viewHolder.text2, TextStyleUtil.TextStyle.SMALL_SECONDARY);
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = View.inflate(context, R.layout.listitem_tracks_list, null);
        ViewHolder viewHolder = new ViewHolder();
        inflate.setTag(viewHolder);
        viewHolder.text1 = (TextView) inflate.findViewById(R.id.text1);
        viewHolder.text2 = (TextView) inflate.findViewById(R.id.text2);
        viewHolder.image = (ImageView) inflate.findViewById(R.id.image);
        viewHolder.contextMenuIcon = (ImageView) inflate.findViewById(R.id.context_menu_icon);
        FrameLayout frameLayout = (FrameLayout) inflate.findViewById(R.id.context_menu_touch_area);
        viewHolder.contextMenuTouchArea = frameLayout;
        frameLayout.setOnClickListener(this.mContextMenuTouchAreaListener);
        viewHolder.highResAudioIndicator = (ImageView) inflate.findViewById(R.id.high_res_indicator);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        this.mNowPlayingInfo = nowPlayingInfo;
    }

    @Override // android.widget.CursorAdapter
    public Cursor swapCursor(Cursor cursor) {
        Cursor swapCursor = super.swapCursor(cursor);
        this.mHighResTracksIds = null;
        if (cursor != null) {
            if (this.mLocalIndexCache == null) {
                IndexCache indexCache = new IndexCache();
                this.mLocalIndexCache = indexCache;
                indexCache.trackIdColIndex = cursor.getColumnIndex("_id");
                this.mLocalIndexCache.trackNameColIndex = cursor.getColumnIndex("title");
                this.mLocalIndexCache.albumNameColIndex = cursor.getColumnIndex("album");
            }
            this.mHighResTracksIds = ((HighResAttachedCursor) cursor).getHighResMedia();
        }
        return swapCursor;
    }
}
