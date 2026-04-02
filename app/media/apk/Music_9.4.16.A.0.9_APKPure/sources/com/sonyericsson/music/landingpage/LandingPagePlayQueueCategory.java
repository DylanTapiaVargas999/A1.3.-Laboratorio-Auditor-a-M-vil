package com.sonyericsson.music.landingpage;

import android.database.Cursor;
import android.net.Uri;
import android.os.Parcelable;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.RetainManager;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.TrackActions;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.landingpage.LandingPageCategoryAdapter;
import com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.playqueue.PlayqueueFragment;
import com.sonyericsson.music.ui.GridItemSpacingDecoration;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
class LandingPagePlayQueueCategory extends LandingPageCategory implements MusicActivity.ArtResetListener, MusicActivity.MusicInfoEditListener {
    private static final String PLAYQUEUE_CATEGORY_RETAIN_LAYOUT_MANAGER_STATE = "playqueue_category_retain_layout_manager_state";
    public static final String PLAYQUEUE_CATEGORY_RETAIN_POSITION = "playqueue_category_retain_position";
    private boolean mAllowScrolling;
    private GridItemSpacingDecoration mItemDecoration;
    private PlayqueueLinearLayoutManager mLayoutManager;
    private boolean mLayoutManagerStateRetained;
    private NowPlayingUpdater.NowPlayingInfo mNowPlayingInfo;
    private final boolean mOrientationchange;
    private RecyclerView mPQItems;
    private boolean mTrackStartedFromPlayqueueUI;

    /* renamed from: com.sonyericsson.music.landingpage.LandingPagePlayQueueCategory$2  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$landingpage$LandingPageFragmentLifecycleStateChange$LifecycleState;

        static {
            int[] iArr = new int[LandingPageFragmentLifecycleStateChange.LifecycleState.values().length];
            $SwitchMap$com$sonyericsson$music$landingpage$LandingPageFragmentLifecycleStateChange$LifecycleState = iArr;
            try {
                iArr[LandingPageFragmentLifecycleStateChange.LifecycleState.ON_SAVE_INSTANCE_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$LandingPageFragmentLifecycleStateChange$LifecycleState[LandingPageFragmentLifecycleStateChange.LifecycleState.ON_DESTROY_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LandingPagePlayQueueCategory(MusicActivity musicActivity, ArtDecoder artDecoder, Cursor cursor, NowPlayingUpdater.NowPlayingInfo nowPlayingInfo, boolean z) {
        super(musicActivity, cursor);
        this.mNowPlayingInfo = nowPlayingInfo;
        this.mAdapter = new PlayqueueCategoryAdapter(musicActivity, artDecoder, this, nowPlayingInfo);
        this.mMusicActivity.addOnArtResetListener(this);
        this.mMusicActivity.addOnMusicInfoEditListener(this);
        this.mOrientationchange = z;
        if (z) {
            return;
        }
        RetainManager.getInstance().remove(PLAYQUEUE_CATEGORY_RETAIN_LAYOUT_MANAGER_STATE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void deinit() {
        super.deinit();
        swapCursor(null);
        RecyclerView recyclerView = this.mPQItems;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
            this.mPQItems.setLayoutManager(null);
            this.mPQItems.setRecycledViewPool(null);
            this.mPQItems.removeItemDecoration(this.mItemDecoration);
            this.mPQItems = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void destroy() {
        this.mMusicActivity.removeOnArtResetListener(this);
        this.mMusicActivity.removeOnMusicInfoEditListener();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void init(RecyclerView.ViewHolder viewHolder, RecyclerView.RecycledViewPool recycledViewPool, int i) {
        PlayqueueLinearLayoutManager playqueueLinearLayoutManager;
        int intValue;
        provideAdapterWithPreLayoutValues(i);
        if (viewHolder instanceof PlayQueueCategoryHolder) {
            RecyclerView playQueueItemsView = ((PlayQueueCategoryHolder) viewHolder).getPlayQueueItemsView();
            this.mPQItems = playQueueItemsView;
            playQueueItemsView.setRecycledViewPool(recycledViewPool);
            this.mPQItems.setAdapter(this.mAdapter);
            GridItemSpacingDecoration gridItemSpacingDecoration = new GridItemSpacingDecoration(getGridSpacing(), UIUtils.isRTL(this.mMusicActivity));
            this.mItemDecoration = gridItemSpacingDecoration;
            this.mPQItems.addItemDecoration(gridItemSpacingDecoration);
            this.mLayoutManager = new PlayqueueLinearLayoutManager(this.mMusicActivity, 0, false);
            Parcelable parcelable = (Parcelable) RetainManager.getInstance().remove(PLAYQUEUE_CATEGORY_RETAIN_LAYOUT_MANAGER_STATE);
            if (parcelable != null) {
                this.mLayoutManager.onRestoreInstanceState(parcelable);
                this.mLayoutManagerStateRetained = true;
            } else {
                NowPlayingUpdater.NowPlayingInfo nowPlayingInfo = this.mNowPlayingInfo;
                if (nowPlayingInfo != null) {
                    playqueueLinearLayoutManager = this.mLayoutManager;
                    intValue = nowPlayingInfo.getPlayQueuePosition();
                } else {
                    Integer num = (Integer) RetainManager.getInstance().remove(PLAYQUEUE_CATEGORY_RETAIN_POSITION);
                    if (num != null) {
                        playqueueLinearLayoutManager = this.mLayoutManager;
                        intValue = num.intValue();
                    }
                }
                playqueueLinearLayoutManager.scrollToPositionWithOffset(intValue, 0);
            }
            this.mPQItems.setLayoutManager(this.mLayoutManager);
            swapInitialCursor();
        }
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategory, com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange
    public void notifyParentFragmentLifecycleChange(LandingPageFragmentLifecycleStateChange.LifecycleState lifecycleState, RecyclerView.ViewHolder viewHolder) {
        int i = AnonymousClass2.$SwitchMap$com$sonyericsson$music$landingpage$LandingPageFragmentLifecycleStateChange$LifecycleState[lifecycleState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.mLayoutManager != null) {
                    RetainManager.getInstance().put(PLAYQUEUE_CATEGORY_RETAIN_LAYOUT_MANAGER_STATE, this.mLayoutManager.onSaveInstanceState());
                }
                if (this.mNowPlayingInfo != null) {
                    RetainManager.getInstance().put(PLAYQUEUE_CATEGORY_RETAIN_POSITION, Integer.valueOf(this.mNowPlayingInfo.getPlayQueuePosition()));
                }
                this.mMusicActivity.removeOnArtResetListener(this);
                this.mMusicActivity.removeOnMusicInfoEditListener();
            }
        } else if (this.mLayoutManager != null) {
            RetainManager.getInstance().put(PLAYQUEUE_CATEGORY_RETAIN_LAYOUT_MANAGER_STATE, this.mLayoutManager.onSaveInstanceState());
        }
        super.notifyParentFragmentLifecycleChange(lifecycleState, viewHolder);
    }

    @Override // com.sonyericsson.music.MusicActivity.ArtResetListener
    public void onArtReset(boolean z, boolean z2) {
        LandingPageCategoryAdapter landingPageCategoryAdapter = this.mAdapter;
        if (landingPageCategoryAdapter == null || !z) {
            return;
        }
        landingPageCategoryAdapter.notifyDataSetChanged();
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryButtonClick() {
        this.mMusicActivity.getMusicFragmentManager().openFragment(PlayqueueFragment.newInstance(), PlayqueueFragment.TAG, false, true);
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryItemClick(LandingPageItemData landingPageItemData) {
        if (landingPageItemData != null) {
            LandingPageCategoryAdapter.CategoryItemType categoryItemType = landingPageItemData.getCategoryItemType();
            LandingPageCategoryAdapter.CategoryItemType categoryItemType2 = LandingPageCategoryAdapter.CategoryItemType.TRACK;
            if (categoryItemType == categoryItemType2) {
                OpenAndPlayConditions openAndPlayConditions = new OpenAndPlayConditions();
                openAndPlayConditions.setShuffle(false).setTracksPosition(landingPageItemData.getItemViewPosition());
                this.mMusicActivity.playPQTrack(landingPageItemData.getContainerUri(), openAndPlayConditions);
                this.mTrackStartedFromPlayqueueUI = true;
                sendGoogleAnalyticsPlayEvent(GoogleAnalyticsConstants.Labels.LANDING_PAGE_PLAY_QUEUE, categoryItemType2);
            }
        }
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.CategoryClickListener
    public void onCategoryItemLongClick(View view, final LandingPageItemData landingPageItemData) {
        if (landingPageItemData != null) {
            Uri containerArtUri = landingPageItemData.getContainerArtUri();
            Uri containerUri = landingPageItemData.getContainerUri();
            final MenuUtils.TrackData trackData = new MenuUtils.TrackData(containerArtUri, containerUri, landingPageItemData.getArtistUri(), landingPageItemData.getAlbumUri(), landingPageItemData.getTrackName(), landingPageItemData.getArtistName(), landingPageItemData.getAlbumName(), DBUtils.isMediaStoreUri(containerUri));
            ContextMenuBuilder landingpagePlayqueueTrackMenuBuilder = MenuUtils.getLandingpagePlayqueueTrackMenuBuilder(this.mMusicActivity, trackData);
            PopupMenu popupMenu = new PopupMenu(this.mMusicActivity, view);
            landingpagePlayqueueTrackMenuBuilder.build(popupMenu);
            popupMenu.show();
            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.sonyericsson.music.landingpage.LandingPagePlayQueueCategory.1
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    if (menuItem.getItemId() != 20) {
                        MenuUtils.onTrackContextItemSelected(LandingPagePlayQueueCategory.this.mMusicActivity, menuItem.getItemId(), trackData, landingPageItemData.getItemViewPosition(), new GoogleAnalyticsDataAggregator(LandingPageFragment.TAG));
                        return true;
                    } else if (trackData.isLocal()) {
                        TrackActions.launchEditMusicInfoWithResult(LandingPagePlayQueueCategory.this.mMusicActivity, Long.parseLong(trackData.getTrackUri().getLastPathSegment()), 6);
                        return true;
                    } else {
                        return true;
                    }
                }
            });
        }
    }

    @Override // com.sonyericsson.music.MusicActivity.MusicInfoEditListener
    public void onMusicInfoEdit(boolean z) {
        LandingPageCategoryAdapter landingPageCategoryAdapter = this.mAdapter;
        if (landingPageCategoryAdapter == null || !z) {
            return;
        }
        landingPageCategoryAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof PlayQueueCategoryHolder) {
            PlayQueueCategoryHolder playQueueCategoryHolder = (PlayQueueCategoryHolder) viewHolder;
            playQueueCategoryHolder.resetTitleColorAnimation();
            playQueueCategoryHolder.removeCategoryButtonListener();
            playQueueCategoryHolder.getPlayQueueItemsView().setAdapter(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        if (nowPlayingInfo != null && this.mNowPlayingInfo != null && (nowPlayingInfo.getPlayQueuePosition() != this.mNowPlayingInfo.getPlayQueuePosition() || ((nowPlayingInfo.getTrackUri() != null && !nowPlayingInfo.getTrackUri().equals(this.mNowPlayingInfo.getTrackUri())) || (nowPlayingInfo.getSourceUri() != null && !nowPlayingInfo.getSourceUri().equals(this.mNowPlayingInfo.getSourceUri()))))) {
            this.mAllowScrolling = !this.mTrackStartedFromPlayqueueUI;
        }
        this.mNowPlayingInfo = nowPlayingInfo;
        PlayqueueLinearLayoutManager playqueueLinearLayoutManager = this.mLayoutManager;
        if (playqueueLinearLayoutManager != null && this.mPQItems != null) {
            if (this.mAllowScrolling && !this.mLayoutManagerStateRetained && nowPlayingInfo != null) {
                this.mLayoutManager.smoothScrollToPosition(this.mPQItems, nowPlayingInfo.getPlayQueuePosition(), playqueueLinearLayoutManager.findFirstVisibleItemPosition(), getColumnCount());
                this.mAllowScrolling = false;
            }
            this.mTrackStartedFromPlayqueueUI = false;
            this.mLayoutManagerStateRetained = false;
        }
        super.setNowPlayingInfo(nowPlayingInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof PlayQueueCategoryHolder) {
            PlayQueueCategoryHolder playQueueCategoryHolder = (PlayQueueCategoryHolder) viewHolder;
            if (viewHolder.getAdapterPosition() == 1) {
                playQueueCategoryHolder.setCategoryTitleColor(this.mMusicActivity, false, true, true);
            } else {
                MusicActivity musicActivity = this.mMusicActivity;
                playQueueCategoryHolder.setCategoryTitleColor(musicActivity, true ^ UIUtils.isUseDarkTheme(musicActivity), false);
            }
            playQueueCategoryHolder.setCategoryTitle(this.mMusicActivity.getString(R.string.music_landing_page_category_play_queue));
            playQueueCategoryHolder.enableCategoryButton(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.landingpage.LandingPageCategory
    public boolean shouldReinitialize(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null || this.mPQItems == null || !(viewHolder instanceof PlayQueueCategoryHolder)) {
            return true;
        }
        return !this.mPQItems.equals(((PlayQueueCategoryHolder) viewHolder).getPlayQueueItemsView()) || this.mPQItems.getAdapter() == null;
    }
}
