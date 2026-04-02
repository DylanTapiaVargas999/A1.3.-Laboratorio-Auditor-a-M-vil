package com.sonyericsson.music.library;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.util.Pair;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.ScalingUtilities;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.metadata.provider.FilterQueryParams;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class PlaylistsAdapter extends RearrangeAdapter {
    private static final long PENDING_ART_DELAY = 50;
    private Context mContext;
    private final View.OnClickListener mContextMenuTouchAreaListener;
    private ArtDecoder mDecoder;
    private BitmapDrawable mDefaultPlaylistIconLocal;
    private int mImageHeight;
    private int mImageWidth;
    private boolean mIsManageMode;
    private final List<Pair> mManagedItems;
    private final List<Pair> mModifiedItems;
    private NowPlayingUpdater.NowPlayingInfo mNowPlayingInfo;
    private Runnable mPendingArtRunnable;
    private SparseArray<String> mPlaylistArtUris;
    final PlaylistsFragment mPlaylistsFragment;
    private boolean mShowContextMenu;
    private SparseArray<String> mSmartPlaylistArtUris;
    private DBUtils.PlaylistSortOrder mSortOrder;
    private Handler mhandler;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.library.PlaylistsAdapter$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType;

        static {
            int[] iArr = new int[SmartPlaylistUtils.SmartPlaylistType.values().length];
            $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType = iArr;
            try {
                iArr[SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.FAVOURITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PersistChangesTask extends AsyncTask<List<Pair>, Void, Boolean> {
        private final WeakReference<PlaylistsAdapter> mAdapterRef;
        private final Context mAppContext;
        private final WeakReference<PlaylistsFragment> mFragmentRef;

        PersistChangesTask(PlaylistsFragment playlistsFragment, PlaylistsAdapter playlistsAdapter) {
            this.mFragmentRef = new WeakReference<>(playlistsFragment);
            this.mAdapterRef = new WeakReference<>(playlistsAdapter);
            this.mAppContext = playlistsFragment.getActivity().getApplicationContext();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(List<Pair>... listArr) {
            List<Pair> list = listArr[0];
            PlaylistsAdapter playlistsAdapter = this.mAdapterRef.get();
            if (list.isEmpty()) {
                return Boolean.FALSE;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                boolean booleanValue = ((Boolean) list.get(i).second).booleanValue();
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_hidden", Integer.valueOf(!booleanValue));
                this.mAppContext.getContentResolver().update(MusicInfoStore.Playlists.getContentUri().buildUpon().appendQueryParameter(FilterQueryParams.Filter.FILTER_PATH.getParameter(), (String) list.get(i).first).build(), contentValues, null, null);
            }
            if (playlistsAdapter != null) {
                playlistsAdapter.clearChanges();
            }
            return Boolean.TRUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            PlaylistsFragment playlistsFragment;
            if (!bool.booleanValue() || (playlistsFragment = this.mFragmentRef.get()) == null) {
                return;
            }
            playlistsFragment.restartPlaylistsLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PlaylistsImageDecodedListener extends ArtDecoder.CachingColorOnDecodedListener {
        private final WeakReference<ImageView> mImageView;
        private final String mUrl;

        public PlaylistsImageDecodedListener(ImageView imageView, String str, PlaylistsAdapter playlistsAdapter, String str2, Context context) {
            super(Uri.parse(str), str2 != null ? str2.hashCode() : 0, context);
            this.mImageView = new WeakReference<>(imageView);
            this.mUrl = str;
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.CachingColorOnDecodedListener, com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public void onDecoded(Bitmap bitmap) {
            super.onDecoded(bitmap);
            ImageView imageView = this.mImageView.get();
            if (bitmap == null || imageView == null || !imageView.getTag().equals(this.mUrl)) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ViewHolder {
        final CheckBox mCheckbox;
        final ImageView mContextMenuIcon;
        final FrameLayout mContextMenuTouchArea;
        final ImageView mImage;
        final TextView mText1;
        final TextView mText2;

        ViewHolder(TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, CheckBox checkBox) {
            this.mText1 = textView;
            this.mText2 = textView2;
            this.mImage = imageView;
            this.mContextMenuIcon = imageView2;
            this.mContextMenuTouchArea = frameLayout;
            this.mCheckbox = checkBox;
        }
    }

    public PlaylistsAdapter(Activity activity, ArtDecoder artDecoder, boolean z) {
        super(activity);
        this.mShowContextMenu = true;
        this.mIsManageMode = false;
        this.mhandler = null;
        this.mContextMenuTouchAreaListener = new View.OnClickListener() { // from class: com.sonyericsson.music.library.PlaylistsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                view.showContextMenu();
            }
        };
        this.mManagedItems = new ArrayList();
        this.mModifiedItems = new ArrayList();
        init(activity, artDecoder);
        this.mShowContextMenu = z;
        this.mPlaylistsFragment = null;
    }

    public PlaylistsAdapter(Context context, PlaylistsFragment playlistsFragment, ArtDecoder artDecoder, boolean z, DBUtils.PlaylistSortOrder playlistSortOrder) {
        super(context, playlistSortOrder == DBUtils.PlaylistSortOrder.ALPHABETICAL ? PlaylistsCursorWrapper.PLAYLIST_NAME_COLUMN : null);
        this.mShowContextMenu = true;
        this.mIsManageMode = false;
        this.mhandler = null;
        this.mContextMenuTouchAreaListener = new View.OnClickListener() { // from class: com.sonyericsson.music.library.PlaylistsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                view.showContextMenu();
            }
        };
        this.mManagedItems = new ArrayList();
        this.mModifiedItems = new ArrayList();
        init(context, artDecoder);
        this.mIsManageMode = z;
        this.mShowContextMenu = !z;
        this.mSortOrder = playlistSortOrder;
        this.mPlaylistsFragment = playlistsFragment;
    }

    private void addOrUpdateModifiedItem(Pair pair) {
        if (!this.mModifiedItems.isEmpty()) {
            int i = 0;
            for (Pair pair2 : this.mModifiedItems) {
                if (((String) pair2.first).equals(pair.first)) {
                    this.mModifiedItems.set(i, pair);
                    return;
                }
                i++;
            }
        }
        this.mModifiedItems.add(pair);
    }

    private void enableListItem(View view, ViewHolder viewHolder, boolean z) {
        view.setClickable(!z);
        viewHolder.mText1.setEnabled(z);
        viewHolder.mText2.setEnabled(z);
        viewHolder.mContextMenuIcon.setEnabled(z);
        viewHolder.mContextMenuTouchArea.setEnabled(z);
    }

    private BitmapDrawable getDefaultPlaylistIcon(Context context) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), ScalingUtilities.createScaledBitmap(context.getResources(), R.drawable.music_list_default_playlist, this.mImageWidth, this.mImageHeight, ScalingUtilities.ScalingLogic.FIT));
        bitmapDrawable.setFilterBitmap(false);
        bitmapDrawable.setDither(false);
        return bitmapDrawable;
    }

    private String getPath(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("path"));
    }

    private String getPlaylistArtUri(Cursor cursor, SmartPlaylistUtils.SmartPlaylistType smartPlaylistType) {
        String str;
        SparseArray<String> sparseArray;
        if (smartPlaylistType != null && (sparseArray = this.mSmartPlaylistArtUris) != null) {
            int i = AnonymousClass2.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[smartPlaylistType.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    i2 = 3;
                    if (i == 3) {
                        str = sparseArray.get(2);
                    } else if (i != 4) {
                        return null;
                    }
                }
                str = sparseArray.get(i2);
            } else {
                str = sparseArray.get(0);
            }
        } else if (this.mPlaylistArtUris == null) {
            return null;
        } else {
            str = this.mPlaylistArtUris.get(cursor.getInt(cursor.getColumnIndex("_id")));
        }
        return str;
    }

    private void init(Context context, ArtDecoder artDecoder) {
        this.mContext = context;
        this.mImageWidth = context.getResources().getDimensionPixelSize(R.dimen.listitem_image_size);
        this.mImageHeight = context.getResources().getDimensionPixelSize(R.dimen.listitem_image_size);
        this.mDefaultPlaylistIconLocal = getDefaultPlaylistIcon(context);
        this.mDecoder = artDecoder;
    }

    private boolean isItemChecked(String str) {
        Pair next;
        if (!TextUtils.isEmpty(str) && !this.mModifiedItems.isEmpty()) {
            Iterator<Pair> it = this.mModifiedItems.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (str.equals(next.first)) {
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.mManagedItems.isEmpty()) {
            return false;
        }
        Iterator<Pair> it2 = this.mManagedItems.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (str.equals(next.first)) {
                return ((Boolean) next.second).booleanValue();
            }
        }
        return false;
    }

    private boolean isNowPlayingView(Uri uri) {
        Uri sourceUri;
        NowPlayingUpdater.NowPlayingInfo nowPlayingInfo = this.mNowPlayingInfo;
        return (nowPlayingInfo == null || (sourceUri = nowPlayingInfo.getSourceUri()) == null || !sourceUri.equals(uri)) ? false : true;
    }

    private static void setChecked(Context context, boolean z, CheckBox checkBox) {
        Drawable drawable;
        int secondaryText;
        checkBox.setChecked(z);
        if (z) {
            drawable = context.getResources().getDrawable(R.drawable.visible);
            secondaryText = ThemeColor.accent(context);
        } else {
            drawable = context.getResources().getDrawable(R.drawable.invisible);
            secondaryText = ThemeColor.secondaryText(context);
        }
        drawable.setColorFilter(secondaryText, PorterDuff.Mode.SRC_ATOP);
        checkBox.setButtonDrawable(drawable);
    }

    private boolean startLoadImage(ImageView imageView, String str, String str2, int i, int i2, boolean z) {
        imageView.setTag(str);
        return this.mDecoder.load(str, str2 != null ? str2.hashCode() : 0, i, i2, z ? null : str2, new PlaylistsImageDecodedListener(imageView, str, this, str2, this.mContext));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        if (startLoadImage(r0.mImage, r7, r8, r12.mImageWidth, r12.mImageHeight, r1 != null) == false) goto L50;
     */
    @Override // android.widget.CursorAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindView(android.view.View r13, android.content.Context r14, android.database.Cursor r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.PlaylistsAdapter.bindView(android.view.View, android.content.Context, android.database.Cursor):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearChanges() {
        this.mModifiedItems.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Pair> getModifiedItems() {
        return new ArrayList(this.mModifiedItems);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SmartPlaylistUtils.SmartPlaylistType getPlaylistType(int i) {
        Cursor cursor = (Cursor) getItem(i);
        if (cursor != null) {
            return DBUtils.getPlaylistType(cursor);
        }
        return null;
    }

    boolean isNowPlayingView(String str) {
        Uri sourceUri;
        String id;
        NowPlayingUpdater.NowPlayingInfo nowPlayingInfo = this.mNowPlayingInfo;
        if (nowPlayingInfo == null || (sourceUri = nowPlayingInfo.getSourceUri()) == null) {
            return false;
        }
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.getSmartPlaylistType(sourceUri);
        if (smartPlaylistType == null) {
            int playlistIdParam = MusicInfoStore.Playlists.getPlaylistIdParam(sourceUri);
            id = playlistIdParam != -1 ? String.valueOf(playlistIdParam) : null;
        } else {
            id = smartPlaylistType.getId();
        }
        return str != null && str.equals(id);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadPlaylistArtUriToAdapter(android.database.Cursor r6, boolean r7) {
        /*
            r5 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            if (r6 == 0) goto L2a
            boolean r1 = r6.moveToFirst()
            if (r1 == 0) goto L2a
            java.lang.String r1 = "playlist_id"
            int r1 = r6.getColumnIndex(r1)
            java.lang.String r2 = "playlist_art_uri"
            int r2 = r6.getColumnIndex(r2)
        L19:
            int r3 = r6.getInt(r1)
            java.lang.String r4 = r6.getString(r2)
            r0.put(r3, r4)
            boolean r3 = r6.moveToNext()
            if (r3 != 0) goto L19
        L2a:
            if (r7 == 0) goto L2f
            r5.mSmartPlaylistArtUris = r0
            goto L31
        L2f:
            r5.mPlaylistArtUris = r0
        L31:
            r5.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.PlaylistsAdapter.loadPlaylistArtUriToAdapter(android.database.Cursor, boolean):void");
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = View.inflate(context, R.layout.listitem_image_two_textlines_checkbox, null);
        TextView textView = (TextView) inflate.findViewById(R.id.text1);
        TextView textView2 = (TextView) inflate.findViewById(R.id.text2);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.image);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.context_menu_icon);
        FrameLayout frameLayout = (FrameLayout) inflate.findViewById(R.id.context_menu_touch_area);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox);
        inflate.setTag(new ViewHolder(textView, textView2, imageView, imageView2, frameLayout, checkBox));
        if (this.mShowContextMenu) {
            frameLayout.setOnClickListener(this.mContextMenuTouchAreaListener);
        } else {
            imageView2.setVisibility(8);
            frameLayout.setVisibility(8);
            if (this.mIsManageMode) {
                checkBox.setVisibility(0);
            }
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void persistChanges() {
        if (this.mModifiedItems.isEmpty()) {
            return;
        }
        new PersistChangesTask(this.mPlaylistsFragment, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.mModifiedItems);
    }

    public void removeCallbacks() {
        Runnable runnable;
        Handler handler = this.mhandler;
        if (handler == null || (runnable = this.mPendingArtRunnable) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.mhandler = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsManageMode(boolean z, DBUtils.PlaylistSortOrder playlistSortOrder) {
        this.mIsManageMode = z;
        this.mSortOrder = playlistSortOrder;
        this.mShowContextMenu = !z;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setManagedItems(List<Pair> list) {
        this.mManagedItems.clear();
        this.mManagedItems.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setModifiedItems(List<Pair> list) {
        this.mModifiedItems.clear();
        this.mModifiedItems.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        this.mNowPlayingInfo = nowPlayingInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSortOrder(DBUtils.PlaylistSortOrder playlistSortOrder) {
        this.mSortOrder = playlistSortOrder;
        setSortIndex(playlistSortOrder == DBUtils.PlaylistSortOrder.ALPHABETICAL ? PlaylistsCursorWrapper.PLAYLIST_NAME_COLUMN : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean toggleItemMarked(View view, int i) {
        if (this.mManagedItems.isEmpty()) {
            return false;
        }
        String str = (String) this.mManagedItems.get(i).first;
        boolean isItemChecked = isItemChecked(str);
        boolean z = !isItemChecked;
        setChecked(view.getContext(), z, ((ViewHolder) view.getTag()).mCheckbox);
        addOrUpdateModifiedItem(new Pair(str, Boolean.valueOf(z)));
        return isItemChecked;
    }
}
