package com.sonyericsson.music.landingpage;

import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange;
import com.sonyericsson.music.landingpage.card.CardHolder;
import com.sonyericsson.music.landingpage.card.LandingPageCard;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class LandingPageAdapter extends RecyclerView.Adapter implements LandingPageCard.AdapterCardListener, LandingPageFragmentLifecycleStateChange {
    public static final int FIRST_ADAPTER_CONTENT_POSITION = 1;
    private static final int NBR_OF_CARD_CONCURRENTLY_VISIBLE = 1;
    public static final int VIEW_TYPE_CARD = 4;
    private static final int VIEW_TYPE_CATEGORY_NEWLY_ADDED = 3;
    private static final int VIEW_TYPE_CATEGORY_PLAYQUEUE = 1;
    private static final int VIEW_TYPE_CATEGORY_RECENTLY_PLAYED = 2;
    private static final int VIEW_TYPE_INVALID = -1;
    private static final int VIEW_TYPE_TOP_PADDING = 0;
    private final WeakReference<AdapterInteractionListener> mAdapterInteractionClickListenerRef;
    private final List<LandingPageAdapterItem> mAdapterList;
    private ArtDecoder mArtDecoder;
    private final List<LandingPageCard> mCardQueue = new ArrayList();
    private RecyclerView.RecycledViewPool mCategoryRecycledViewPool;
    private final MusicActivity mMusicActivity;
    private NowPlayingUpdater.NowPlayingInfo mNowPlayingInfo;
    private final boolean mOrientationChange;
    private RecyclerView mRecyclerView;
    private RecyclerView.ViewHolder mVhPreInflatedNewlyAddedCategory;
    private RecyclerView.ViewHolder mVhPreInflatedPlayqueueCategory;
    private RecyclerView.ViewHolder mVhPreInflatedRecentlyPlayedCategory;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface AdapterInteractionListener {
        void onCardRemoved(LandingPageCard landingPageCard);

        void onTopPaddingClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class LandingPageAdapterItem implements LandingPageFragmentLifecycleStateChange {
        private final RecyclerView.RecycledViewPool mRecyclerViewPool;
        private int mTotalAvailableWidth;
        private final int mViewType;

        LandingPageAdapterItem(int i, RecyclerView.RecycledViewPool recycledViewPool) {
            this.mViewType = i;
            this.mRecyclerViewPool = recycledViewPool;
        }

        public void attachedToWindow() {
        }

        void deinit() {
        }

        void destroy() {
        }

        RecyclerView.RecycledViewPool getRecyclerViewPool() {
            return this.mRecyclerViewPool;
        }

        int getTotalAvailableWidth() {
            return this.mTotalAvailableWidth;
        }

        int getViewType() {
            return this.mViewType;
        }

        void init(RecyclerView.ViewHolder viewHolder) {
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange
        public void notifyParentFragmentLifecycleChange(LandingPageFragmentLifecycleStateChange.LifecycleState lifecycleState, RecyclerView.ViewHolder viewHolder) {
        }

        void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
        }

        void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        }

        void setTotalAvailableWidth(int i) {
            this.mTotalAvailableWidth = i;
        }

        void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
        }

        void swapData(Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LandingPageAdapterItemCard extends LandingPageAdapterItem {
        private final LandingPageCard mCard;

        LandingPageAdapterItemCard(int i, LandingPageCard landingPageCard, RecyclerView.RecycledViewPool recycledViewPool) {
            super(i, recycledViewPool);
            if (landingPageCard == null) {
                throw new IllegalStateException("Card must be provided to the adapter item");
            }
            this.mCard = landingPageCard;
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        public void attachedToWindow() {
            LandingPageCard landingPageCard = this.mCard;
            if (landingPageCard != null) {
                landingPageCard.attachedToWindow();
            }
        }

        void dismissCard(RecyclerView.ViewHolder viewHolder) {
            LandingPageCard landingPageCard = this.mCard;
            if (landingPageCard != null) {
                landingPageCard.dismissCard(viewHolder);
            }
        }

        LandingPageCard getCard() {
            return this.mCard;
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
            LandingPageCard landingPageCard = this.mCard;
            if (landingPageCard == null || viewHolder == null) {
                return;
            }
            landingPageCard.resetViewHolderData(viewHolder);
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
            LandingPageCard landingPageCard = this.mCard;
            if (landingPageCard != null) {
                landingPageCard.setViewHolderData(viewHolder);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LandingPageAdapterItemCategory extends LandingPageAdapterItem {
        private LandingPageCategory mCategory;

        LandingPageAdapterItemCategory(int i, MusicActivity musicActivity, ArtDecoder artDecoder, Cursor cursor, RecyclerView.RecycledViewPool recycledViewPool, NowPlayingUpdater.NowPlayingInfo nowPlayingInfo, boolean z) {
            super(i, recycledViewPool);
            LandingPageCategory landingPagePlayQueueCategory;
            if (i == 1) {
                landingPagePlayQueueCategory = new LandingPagePlayQueueCategory(musicActivity, artDecoder, cursor, nowPlayingInfo, z);
            } else if (i == 2) {
                landingPagePlayQueueCategory = new LandingPageRecentlyPlayedCategory(musicActivity, artDecoder, cursor, false, nowPlayingInfo);
            } else if (i != 3) {
                return;
            } else {
                landingPagePlayQueueCategory = new LandingPageNewlyAddedCategory(musicActivity, artDecoder, cursor, true, nowPlayingInfo);
            }
            this.mCategory = landingPagePlayQueueCategory;
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        public void deinit() {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.deinit();
            }
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        public void destroy() {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.destroy();
            }
        }

        public Cursor getCurrentData() {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                return landingPageCategory.getCurrentData();
            }
            return null;
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        public void init(RecyclerView.ViewHolder viewHolder) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.init(viewHolder, getRecyclerViewPool(), getTotalAvailableWidth());
            }
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem, com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange
        public void notifyParentFragmentLifecycleChange(LandingPageFragmentLifecycleStateChange.LifecycleState lifecycleState, RecyclerView.ViewHolder viewHolder) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.notifyParentFragmentLifecycleChange(lifecycleState, viewHolder);
            }
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory == null || viewHolder == null) {
                return;
            }
            landingPageCategory.resetViewHolderData(viewHolder);
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.setNowPlayingInfo(nowPlayingInfo);
            }
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.setViewHolderData(viewHolder);
                if (this.mCategory.shouldReinitialize(viewHolder)) {
                    LandingPageAdapter.this.initializeItem(this, viewHolder);
                }
            }
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void swapData(Object obj) {
            LandingPageCategory landingPageCategory = this.mCategory;
            if (landingPageCategory != null) {
                landingPageCategory.swapCursor((obj == null || !(obj instanceof Cursor)) ? null : (Cursor) obj);
            }
        }
    }

    /* loaded from: classes.dex */
    private class LandingPageAdapterItemTopPadding extends LandingPageAdapterItem {
        LandingPageAdapterItemTopPadding(int i, RecyclerView.RecycledViewPool recycledViewPool) {
            super(i, recycledViewPool);
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void resetViewHolderData(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder == null || !(viewHolder instanceof TopPaddingHolder)) {
                return;
            }
            ((TopPaddingHolder) viewHolder).resetViewHolderData();
        }

        @Override // com.sonyericsson.music.landingpage.LandingPageAdapter.LandingPageAdapterItem
        void setViewHolderData(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder == null || !(viewHolder instanceof TopPaddingHolder)) {
                return;
            }
            ((TopPaddingHolder) viewHolder).setViewHolderData((AdapterInteractionListener) LandingPageAdapter.this.mAdapterInteractionClickListenerRef.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class TopPaddingHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        WeakReference<AdapterInteractionListener> mAdapterInteractionListenerRef;
        FrameLayout mTopPadding;

        TopPaddingHolder(View view) {
            super(view);
            this.mTopPadding = (FrameLayout) view.findViewById(R.id.top_padding);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdapterInteractionListener adapterInteractionListener;
            WeakReference<AdapterInteractionListener> weakReference = this.mAdapterInteractionListenerRef;
            if (weakReference == null || (adapterInteractionListener = weakReference.get()) == null) {
                return;
            }
            adapterInteractionListener.onTopPaddingClick();
        }

        void resetViewHolderData() {
            WeakReference<AdapterInteractionListener> weakReference = this.mAdapterInteractionListenerRef;
            if (weakReference != null) {
                weakReference.clear();
                this.mAdapterInteractionListenerRef = null;
            }
            this.mTopPadding.setOnClickListener(null);
        }

        void setViewHolderData(AdapterInteractionListener adapterInteractionListener) {
            WeakReference<AdapterInteractionListener> weakReference = this.mAdapterInteractionListenerRef;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.mAdapterInteractionListenerRef = new WeakReference<>(adapterInteractionListener);
            this.mTopPadding.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LandingPageAdapter(MusicActivity musicActivity, ArtDecoder artDecoder, AdapterInteractionListener adapterInteractionListener, boolean z) {
        ArrayList arrayList = new ArrayList();
        this.mAdapterList = arrayList;
        this.mVhPreInflatedPlayqueueCategory = null;
        this.mVhPreInflatedRecentlyPlayedCategory = null;
        this.mVhPreInflatedNewlyAddedCategory = null;
        this.mCategoryRecycledViewPool = new RecyclerView.RecycledViewPool();
        this.mMusicActivity = musicActivity;
        this.mAdapterInteractionClickListenerRef = new WeakReference<>(adapterInteractionListener);
        this.mArtDecoder = artDecoder;
        this.mOrientationChange = z;
        arrayList.add(new LandingPageAdapterItemTopPadding(0, null));
    }

    private RecyclerView.ViewHolder createCategoryViewHolder(int i) {
        RecyclerView.ViewHolder playQueueCategoryHolder;
        if (i == 1) {
            playQueueCategoryHolder = new PlayQueueCategoryHolder(LayoutInflater.from(this.mMusicActivity).inflate(R.layout.landing_page_playqueue_category, (ViewGroup) null, false));
        } else if (i == 2) {
            playQueueCategoryHolder = new GridCategoryHolder(LayoutInflater.from(this.mMusicActivity).inflate(R.layout.landing_page_grid_category, (ViewGroup) null, false));
        } else if (i != 3) {
            return null;
        } else {
            playQueueCategoryHolder = new GridCategoryHolder(LayoutInflater.from(this.mMusicActivity).inflate(R.layout.landing_page_grid_category, (ViewGroup) null, false));
        }
        return playQueueCategoryHolder;
    }

    private LandingPageAdapterItem findStaticAdapterItem(int i) {
        if (i == 0 || isViewTypeCategory(i)) {
            int size = this.mAdapterList.size();
            for (int i2 = 0; i2 < size; i2++) {
                LandingPageAdapterItem landingPageAdapterItem = this.mAdapterList.get(i2);
                if (landingPageAdapterItem.getViewType() == i) {
                    return landingPageAdapterItem;
                }
            }
            return null;
        }
        return null;
    }

    private LandingPageAdapterItem getAdapterItem(int i) {
        int size = this.mAdapterList.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return this.mAdapterList.get(i);
    }

    private RecyclerView.ViewHolder getPreInflatedViewHolder(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.mVhPreInflatedNewlyAddedCategory;
            }
            return this.mVhPreInflatedRecentlyPlayedCategory;
        }
        return this.mVhPreInflatedPlayqueueCategory;
    }

    private int getViewTypeInAdapterCount(int i) {
        int size = this.mAdapterList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (this.mAdapterList.get(i3).getViewType() == i) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeItem(LandingPageAdapterItemCategory landingPageAdapterItemCategory, RecyclerView.ViewHolder viewHolder) {
        if (landingPageAdapterItemCategory == null || viewHolder == null) {
            return;
        }
        Cursor currentData = landingPageAdapterItemCategory.getCurrentData();
        landingPageAdapterItemCategory.deinit();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            int measuredWidth = recyclerView.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = this.mMusicActivity.getResources().getDisplayMetrics().widthPixels;
            }
            landingPageAdapterItemCategory.setTotalAvailableWidth(measuredWidth);
        }
        landingPageAdapterItemCategory.init(viewHolder);
        landingPageAdapterItemCategory.swapData(currentData);
    }

    private boolean isViewTypeCategory(int i) {
        return 1 == i || 2 == i || 3 == i;
    }

    private void refreshCategoryItems() {
        int size = this.mAdapterList.size();
        for (int i = 0; i < size; i++) {
            if (isViewTypeCategory(this.mAdapterList.get(i).getViewType())) {
                int size2 = this.mAdapterList.size() - i;
                if (size2 > 0) {
                    notifyItemRangeChanged(i, size2);
                    return;
                }
                return;
            }
        }
    }

    private RecyclerView.ViewHolder resetPreInflatedViewHolder(int i) {
        RecyclerView.ViewHolder viewHolder;
        if (i == 1) {
            viewHolder = this.mVhPreInflatedPlayqueueCategory;
            this.mVhPreInflatedPlayqueueCategory = null;
        } else if (i == 2) {
            viewHolder = this.mVhPreInflatedRecentlyPlayedCategory;
            this.mVhPreInflatedRecentlyPlayedCategory = null;
        } else if (i != 3) {
            return null;
        } else {
            viewHolder = this.mVhPreInflatedNewlyAddedCategory;
            this.mVhPreInflatedNewlyAddedCategory = null;
        }
        return viewHolder;
    }

    public void addCard(LandingPageCard landingPageCard) {
        if (landingPageCard != null) {
            LandingPageAdapterItemCard landingPageAdapterItemCard = new LandingPageAdapterItemCard(landingPageCard.getViewType(), landingPageCard, null);
            int size = this.mAdapterList.size();
            if (size > 0) {
                if (this.mAdapterList.get(0).getViewType() == 0) {
                    int i = 1;
                    if (getViewTypeInAdapterCount(4) >= 1) {
                        this.mCardQueue.add(landingPageCard);
                        return;
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        if (isCardViewType(this.mAdapterList.get(i2).getViewType())) {
                            i = i2 + 1;
                        }
                    }
                    refreshCategoryItems();
                    this.mAdapterList.add(i, landingPageAdapterItemCard);
                    notifyItemInserted(i);
                }
            }
        }
    }

    public boolean categoriesAvailable() {
        return (findStaticAdapterItem(1) == null && findStaticAdapterItem(2) == null && findStaticAdapterItem(3) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dismissCard(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null || !isCardViewType(viewHolder.getItemViewType())) {
            return;
        }
        ((LandingPageAdapterItemCard) this.mAdapterList.get(viewHolder.getAdapterPosition())).dismissCard(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mAdapterList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int size = this.mAdapterList.size();
        if (i < 0 || i >= size) {
            return -1;
        }
        return this.mAdapterList.get(i).getViewType();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getTopPaddingView(RecyclerView recyclerView) {
        TopPaddingHolder topPaddingHolder;
        if (recyclerView == null || (topPaddingHolder = (TopPaddingHolder) recyclerView.findViewHolderForAdapterPosition(0)) == null) {
            return null;
        }
        return topPaddingHolder.mTopPadding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isCardViewType(int i) {
        return i == 4;
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageFragmentLifecycleStateChange
    public void notifyParentFragmentLifecycleChange(LandingPageFragmentLifecycleStateChange.LifecycleState lifecycleState, RecyclerView.ViewHolder viewHolder) {
        List<LandingPageAdapterItem> list;
        if (this.mRecyclerView == null || (list = this.mAdapterList) == null) {
            return;
        }
        int i = 0;
        for (LandingPageAdapterItem landingPageAdapterItem : list) {
            landingPageAdapterItem.notifyParentFragmentLifecycleChange(lifecycleState, this.mRecyclerView.findViewHolderForAdapterPosition(i));
            i++;
        }
        if (lifecycleState == LandingPageFragmentLifecycleStateChange.LifecycleState.ON_DESTROY_VIEW) {
            this.mAdapterList.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        this.mVhPreInflatedPlayqueueCategory = createCategoryViewHolder(1);
        this.mVhPreInflatedRecentlyPlayedCategory = createCategoryViewHolder(2);
        this.mVhPreInflatedNewlyAddedCategory = createCategoryViewHolder(3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        LandingPageAdapterItem adapterItem = getAdapterItem(i);
        if (adapterItem == null || viewHolder == null) {
            return;
        }
        adapterItem.setViewHolderData(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder topPaddingHolder;
        if (i == 0) {
            topPaddingHolder = new TopPaddingHolder(LayoutInflater.from(this.mMusicActivity).inflate(R.layout.landing_page_top_padding, viewGroup, false));
        } else if (i == 1 || i == 2 || i == 3) {
            return getPreInflatedViewHolder(i) != null ? resetPreInflatedViewHolder(i) : createCategoryViewHolder(i);
        } else if (i != 4) {
            return null;
        } else {
            topPaddingHolder = new CardHolder(LayoutInflater.from(this.mMusicActivity).inflate(R.layout.landing_page_card, viewGroup, false));
        }
        return topPaddingHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        LandingPageAdapterItem adapterItem;
        if (viewHolder == null || (adapterItem = getAdapterItem(viewHolder.getAdapterPosition())) == null) {
            return;
        }
        adapterItem.attachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        LandingPageAdapterItem adapterItem;
        if (viewHolder == null || (adapterItem = getAdapterItem(viewHolder.getAdapterPosition())) == null) {
            return;
        }
        adapterItem.resetViewHolderData(viewHolder);
    }

    @Override // com.sonyericsson.music.landingpage.card.LandingPageCard.AdapterCardListener
    public void removeCard(RecyclerView.ViewHolder viewHolder) {
        int adapterPosition;
        if (viewHolder == null || !isCardViewType(viewHolder.getItemViewType()) || (adapterPosition = viewHolder.getAdapterPosition()) == -1) {
            return;
        }
        refreshCategoryItems();
        LandingPageAdapterItemCard landingPageAdapterItemCard = (LandingPageAdapterItemCard) this.mAdapterList.remove(adapterPosition);
        notifyItemRemoved(adapterPosition);
        landingPageAdapterItemCard.resetViewHolderData(viewHolder);
        AdapterInteractionListener adapterInteractionListener = this.mAdapterInteractionClickListenerRef.get();
        if (adapterInteractionListener != null) {
            adapterInteractionListener.onCardRemoved(landingPageAdapterItemCard.getCard());
        }
        if (this.mCardQueue.size() > 0) {
            addCard(this.mCardQueue.remove(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeCard(LandingPageCard landingPageCard) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        refreshCategoryItems();
        int i = 0;
        while (i < this.mAdapterList.size()) {
            LandingPageAdapterItem landingPageAdapterItem = this.mAdapterList.get(i);
            if (landingPageAdapterItem.getViewType() == 4) {
                LandingPageAdapterItemCard landingPageAdapterItemCard = (LandingPageAdapterItemCard) landingPageAdapterItem;
                if (landingPageAdapterItemCard.getCard() == landingPageCard) {
                    this.mAdapterList.remove(i);
                    RecyclerView recyclerView = this.mRecyclerView;
                    if (recyclerView != null && (findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null && (findViewHolderForAdapterPosition instanceof CardHolder)) {
                        landingPageAdapterItemCard.resetViewHolderData((CardHolder) findViewHolderForAdapterPosition);
                    }
                    notifyItemRemoved(i);
                    this.mCardQueue.remove(landingPageCard);
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNowPlayingInfo(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        this.mNowPlayingInfo = nowPlayingInfo;
        for (int i = 0; i < this.mAdapterList.size(); i++) {
            this.mAdapterList.get(i).setNowPlayingInfo(nowPlayingInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void swapAllCategoryCursors(HashMap<Integer, Cursor> hashMap) {
        if (hashMap == null || hashMap.size() <= 0) {
            return;
        }
        if (hashMap.size() <= 1) {
            ArrayList arrayList = new ArrayList(hashMap.entrySet());
            swapCategoryCursor((Cursor) ((Map.Entry) arrayList.get(0)).getValue(), ((Integer) ((Map.Entry) arrayList.get(0)).getKey()).intValue());
            return;
        }
        Iterator<Map.Entry<Integer, Cursor>> it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Cursor> next = it.next();
            swapCategoryCursor(next.getValue(), next.getKey().intValue(), true, !it.hasNext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void swapCategoryCursor(Cursor cursor, int i) {
        swapCategoryCursor(cursor, i, false, false);
    }

    void swapCategoryCursor(Cursor cursor, int i, boolean z, boolean z2) {
        int i2 = i != 0 ? i != 1 ? i != 2 ? -1 : 3 : 2 : 1;
        if (i2 != -1) {
            int i3 = 0;
            if (cursor == null || cursor.getCount() <= 0) {
                int size = this.mAdapterList.size();
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (this.mAdapterList.get(i3).getViewType() == i2) {
                        LandingPageAdapterItem remove = this.mAdapterList.remove(i3);
                        remove.deinit();
                        RecyclerView recyclerView = this.mRecyclerView;
                        if (recyclerView != null) {
                            remove.resetViewHolderData(recyclerView.findViewHolderForAdapterPosition(i3));
                        }
                        remove.destroy();
                        if (!z) {
                            notifyItemRemoved(i3);
                        }
                    } else {
                        i3++;
                    }
                }
            } else {
                LandingPageAdapterItem findStaticAdapterItem = findStaticAdapterItem(i2);
                if (findStaticAdapterItem == null) {
                    LandingPageAdapterItemCategory landingPageAdapterItemCategory = new LandingPageAdapterItemCategory(i2, this.mMusicActivity, this.mArtDecoder, cursor, this.mCategoryRecycledViewPool, this.mNowPlayingInfo, this.mOrientationChange);
                    int size2 = this.mAdapterList.size();
                    while (i3 < size2) {
                        int viewType = this.mAdapterList.get(i3).getViewType();
                        if (isViewTypeCategory(viewType) && viewType > i2) {
                            break;
                        }
                        i3++;
                    }
                    this.mAdapterList.add(i3, landingPageAdapterItemCategory);
                    initializeItem(landingPageAdapterItemCategory, getPreInflatedViewHolder(i2));
                    if (!z) {
                        notifyItemInserted(i3);
                    }
                } else {
                    findStaticAdapterItem.swapData(cursor);
                }
            }
            if (z2) {
                notifyDataSetChanged();
            }
        }
    }

    void updateCard(LandingPageCard landingPageCard) {
        int size = this.mAdapterList.size();
        if (size > 1) {
            if (this.mAdapterList.get(0).getViewType() == 0) {
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    LandingPageAdapterItem landingPageAdapterItem = this.mAdapterList.get(i);
                    if (landingPageAdapterItem != null && (landingPageAdapterItem instanceof LandingPageAdapterItemCard) && ((LandingPageAdapterItemCard) landingPageAdapterItem).mCard.equals(landingPageCard)) {
                        notifyItemChanged(i);
                        z = true;
                    }
                    if (!z) {
                        z = this.mCardQueue.contains(landingPageCard);
                    }
                }
                if (z) {
                    return;
                }
                addCard(landingPageCard);
            }
        }
    }
}
