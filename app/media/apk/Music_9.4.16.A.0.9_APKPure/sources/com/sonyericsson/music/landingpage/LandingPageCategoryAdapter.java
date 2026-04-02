package com.sonyericsson.music.landingpage;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.ui.LandingPageItemView;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.LongRunningTasks;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class LandingPageCategoryAdapter extends RecyclerView.Adapter {
    static final int CATEGORY_ADAPTER_VIEW_TYPE_GRID_LAYOUT = 1;
    static final int CATEGORY_ADAPTER_VIEW_TYPE_LINEAR_LAYOUT = 0;
    static final int NO_LIMIT = -1;
    static final int NO_VALUE_SET = -1;
    static final int PAYLOAD_NOW_PLAYING = 1;
    private final ArtDecoder mArtDecoder;
    private int mCalculatedItemWidth = -1;
    final Context mContext;
    private Cursor mCursor;
    private final CategoryClickListener mItemClickListener;
    private final int mMaxCount;
    private NowPlayingUpdater.NowPlayingInfo mNowPlayingInfo;
    private final int mViewType;

    /* renamed from: com.sonyericsson.music.landingpage.LandingPageCategoryAdapter$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType;

        static {
            int[] iArr = new int[CategoryItemType.values().length];
            $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType = iArr;
            try {
                iArr[CategoryItemType.TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.ARTIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.GENRE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.SMART_PLAYLIST_FAVORITES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.SMART_PLAYLIST_MOST_PLAYED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.SMART_PLAYLIST_NEWLY_ADDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[CategoryItemType.SMART_PLAYLIST_RECENTLY_PLAYED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ArtDecoderListener extends ArtDecoder.OnDecodedListener {
        private final LandingPageCategoryItemArt mArt;
        private final Uri mBitmapUri;
        private final Context mContext;
        private final ItemViewHolder mViewHolder;

        ArtDecoderListener(ItemViewHolder itemViewHolder, LandingPageCategoryItemArt landingPageCategoryItemArt, Context context) {
            this.mContext = context.getApplicationContext();
            this.mBitmapUri = landingPageCategoryItemArt.getArtUri();
            this.mViewHolder = itemViewHolder;
            this.mArt = landingPageCategoryItemArt;
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public void onDecoded(Bitmap bitmap) {
            ItemViewHolder itemViewHolder = this.mViewHolder;
            if (itemViewHolder != null) {
                LandingPageItemView landingPageItemView = itemViewHolder.mItem;
                if (landingPageItemView.getTag() == null || !landingPageItemView.getTag().equals(Integer.valueOf(this.mArt.getImageViewIdentifier()))) {
                    return;
                }
                if (bitmap == null) {
                    bitmap = BitmapFactory.decodeResource(this.mContext.getResources(), this.mArt.getDefaultArtId());
                    LandingPageArtUriCache.getInstance().addDefaultToCache(this.mBitmapUri);
                }
                landingPageItemView.setAlbumArt(bitmap);
                landingPageItemView.setTag(null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface AsyncUriProcessor {
        Uri getImageUri(Context context);

        Uri getProcessingUri();
    }

    /* loaded from: classes.dex */
    public interface CategoryClickListener {
        void onCategoryButtonClick();

        void onCategoryItemClick(LandingPageItemData landingPageItemData);

        void onCategoryItemLongClick(View view, LandingPageItemData landingPageItemData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum CategoryItemType {
        ALBUM,
        ARTIST,
        FOLDER,
        PLAYLIST,
        GENRE,
        SMART_PLAYLIST_RECENTLY_PLAYED,
        SMART_PLAYLIST_MOST_PLAYED,
        SMART_PLAYLIST_NEWLY_ADDED,
        SMART_PLAYLIST_FAVORITES,
        TRACK,
        NONE
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ItemViewHolder extends RecyclerView.ViewHolder implements LandingPageItemView.OnClickListener {
        private WeakReference<CategoryClickListener> mClickListenerRef;
        private final LandingPageItemView mItem;
        private LandingPageItemData mItemData;

        ItemViewHolder(View view, int i) {
            super(view);
            if (i != -1) {
                ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.item_container);
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = i;
                viewGroup.setLayoutParams(layoutParams);
            }
            this.mItem = (LandingPageItemView) view;
        }

        @Override // com.sonyericsson.music.ui.LandingPageItemView.OnClickListener
        public void onContextMenuClicked(View view) {
            onItemLongPressed(view);
        }

        @Override // com.sonyericsson.music.ui.LandingPageItemView.OnClickListener
        public void onItemClicked(View view) {
            CategoryClickListener categoryClickListener;
            WeakReference<CategoryClickListener> weakReference = this.mClickListenerRef;
            if (weakReference == null || (categoryClickListener = weakReference.get()) == null || this.mItemData.getContainerUri() == null) {
                return;
            }
            categoryClickListener.onCategoryItemClick(this.mItemData);
        }

        @Override // com.sonyericsson.music.ui.LandingPageItemView.OnClickListener
        public void onItemLongPressed(View view) {
            CategoryClickListener categoryClickListener;
            WeakReference<CategoryClickListener> weakReference = this.mClickListenerRef;
            if (weakReference == null || (categoryClickListener = weakReference.get()) == null || this.mItemData.getContainerUri() == null) {
                return;
            }
            categoryClickListener.onCategoryItemLongClick(view, this.mItemData);
        }

        void resetItemViewHolder() {
            this.mItem.setClickListener(null);
            WeakReference<CategoryClickListener> weakReference = this.mClickListenerRef;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.mClickListenerRef = null;
            this.mItem.setAlbumArt(null);
            this.mItem.setTag(null);
            this.mItem.setTitle(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mItem.setSubtitle(GoogleAnalyticsConstants.EMPTY_LABEL);
            setHDAudioVisibility(false);
            setNowPlaying(null);
        }

        void setHDAudioVisibility(boolean z) {
            this.mItem.setShowHiResBadge(z);
        }

        void setItemData(LandingPageItemData landingPageItemData) {
            this.mItemData = landingPageItemData;
        }

        void setItemViewClickListener(CategoryClickListener categoryClickListener) {
            this.mItem.setClickListener(this);
            WeakReference<CategoryClickListener> weakReference = this.mClickListenerRef;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.mClickListenerRef = new WeakReference<>(categoryClickListener);
        }

        void setNowPlaying(NowPlayingUpdater.NowPlayingInfo.State state) {
            LandingPageItemView landingPageItemView;
            LandingPageItemView.State state2;
            if (state != null) {
                if (state.isInLoadingState()) {
                    landingPageItemView = this.mItem;
                    state2 = LandingPageItemView.State.LOADING;
                } else if (state.isInPlayingState()) {
                    landingPageItemView = this.mItem;
                    state2 = LandingPageItemView.State.PLAYING;
                } else if (state.isInPausedState()) {
                    landingPageItemView = this.mItem;
                    state2 = LandingPageItemView.State.PAUSED;
                }
                landingPageItemView.setPlayingState(state2);
            }
            landingPageItemView = this.mItem;
            state2 = LandingPageItemView.State.IDLE;
            landingPageItemView.setPlayingState(state2);
        }

        void setSubTitle(String str) {
            this.mItem.setSubtitle(str);
        }

        void setTitle(String str) {
            this.mItem.setTitle(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ProcessUri extends AsyncTask<Pair<LandingPageCategoryItemArt, ItemViewHolder>, Void, Pair<LandingPageCategoryItemArt, ItemViewHolder>> {
        private final WeakReference<LandingPageCategoryAdapter> mAdapterRef;
        private final WeakReference<MusicActivity> mMusicActivityRef;

        ProcessUri(MusicActivity musicActivity, LandingPageCategoryAdapter landingPageCategoryAdapter) {
            this.mMusicActivityRef = new WeakReference<>(musicActivity);
            this.mAdapterRef = new WeakReference<>(landingPageCategoryAdapter);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Pair<LandingPageCategoryItemArt, ItemViewHolder> doInBackground(Pair<LandingPageCategoryItemArt, ItemViewHolder>... pairArr) {
            AsyncUriProcessor uriProcessor;
            Pair<LandingPageCategoryItemArt, ItemViewHolder> pair = pairArr[0];
            LandingPageCategoryItemArt landingPageCategoryItemArt = (LandingPageCategoryItemArt) pair.first;
            ItemViewHolder itemViewHolder = (ItemViewHolder) pair.second;
            MusicActivity musicActivity = this.mMusicActivityRef.get();
            if (landingPageCategoryItemArt == null || landingPageCategoryItemArt.getUriProcessor() == null || musicActivity == null || (uriProcessor = landingPageCategoryItemArt.getUriProcessor()) == null) {
                return null;
            }
            Uri processingUri = uriProcessor.getProcessingUri();
            Uri imageUri = uriProcessor.getImageUri(musicActivity);
            LandingPageArtUriCache landingPageArtUriCache = LandingPageArtUriCache.getInstance();
            if (imageUri != null) {
                landingPageArtUriCache.addUriToCache(processingUri, imageUri);
            } else {
                landingPageArtUriCache.addDefaultToCache(processingUri);
            }
            landingPageCategoryItemArt.finalizeArtUri(imageUri);
            return new Pair<>(landingPageCategoryItemArt, itemViewHolder);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Pair<LandingPageCategoryItemArt, ItemViewHolder> pair) {
            MusicActivity musicActivity = this.mMusicActivityRef.get();
            LandingPageCategoryAdapter landingPageCategoryAdapter = this.mAdapterRef.get();
            if (musicActivity == null || musicActivity.isFinishing() || landingPageCategoryAdapter == null) {
                return;
            }
            if (pair == null) {
                landingPageCategoryAdapter.setArtAndColor(null, null);
            } else {
                landingPageCategoryAdapter.setArtAndColor((LandingPageCategoryItemArt) pair.first, (ItemViewHolder) pair.second);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LandingPageCategoryAdapter(Context context, ArtDecoder artDecoder, CategoryClickListener categoryClickListener, int i, NowPlayingUpdater.NowPlayingInfo nowPlayingInfo, int i2) {
        this.mContext = context;
        this.mMaxCount = i;
        this.mNowPlayingInfo = nowPlayingInfo;
        this.mViewType = i2;
        if (artDecoder == null) {
            throw new InvalidParameterException();
        }
        this.mArtDecoder = artDecoder;
        this.mItemClickListener = categoryClickListener;
    }

    private void processUriAsync(Context context, LandingPageCategoryItemArt landingPageCategoryItemArt, ItemViewHolder itemViewHolder) {
        if (LongRunningTasks.isOKToRunUITask()) {
            new ProcessUri((MusicActivity) context, this).executeOnExecutor(LongRunningTasks.LRT_THREAD_POOL_EXECUTOR, new Pair(landingPageCategoryItemArt, itemViewHolder));
        }
    }

    LandingPageItemData createItemData(Cursor cursor, int i, LandingPageCategoryItemArt landingPageCategoryItemArt) {
        LandingPageItemData landingPageItemData = new LandingPageItemData();
        landingPageItemData.setCategoryItemType(getCategoryItemType(cursor));
        landingPageItemData.setContainerUri(getContainerUri(cursor));
        landingPageItemData.setContainerId(getContainerId(cursor));
        landingPageItemData.setContainerSubId(getContainerSubId(cursor));
        landingPageItemData.setContainerTitle(getContainerTitle(cursor));
        landingPageItemData.setContainerSubTitle(getContainerSubTitle(cursor));
        landingPageItemData.setContainerData(getContainerData(cursor));
        landingPageItemData.setContainerArtUri(landingPageCategoryItemArt != null ? landingPageCategoryItemArt.getArtUri() : null);
        landingPageItemData.setItemViewPosition(i);
        return landingPageItemData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String createItemSubString(CategoryItemType categoryItemType, String str) {
        int i;
        Resources resources = this.mContext.getResources();
        switch (AnonymousClass1.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[categoryItemType.ordinal()]) {
            case 1:
                if (str == null) {
                    i = R.string.music_song_type;
                    break;
                } else {
                    return str;
                }
            case 2:
                if (str == null) {
                    i = R.string.music_album_type;
                    break;
                } else {
                    return str;
                }
            case 3:
                i = R.string.music_artist_type;
                break;
            case 4:
                i = R.string.music_folder_type;
                break;
            case 5:
                i = R.string.music_playlist_type;
                break;
            case 6:
                i = R.string.music_genre_type;
                break;
            default:
                return null;
        }
        return resources.getString(i);
    }

    abstract LandingPageCategoryItemArt getArtData(Cursor cursor);

    abstract CategoryItemType getCategoryItemType(Cursor cursor);

    abstract String getContainerData(Cursor cursor);

    abstract long getContainerId(Cursor cursor);

    abstract long getContainerSubId(Cursor cursor);

    abstract String getContainerSubTitle(Cursor cursor);

    abstract String getContainerTitle(Cursor cursor);

    abstract Uri getContainerUri(Cursor cursor);

    public Cursor getCurrentData() {
        return this.mCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDefaultResource(CategoryItemType categoryItemType) {
        switch (AnonymousClass1.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[categoryItemType.ordinal()]) {
            case 2:
                return R.drawable.landing_album_default;
            case 3:
                return R.drawable.landing_artist_default;
            case 4:
                return R.drawable.landing_folder_default;
            case 5:
                return R.drawable.landing_playlist_default;
            case 6:
                return R.drawable.landing_genre_default;
            case 7:
                return R.drawable.music_lib_playlist_favourites;
            case 8:
                return R.drawable.music_lib_most_played_playlist;
            case 9:
                return R.drawable.music_lib_newly_added_playlist;
            case 10:
                return R.drawable.music_lib_recently_played_playlist;
            default:
                return R.drawable.landing_default_art;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor = this.mCursor;
        if (cursor == null || cursor.isClosed()) {
            return 0;
        }
        return this.mMaxCount == -1 ? this.mCursor.getCount() : Math.min(this.mCursor.getCount(), this.mMaxCount);
    }

    abstract String getItemTitle(Cursor cursor);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.mViewType;
    }

    abstract String getSubString(Cursor cursor);

    abstract NowPlayingUpdater.NowPlayingInfo.State isNowPlayingItem(Cursor cursor, NowPlayingUpdater.NowPlayingInfo nowPlayingInfo);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(viewHolder, i, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        Cursor cursor = this.mCursor;
        if (cursor == null || !cursor.moveToPosition(i)) {
            itemViewHolder.resetItemViewHolder();
            return;
        }
        boolean z = false;
        if (list != null) {
            for (Object obj : list) {
                if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                    z = true;
                }
            }
        }
        LandingPageCategoryItemArt artData = getArtData(this.mCursor);
        if (!z) {
            String itemTitle = getItemTitle(this.mCursor);
            itemViewHolder.setTitle(itemTitle);
            String subString = getSubString(this.mCursor);
            itemViewHolder.setSubTitle(subString);
            itemViewHolder.setHDAudioVisibility(showHDAudioIndicator(this.mCursor));
            itemViewHolder.itemView.setContentDescription(itemTitle + " " + subString);
            setArtAndColor(artData, itemViewHolder);
        }
        itemViewHolder.setItemData(createItemData(this.mCursor, i, artData));
        itemViewHolder.setItemViewClickListener(this.mItemClickListener);
        NowPlayingUpdater.NowPlayingInfo nowPlayingInfo = this.mNowPlayingInfo;
        itemViewHolder.setNowPlaying(nowPlayingInfo != null ? isNowPlayingItem(this.mCursor, nowPlayingInfo) : null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.landing_page_list_item, viewGroup, false);
        return i == 0 ? new ItemViewHolder(inflate, this.mCalculatedItemWidth) : new ItemViewHolder(inflate, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        ((ItemViewHolder) viewHolder).resetItemViewHolder();
    }

    void setArtAndColor(LandingPageCategoryItemArt landingPageCategoryItemArt, ItemViewHolder itemViewHolder) {
        if (landingPageCategoryItemArt == null || itemViewHolder == null) {
            return;
        }
        LandingPageItemView landingPageItemView = itemViewHolder.mItem;
        if (landingPageItemView.getTag() == null || landingPageItemView.getTag().equals(Integer.valueOf(landingPageCategoryItemArt.getImageViewIdentifier()))) {
            landingPageItemView.setTag(Integer.valueOf(landingPageCategoryItemArt.getImageViewIdentifier()));
            if (landingPageCategoryItemArt.getArtUri() != null) {
                Uri artUri = landingPageCategoryItemArt.getArtUri();
                int artCacheHashCode = landingPageCategoryItemArt.getArtCacheHashCode();
                String generativeArtworkString = landingPageCategoryItemArt.getGenerativeArtworkString();
                Uri cacheByUri = LandingPageArtUriCache.getInstance().getCacheByUri(artUri);
                if (cacheByUri == null || !cacheByUri.equals(Uri.EMPTY)) {
                    ArtDecoder artDecoder = this.mArtDecoder;
                    String uri = artUri.toString();
                    int i = this.mCalculatedItemWidth;
                    artDecoder.load(uri, artCacheHashCode, i, i, generativeArtworkString, new ArtDecoderListener(itemViewHolder, landingPageCategoryItemArt, this.mContext));
                    return;
                }
            } else if (landingPageCategoryItemArt.getUriProcessor() != null) {
                Uri cacheByUri2 = LandingPageArtUriCache.getInstance().getCacheByUri(landingPageCategoryItemArt.getUriProcessor().getProcessingUri());
                if (cacheByUri2 == null) {
                    processUriAsync(this.mContext, landingPageCategoryItemArt, itemViewHolder);
                    return;
                } else if (!cacheByUri2.equals(Uri.EMPTY)) {
                    landingPageCategoryItemArt.finalizeArtUri(cacheByUri2);
                    setArtAndColor(landingPageCategoryItemArt, itemViewHolder);
                    return;
                }
            }
            setDefaultArt(landingPageCategoryItemArt, itemViewHolder);
        }
    }

    public void setCalculatedItemWidth(int i) {
        this.mCalculatedItemWidth = i;
    }

    void setDefaultArt(LandingPageCategoryItemArt landingPageCategoryItemArt, ItemViewHolder itemViewHolder) {
        int defaultArtId;
        if (landingPageCategoryItemArt == null || itemViewHolder == null || (defaultArtId = landingPageCategoryItemArt.getDefaultArtId()) == 0) {
            return;
        }
        itemViewHolder.mItem.setAlbumArt(BitmapFactory.decodeResource(this.mContext.getResources(), defaultArtId));
        itemViewHolder.mItem.setTag(null);
    }

    public void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        this.mNowPlayingInfo = nowPlayingInfo;
    }

    boolean showDlnaIndicator(Context context, Cursor cursor) {
        return false;
    }

    abstract boolean showHDAudioIndicator(Cursor cursor);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void swapCursor(Cursor cursor) {
        if (cursor == this.mCursor) {
            return;
        }
        this.mCursor = cursor;
        notifyDataSetChanged();
    }
}
