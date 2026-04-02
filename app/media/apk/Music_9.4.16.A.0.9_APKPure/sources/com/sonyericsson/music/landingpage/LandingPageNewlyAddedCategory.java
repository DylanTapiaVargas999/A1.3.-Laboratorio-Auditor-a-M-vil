package com.sonyericsson.music.landingpage;

import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.landingpage.LandingPageCategory;
import com.sonyericsson.music.landingpage.LandingPageCategoryAdapter;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.ui.GridItemSpacingDecoration;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
class LandingPageNewlyAddedCategory extends LandingPageCategory {
    private RecyclerView mGridView;
    private GridItemSpacingDecoration mItemDecoration;

    /* renamed from: com.sonyericsson.music.landingpage.LandingPageNewlyAddedCategory$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType;

        static {
            int[] iArr = new int[LandingPageCategoryAdapter.CategoryItemType.values().length];
            $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType = iArr;
            try {
                iArr[LandingPageCategoryAdapter.CategoryItemType.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[LandingPageCategoryAdapter.CategoryItemType.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    private static class PopupMenuClickListener implements PopupMenu.OnMenuItemClickListener {
        private final MenuUtils.AlbumData mAlbumData;
        private final LandingPageCategoryAdapter.CategoryItemType mCategoryItemType;
        private final MusicActivity mMusicActivity;
        private final MenuUtils.PlaylistData mPlaylistData;

        PopupMenuClickListener(MusicActivity musicActivity, LandingPageCategoryAdapter.CategoryItemType categoryItemType, MenuUtils.AlbumData albumData, MenuUtils.PlaylistData playlistData) {
            this.mMusicActivity = musicActivity;
            this.mCategoryItemType = categoryItemType;
            this.mAlbumData = albumData;
            this.mPlaylistData = playlistData;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator = new GoogleAnalyticsDataAggregator(LandingPageFragment.TAG);
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[this.mCategoryItemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
                if (this.mPlaylistData != null) {
                    MenuUtils.onPlaylistContextItemSelected(this.mMusicActivity, menuItem.getItemId(), this.mPlaylistData, googleAnalyticsDataAggregator);
                }
            } else if (this.mAlbumData != null) {
                MenuUtils.onAlbumContextMenuSelected(this.mMusicActivity, menuItem.getItemId(), this.mAlbumData, googleAnalyticsDataAggregator);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LandingPageNewlyAddedCategory(MusicActivity musicActivity, ArtDecoder artDecoder, Cursor cursor, boolean z, NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        super(musicActivity, cursor);
        this.mAdapter = new NewlyAddedCategoryAdapter(musicActivity, artDecoder, this, getItemLimit(z), nowPlayingInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void deinit() {
        super.deinit();
        swapCursor(null);
        RecyclerView recyclerView = this.mGridView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
            this.mGridView.setLayoutManager(null);
            this.mGridView.setRecycledViewPool(null);
            this.mGridView.removeItemDecoration(this.mItemDecoration);
            this.mGridView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void destroy() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void init(RecyclerView.ViewHolder viewHolder, RecyclerView.RecycledViewPool recycledViewPool, int i) {
        provideAdapterWithPreLayoutValues(i);
        RecyclerView gridItemsView = ((GridCategoryHolder) viewHolder).getGridItemsView();
        this.mGridView = gridItemsView;
        gridItemsView.setRecycledViewPool(recycledViewPool);
        this.mGridView.setAdapter(this.mAdapter);
        int columnCount = getColumnCount();
        this.mGridView.setLayoutManager(new GridLayoutManager(this.mMusicActivity, columnCount));
        GridItemSpacingDecoration gridItemSpacingDecoration = new GridItemSpacingDecoration(0, columnCount, getGridSpacing(), UIUtils.isRTL(this.mMusicActivity));
        this.mItemDecoration = gridItemSpacingDecoration;
        this.mGridView.addItemDecoration(gridItemSpacingDecoration);
        swapInitialCursor();
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryButtonClick() {
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryItemClick(LandingPageItemData landingPageItemData) {
        if (landingPageItemData != null) {
            OpenAndPlayConditions openAndPlayConditions = new OpenAndPlayConditions();
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[landingPageItemData.getCategoryItemType().ordinal()];
            if (i == 1) {
                openAndPlayConditions.setShuffle(false).setTracksPosition(0);
                this.mMusicActivity.openAndPlayContent(landingPageItemData.getContainerUri(), openAndPlayConditions);
            } else if (i != 2) {
                return;
            } else {
                new LandingPageCategory.HandlePlaylistPlaybackAsyncTask(this.mMusicActivity, landingPageItemData.getContainerUri()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
            sendGoogleAnalyticsPlayEvent(GoogleAnalyticsConstants.Labels.LANDING_PAGE_NEWLY_ADDED, landingPageItemData.getCategoryItemType());
        }
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryItemLongClick(View view, LandingPageItemData landingPageItemData) {
        MenuUtils.AlbumData albumData;
        MenuUtils.PlaylistData playlistData;
        if (landingPageItemData != null) {
            LandingPageCategoryAdapter.CategoryItemType categoryItemType = landingPageItemData.getCategoryItemType();
            PopupMenu popupMenu = new PopupMenu(this.mMusicActivity, view);
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageCategoryAdapter$CategoryItemType[categoryItemType.ordinal()];
            ContextMenuBuilder contextMenuBuilder = null;
            if (i == 1) {
                albumData = new MenuUtils.AlbumData(landingPageItemData.getContainerId(), landingPageItemData.getContainerTitle(), landingPageItemData.getContainerSubTitle(), Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, String.valueOf(landingPageItemData.getContainerSubId())), landingPageItemData.getContainerArtUri());
                contextMenuBuilder = MenuUtils.getAlbumContextMenuBuilder(this.mMusicActivity, albumData, false).setOpenOption(true);
                playlistData = null;
            } else if (i != 2) {
                albumData = null;
                playlistData = null;
            } else {
                MenuUtils.PlaylistData playlistData2 = new MenuUtils.PlaylistData(null, landingPageItemData.getContainerData(), null, landingPageItemData.getContainerTitle(), -1L, String.valueOf(landingPageItemData.getContainerId()), (int) landingPageItemData.getContainerSubId());
                ContextMenuBuilder openOption = MenuUtils.getPlaylistMenuBuilder(this.mMusicActivity, playlistData2, false).setOpenOption(true);
                playlistData = playlistData2;
                albumData = null;
                contextMenuBuilder = openOption;
            }
            if (contextMenuBuilder != null) {
                contextMenuBuilder.build(popupMenu);
                popupMenu.show();
                popupMenu.setOnMenuItemClickListener(new PopupMenuClickListener(this.mMusicActivity, categoryItemType, albumData, playlistData));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null || !(viewHolder instanceof GridCategoryHolder)) {
            return;
        }
        ((GridCategoryHolder) viewHolder).getGridItemsView().setAdapter(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
        GridCategoryHolder gridCategoryHolder = (GridCategoryHolder) viewHolder;
        MusicActivity musicActivity = this.mMusicActivity;
        gridCategoryHolder.setCategoryTitleColor(musicActivity, !UIUtils.isUseDarkTheme(musicActivity), false);
        gridCategoryHolder.setCategoryTitle(this.mMusicActivity.getString(R.string.music_landing_page_category_newly_added));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public boolean shouldReinitialize(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null || this.mGridView == null) {
            return true;
        }
        return !this.mGridView.equals(((GridCategoryHolder) viewHolder).getGridItemsView()) || this.mGridView.getAdapter() == null;
    }
}
