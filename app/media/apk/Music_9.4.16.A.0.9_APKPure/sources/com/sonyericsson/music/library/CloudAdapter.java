package com.sonyericsson.music.library;

import android.content.Context;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.metadata.cloud.db.CloudFile;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class CloudAdapter extends RecyclerView.Adapter {
    private final ClickListener mClickListener;
    private Cursor mCursor;
    private final Drawable mDownloadDrawable;
    private final Drawable mFailedDrawable;
    private final Drawable mFolderDrawable;
    private final CloudListener mListener;
    private final String mMimeTypeFolder;
    private int mNbrOfFolders;
    private final Drawable mPendingDrawable;
    private final int mProgressBarColor;

    /* loaded from: classes.dex */
    private interface ClickListener {
        void onClick(int i);

        void onDownloadClick(int i);
    }

    /* loaded from: classes.dex */
    interface CloudListener {
        void onClick(CloudFile cloudFile, int i, int i2);

        void onDownloadClick(CloudFile cloudFile);
    }

    /* loaded from: classes.dex */
    private static class FileViewHolder extends RecyclerView.ViewHolder {
        private WeakReference<ClickListener> mClickListenerRef;
        private final Drawable mDownloadDrawable;
        private final Drawable mFailedDrawable;
        private final Drawable mFolderDrawable;
        private final ImageView mImageIndicator;
        private ImageView mImageView;
        private final View mIndicator;
        private final String mMimeTypeFolder;
        private final View.OnClickListener mOnDownloadClickListener;
        private final View.OnClickListener mOnTrackClickListener;
        private final View mPaddingEnd;
        private final View mPaddingStart;
        private final Drawable mPendingDrawable;
        private int mPosition;
        private final ProgressBar mProgressBar;
        private final int mProgressBarColor;
        private TextView mText1;
        private TextView mText2;

        FileViewHolder(View view, ClickListener clickListener, String str, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, int i) {
            super(view);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sonyericsson.music.library.CloudAdapter.FileViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ClickListener clickListener2 = (ClickListener) FileViewHolder.this.mClickListenerRef.get();
                    if (clickListener2 != null) {
                        clickListener2.onClick(FileViewHolder.this.mPosition);
                    }
                }
            };
            this.mOnTrackClickListener = onClickListener;
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.sonyericsson.music.library.CloudAdapter.FileViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ClickListener clickListener2 = (ClickListener) FileViewHolder.this.mClickListenerRef.get();
                    if (clickListener2 != null) {
                        clickListener2.onDownloadClick(FileViewHolder.this.mPosition);
                    }
                }
            };
            this.mOnDownloadClickListener = onClickListener2;
            this.mClickListenerRef = new WeakReference<>(clickListener);
            this.mMimeTypeFolder = str;
            this.mDownloadDrawable = drawable;
            this.mPendingDrawable = drawable2;
            this.mFailedDrawable = drawable3;
            this.mFolderDrawable = drawable4;
            this.mProgressBarColor = i;
            this.mText1 = (TextView) view.findViewById(R.id.text1);
            this.mText2 = (TextView) view.findViewById(R.id.text2);
            this.mImageView = (ImageView) view.findViewById(R.id.image);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
            this.mProgressBar = progressBar;
            progressBar.getIndeterminateDrawable().setColorFilter(i, PorterDuff.Mode.SRC_IN);
            ImageView imageView = (ImageView) view.findViewById(R.id.download_button);
            this.mImageIndicator = imageView;
            this.mIndicator = view.findViewById(R.id.indicator);
            View findViewById = view.findViewById(R.id.container);
            this.mPaddingStart = view.findViewById(R.id.space_start);
            this.mPaddingEnd = view.findViewById(R.id.space_end);
            findViewById.setOnClickListener(onClickListener);
            imageView.setOnClickListener(onClickListener2);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void bindViewHolder(android.database.Cursor r6, int r7) {
            /*
                Method dump skipped, instructions count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.CloudAdapter.FileViewHolder.bindViewHolder(android.database.Cursor, int):void");
        }
    }

    public CloudAdapter(CloudListener cloudListener, String str, Context context) {
        if (cloudListener == null) {
            throw new IllegalArgumentException("CloudListener can not be null");
        }
        this.mListener = cloudListener;
        this.mMimeTypeFolder = str;
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ic_cloud_download);
        this.mDownloadDrawable = drawable;
        Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.ic_cloud_queue);
        this.mPendingDrawable = drawable2;
        Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.ic_cloud_failed);
        this.mFailedDrawable = drawable3;
        Drawable drawable4 = ContextCompat.getDrawable(context, R.drawable.list_folder_icn);
        this.mFolderDrawable = drawable4;
        int icons = ThemeColor.icons(context);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable2.setColorFilter(icons, mode);
        drawable.setColorFilter(icons, mode);
        drawable3.setColorFilter(icons, mode);
        drawable4.setColorFilter(icons, mode);
        this.mProgressBarColor = ThemeColor.accent(context);
        this.mClickListener = new ClickListener() { // from class: com.sonyericsson.music.library.CloudAdapter.1
            @Override // com.sonyericsson.music.library.CloudAdapter.ClickListener
            public void onClick(int i) {
                if (CloudAdapter.this.mCursor == null || !CloudAdapter.this.mCursor.moveToPosition(i)) {
                    return;
                }
                CloudAdapter.this.mListener.onClick(new CloudFile(CloudAdapter.this.mCursor), CloudAdapter.this.mNbrOfFolders, CloudAdapter.this.mCursor.getPosition());
            }

            @Override // com.sonyericsson.music.library.CloudAdapter.ClickListener
            public void onDownloadClick(int i) {
                if (CloudAdapter.this.mCursor == null || !CloudAdapter.this.mCursor.moveToPosition(i)) {
                    return;
                }
                CloudAdapter.this.mListener.onDownloadClick(new CloudFile(CloudAdapter.this.mCursor));
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor = this.mCursor;
        if (cursor != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public int getNbrOfNotDownloadedFiles() {
        Cursor cursor = this.mCursor;
        int i = 0;
        if (cursor == null || !cursor.moveToFirst()) {
            return i;
        }
        int columnIndex = this.mCursor.getColumnIndex("mime_type");
        int columnIndex2 = this.mCursor.getColumnIndex(MusicInfoStore.CloudFiles.Columns.DOWNLOAD_STATE);
        do {
            if (!this.mMimeTypeFolder.equals(this.mCursor.getString(columnIndex)) && this.mCursor.getInt(columnIndex2) == 0) {
                i++;
            }
        } while (this.mCursor.moveToNext());
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isDownloaded(int i) {
        Cursor cursor = this.mCursor;
        if (cursor == null || !cursor.moveToPosition(i)) {
            return false;
        }
        Cursor cursor2 = this.mCursor;
        return cursor2.getInt(cursor2.getColumnIndex(MusicInfoStore.CloudFiles.Columns.DOWNLOAD_STATE)) == 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Cursor cursor = this.mCursor;
        if (cursor == null || !cursor.moveToPosition(i)) {
            return;
        }
        ((FileViewHolder) viewHolder).bindViewHolder(this.mCursor, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new FileViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cloud_file_list_item, viewGroup, false), this.mClickListener, this.mMimeTypeFolder, this.mDownloadDrawable, this.mPendingDrawable, this.mFailedDrawable, this.mFolderDrawable, this.mProgressBarColor);
    }

    public void swapData(Cursor cursor) {
        this.mCursor = cursor;
        this.mNbrOfFolders = 0;
        if (cursor == null || !cursor.moveToFirst()) {
            notifyDataSetChanged();
        }
        int columnIndex = this.mCursor.getColumnIndex("mime_type");
        do {
            if (this.mMimeTypeFolder.equals(this.mCursor.getString(columnIndex))) {
                this.mNbrOfFolders++;
            }
        } while (this.mCursor.moveToNext());
        notifyDataSetChanged();
    }
}
