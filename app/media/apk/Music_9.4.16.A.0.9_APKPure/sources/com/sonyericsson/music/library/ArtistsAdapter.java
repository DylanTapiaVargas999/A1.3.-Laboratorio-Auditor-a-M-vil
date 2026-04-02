package com.sonyericsson.music.library;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.library.LabelCursorAdapter;
/* loaded from: classes.dex */
public class ArtistsAdapter extends LabelCursorAdapter {
    private final ArtDecoder mArtDecoder;
    private final SparseBooleanArray mCacheMissCache;
    private final View.OnClickListener mContextMenuIcon;
    private final BitmapDrawable mDefaultArtistIcon;
    private final int mImageSize;
    private IndexCache mLocalIndexCache;
    private final BitmapDrawable mPlaceHolderIcon;
    private boolean mShowContextMenu;

    /* loaded from: classes.dex */
    private static class IndexCache {
        public int mArtistIdColIndex;
        public int mArtistNameColIndex;

        private IndexCache() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class ViewHolder {
        public ImageView contextMenuIcon;
        public FrameLayout contextMenuTouchArea;
        public ImageView image;
        public TextView text1;
        public TextView text2;

        protected ViewHolder() {
        }
    }

    public ArtistsAdapter(Context context, ArtDecoder artDecoder) {
        this(context, artDecoder, true);
    }

    public ArtistsAdapter(Context context, ArtDecoder artDecoder, boolean z) {
        super(context, false);
        this.mCacheMissCache = new SparseBooleanArray();
        this.mShowContextMenu = true;
        this.mContextMenuIcon = new View.OnClickListener() { // from class: com.sonyericsson.music.library.ArtistsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                view.showContextMenu();
            }
        };
        this.mArtDecoder = artDecoder;
        this.mDefaultArtistIcon = (BitmapDrawable) context.getResources().getDrawable(R.drawable.music_list_default_artist);
        this.mPlaceHolderIcon = (BitmapDrawable) context.getResources().getDrawable(R.drawable.list_icon_empty);
        this.mImageSize = context.getResources().getDimensionPixelSize(R.dimen.listitem_image_size);
        this.mShowContextMenu = z;
    }

    private void enableListItem(View view, ViewHolder viewHolder, boolean z) {
        view.setClickable(!z);
        viewHolder.text1.setEnabled(z);
        viewHolder.text2.setEnabled(z);
        viewHolder.contextMenuTouchArea.setEnabled(z);
        viewHolder.contextMenuIcon.setEnabled(z);
    }

    private int generateIdentifier(String str, String str2) {
        return ((str.hashCode() + 31) * 31) + str2.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setArtistArt(com.sonyericsson.music.library.ArtistsAdapter.ViewHolder r18, android.database.Cursor r19, java.lang.String r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r7 = r20
            android.widget.ImageView r3 = r1.image
            if (r3 == 0) goto L86
            com.sonyericsson.music.artdecoder.ArtDecoder r3 = r0.mArtDecoder
            if (r3 == 0) goto L86
            if (r7 != 0) goto L14
            goto L86
        L14:
            java.lang.String r3 = "_id"
            int r3 = r2.getColumnIndex(r3)
            long r2 = r2.getLong(r3)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r10 = r0.generateIdentifier(r2, r7)
            android.widget.ImageView r2 = r1.image
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            r2.setTag(r3)
            android.graphics.drawable.BitmapDrawable r6 = r0.mDefaultArtistIcon
            android.util.SparseBooleanArray r2 = r0.mCacheMissCache
            boolean r2 = r2.get(r10)
            if (r2 != 0) goto L7c
            android.net.Uri r13 = com.sonyericsson.music.common.ArtistImageUtils.getArtistArtUri(r20)
            if (r13 == 0) goto L7c
            java.lang.String r3 = r13.toString()
            boolean r2 = android.text.TextUtils.isEmpty(r20)
            if (r2 != 0) goto L7c
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L7c
            com.sonyericsson.music.artdecoder.ArtDecoder r2 = r0.mArtDecoder
            int r4 = r20.hashCode()
            int r5 = r0.mImageSize
            com.sonyericsson.music.artdecoder.ArtDecoderListener r16 = new com.sonyericsson.music.artdecoder.ArtDecoderListener
            android.widget.ImageView r9 = r1.image
            android.graphics.drawable.BitmapDrawable r11 = r0.mDefaultArtistIcon
            android.util.SparseBooleanArray r12 = r0.mCacheMissCache
            int r14 = r20.hashCode()
            android.content.Context r15 = r0.mContext
            r8 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r8 = r5
            r9 = r6
            r6 = r8
            r7 = r20
            r8 = r16
            boolean r2 = r2.load(r3, r4, r5, r6, r7, r8)
            if (r2 != 0) goto L7a
            android.graphics.drawable.BitmapDrawable r6 = r0.mPlaceHolderIcon
            goto L7f
        L7a:
            r6 = r9
            goto L7f
        L7c:
            r9 = r6
            r2 = 0
            goto L7a
        L7f:
            if (r2 != 0) goto L86
            android.widget.ImageView r1 = r1.image
            r1.setImageDrawable(r6)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.ArtistsAdapter.setArtistArt(com.sonyericsson.music.library.ArtistsAdapter$ViewHolder, android.database.Cursor, java.lang.String):void");
    }

    @Override // com.sonyericsson.music.library.LabelCursorAdapter
    public void bindContentView(View view, Context context, Cursor cursor) {
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        int i = cursor.getInt(cursor.getColumnIndex(ArtistsCursorWrapper.NUMBER_OF_TRACKS_COLUMN));
        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(context, cursor.getString(cursor.getColumnIndex(ArtistsCursorWrapper.ARTIST_NAME_COLUMN)));
        String string = i != 1 ? context.getString(R.string.music_library_nbr_of_tracks_txt, Integer.valueOf(i)) : context.getString(R.string.music_library_one_track_txt);
        viewHolder.text1.setText(replaceUnknownArtistWithLocalizedString);
        viewHolder.text2.setText(string);
        enableListItem(view, viewHolder, true);
        setArtistArt(viewHolder, cursor, replaceUnknownArtistWithLocalizedString);
    }

    @Override // com.sonyericsson.music.library.LabelCursorAdapter
    protected LabelCursorAdapter.Indexer getIndexer() {
        return new LabelCursorAdapter.DefaultIndexer(ArtistsCursorWrapper.ARTIST_NAME_COLUMN);
    }

    @Override // com.sonyericsson.music.library.LabelCursorAdapter
    protected Object getItem(Context context, Cursor cursor) {
        int i;
        IndexCache indexCache = this.mLocalIndexCache;
        if (indexCache == null) {
            indexCache = new IndexCache();
            indexCache.mArtistNameColIndex = cursor.getColumnIndex(ArtistsCursorWrapper.ARTIST_NAME_COLUMN);
            indexCache.mArtistIdColIndex = cursor.getColumnIndex("_id");
            this.mLocalIndexCache = indexCache;
        }
        if (indexCache.mArtistIdColIndex <= -1 || (i = indexCache.mArtistNameColIndex) <= -1) {
            return null;
        }
        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(context, cursor.getString(i));
        long j = cursor.getLong(indexCache.mArtistIdColIndex);
        Uri artistArtUri = ArtistImageUtils.getArtistArtUri(replaceUnknownArtistWithLocalizedString);
        return new MenuUtils.ArtistData(j, replaceUnknownArtistWithLocalizedString, artistArtUri != null ? artistArtUri.toString() : null);
    }

    @Override // com.sonyericsson.music.library.LabelCursorAdapter
    public View newContentView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = View.inflate(context, R.layout.listitem_artists_list, null);
        ViewHolder viewHolder = new ViewHolder();
        inflate.setTag(viewHolder);
        viewHolder.text1 = (TextView) inflate.findViewById(R.id.text1);
        viewHolder.text2 = (TextView) inflate.findViewById(R.id.text2);
        viewHolder.image = (ImageView) inflate.findViewById(R.id.image);
        viewHolder.contextMenuTouchArea = (FrameLayout) inflate.findViewById(R.id.context_menu_touch_area);
        viewHolder.contextMenuIcon = (ImageView) inflate.findViewById(R.id.context_menu_icon);
        if (this.mShowContextMenu) {
            viewHolder.contextMenuTouchArea.setOnClickListener(this.mContextMenuIcon);
        } else {
            viewHolder.contextMenuTouchArea.setVisibility(8);
            viewHolder.contextMenuIcon.setVisibility(8);
        }
        return inflate;
    }
}
