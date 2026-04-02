package com.sonyericsson.music.search;

import android.content.ContentUris;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MediaServiceConnection;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.RetainManager;
import com.sonyericsson.music.ToolbarControl;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumActions;
import com.sonyericsson.music.common.ArtistActions;
import com.sonyericsson.music.common.CheckMediaAvailableTask;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.MediaAvailabilityCallback;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.Sender;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.TrackActions;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.library.AlbumFragment;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.library.PaddedHeaderListScroller;
import com.sonyericsson.music.library.artist.ArtistFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.search.SearchAdapter;
import com.sonyericsson.music.search.SearchConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public class SearchFragment extends BaseFragment implements FragmentManager.OnBackStackChangedListener, PaddedHeaderListScroller.PaddedHeaderListScrollerListener, LoaderManager.LoaderCallbacks, SearchAdapter.OnClickListener {
    private static final String AGGREGATED_TAG_SEARCH_HISTORY = "search_history";
    private static final String AGGREGATED_TAG_SEARCH_INPUT = "search_result";
    private static final String KEY_QUERY_ARG = "query_arg";
    private static final int LOADER_ID = 0;
    private static final String RETAIN_KEY = "SearchFragment";
    private static final float SEARCH_LIST_LOADING_ALPHA = 0.33f;
    public static final String TAG = "search_result";
    private static final Executor sExecutor = Executors.newSingleThreadExecutor();
    private ArtDecoder mArtDecoder;
    private View mEmptySearchState;
    private Parcelable mLayoutManagerState;
    private RecyclerView.OnScrollListener mOnScrollListener;
    private PaddedHeaderListScroller mPaddedListScroller;
    protected PlayerController mPlayerController;
    private ProgressBar mProgress;
    private String mQueryText;
    private SearchAdapter mSearchAdapter;
    private SearchItem mSearchItem;
    private RecyclerView mSearchList;
    private MenuItem mSearchMenuItem;
    private MusicSearchView mSearchView;
    private final Runnable mShowProgressRunnable = new Runnable() { // from class: com.sonyericsson.music.search.SearchFragment.1
        @Override // java.lang.Runnable
        public void run() {
            SearchFragment.this.mSearchList.animate().alpha(SearchFragment.SEARCH_LIST_LOADING_ALPHA).start();
            SearchFragment.this.mProgress.setVisibility(0);
        }
    };
    private final Runnable mClearFocus = new Runnable() { // from class: com.sonyericsson.music.search.SearchFragment.2
        @Override // java.lang.Runnable
        public void run() {
            if (SearchFragment.this.getActivity() == null || SearchFragment.this.mSearchView == null) {
                return;
            }
            SearchFragment searchFragment = SearchFragment.this;
            if (searchFragment.mShouldToggleInput) {
                searchFragment.mShouldToggleInput = false;
                searchFragment.mShouldClearFocus = true;
            } else if (searchFragment.mShouldClearFocus) {
                searchFragment.mSearchView.clearFocus();
            }
        }
    };
    private final Runnable mSetQueryText = new Runnable() { // from class: com.sonyericsson.music.search.SearchFragment.3
        @Override // java.lang.Runnable
        public void run() {
            if (SearchFragment.this.getActivity() == null || SearchFragment.this.mSearchView == null) {
                return;
            }
            if (TextUtils.isEmpty(SearchFragment.this.mQueryText)) {
                SearchFragment.this.mSearchView.setQueryHint(SearchFragment.this.getString(R.string.search_hint));
            } else {
                SearchFragment.this.mSearchView.setQuery(SearchFragment.this.mQueryText, false);
            }
        }
    };
    private final MediaServiceConnection mServiceConnectionListener = new MediaServiceConnection() { // from class: com.sonyericsson.music.search.SearchFragment.4
        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceConnected(PlayerController playerController) {
            SearchFragment.this.mPlayerController = playerController;
        }

        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceDisconnected() {
            SearchFragment.this.mPlayerController = null;
        }
    };
    private final Handler mHandler = new Handler();
    private boolean mShouldClose = true;
    boolean mShouldToggleInput = false;
    boolean mShouldClearFocus = false;
    boolean mLaunchQueryHandled = true;
    private boolean mShouldForceQueryText = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.search.SearchFragment$10  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type;

        static {
            int[] iArr = new int[SearchConstants.Type.values().length];
            $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type = iArr;
            try {
                iArr[SearchConstants.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.ARTIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DrmUtils.RightsCheckResult.values().length];
            $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult = iArr2;
            try {
                iArr2[DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[DrmUtils.RightsCheckResult.HAS_NO_DRM_RIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RetainObject {
        private Parcelable mLayoutManagerState;
        private final String mQueryText;
        private final boolean mToggleInput;

        RetainObject(String str, boolean z, Parcelable parcelable) {
            this.mQueryText = str;
            this.mToggleInput = z;
            this.mLayoutManagerState = parcelable;
        }

        Parcelable getLayoutManagerState() {
            return this.mLayoutManagerState;
        }

        String getQueryText() {
            return this.mQueryText;
        }

        boolean shouldToggleInput() {
            return this.mToggleInput;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFragment() {
        MusicActivity musicActivity;
        if (this.mShouldClose && (musicActivity = (MusicActivity) getActivity()) != null && musicActivity.isFragmentTransactionAllowed()) {
            musicActivity.getSupportFragmentManager().popBackStack("search_result", 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeInputMethod() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            MusicSearchView musicSearchView = this.mSearchView;
            if (musicSearchView != null) {
                inputMethodManager.hideSoftInputFromWindow(musicSearchView.getWindowToken(), 0);
                this.mSearchView.clearFocus();
            }
            RecyclerView recyclerView = this.mSearchList;
            if (recyclerView != null) {
                recyclerView.requestFocus();
            }
        }
    }

    private GoogleAnalyticsDataAggregator getGADataAggregator() {
        return new GoogleAnalyticsDataAggregator(isHistory() ? AGGREGATED_TAG_SEARCH_HISTORY : "search_result");
    }

    private SearchAdapter getNewAdapter() {
        FragmentActivity activity = getActivity();
        if (this.mArtDecoder == null) {
            this.mArtDecoder = new ArtDecoder(activity);
        }
        return new SearchAdapter(this.mArtDecoder, activity);
    }

    private static void hideAllItemsButSearch(Menu menu) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menu.getItem(i);
            if (item.getItemId() != R.id.menu_option_search_frag) {
                item.setEnabled(false);
                item.setVisible(false);
            } else {
                item.setVisible(true);
            }
        }
    }

    private boolean isHistory() {
        SearchAdapter searchAdapter = this.mSearchAdapter;
        return (searchAdapter == null || searchAdapter.getData() == null || !this.mSearchAdapter.getData().hasHistoryData()) ? false : true;
    }

    public static SearchFragment newInstance(String str) {
        SearchFragment searchFragment = new SearchFragment();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString(KEY_QUERY_ARG, str);
        }
        searchFragment.setArguments(bundle);
        return searchFragment;
    }

    private void onSearchComplete(SearchResult searchResult) {
        MusicSearchView musicSearchView;
        if ((searchResult == null || searchResult.size() == 0) && (musicSearchView = this.mSearchView) != null) {
            musicSearchView.setQueryHint(getString(R.string.search_hint));
        }
        this.mHandler.removeCallbacks(this.mShowProgressRunnable);
        RecyclerView recyclerView = this.mSearchList;
        if (recyclerView != null) {
            recyclerView.animate().alpha(1.0f).start();
        }
        ProgressBar progressBar = this.mProgress;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        swapSearchResult(searchResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSearchStarting() {
        this.mHandler.postDelayed(this.mShowProgressRunnable, 1000L);
    }

    private void openAlbum(SearchItem searchItem) {
        Uri withAppendedId;
        Uri uri;
        GoogleAnalyticsDataAggregator gADataAggregator;
        Uri uri2;
        Uri uri3;
        String artistName = searchItem.getArtistName();
        String albumName = searchItem.getAlbumName();
        Uri artUri = searchItem.getArtUri();
        long contentId = searchItem.getContentId();
        int i = AnonymousClass10.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[searchItem.getType().ordinal()];
        if (i == 1) {
            withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, contentId);
            uri = null;
            gADataAggregator = getGADataAggregator();
            uri2 = null;
            uri3 = withAppendedId;
        } else if (i != 2) {
            return;
        } else {
            withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, contentId);
            uri = null;
            gADataAggregator = getGADataAggregator();
            uri3 = null;
            uri2 = withAppendedId;
        }
        final AlbumFragment newInstance = AlbumFragment.newInstance(uri3, albumName, artistName, artUri, uri2, uri, gADataAggregator);
        new CheckMediaAvailableTask(withAppendedId, new MediaAvailabilityCallback() { // from class: com.sonyericsson.music.search.SearchFragment.8
            @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
            public void onAvailable() {
                SearchFragment.this.openFragment(newInstance, "album");
            }

            @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
            public void onError() {
                SearchFragment.this.showContentUnavailableToast();
            }
        }).executeOnExecutor(sExecutor, getContext());
    }

    private void openArtist(SearchItem searchItem) {
        Uri withAppendedId;
        ArtistFragment.ArtistFragmentLoadType artistFragmentLoadType;
        final ArtistFragment newInstance;
        long contentId = searchItem.getContentId();
        String artistName = searchItem.getArtistName();
        int i = AnonymousClass10.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[searchItem.getType().ordinal()];
        if (i == 1) {
            withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, contentId);
            artistFragmentLoadType = ArtistFragment.ArtistFragmentLoadType.ALBUM_ID;
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, contentId);
            newInstance = ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, withAppendedId, artistName, searchItem.getArtUri(), getGADataAggregator());
            new CheckMediaAvailableTask(withAppendedId, new MediaAvailabilityCallback() { // from class: com.sonyericsson.music.search.SearchFragment.9
                @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
                public void onAvailable() {
                    SearchFragment.this.openFragment(newInstance, "artist");
                }

                @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
                public void onError() {
                    SearchFragment.this.showContentUnavailableToast();
                }
            }).executeOnExecutor(sExecutor, getContext());
        } else {
            withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, contentId);
            artistFragmentLoadType = ArtistFragment.ArtistFragmentLoadType.TRACK_ID;
        }
        newInstance = ArtistFragment.newInstance(artistFragmentLoadType, withAppendedId, artistName, null, getGADataAggregator());
        new CheckMediaAvailableTask(withAppendedId, new MediaAvailabilityCallback() { // from class: com.sonyericsson.music.search.SearchFragment.9
            @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
            public void onAvailable() {
                SearchFragment.this.openFragment(newInstance, "artist");
            }

            @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
            public void onError() {
                SearchFragment.this.showContentUnavailableToast();
            }
        }).executeOnExecutor(sExecutor, getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openFragment(Fragment fragment, String str) {
        onSaveInstanceState(null);
        this.mShouldClose = false;
        MusicSearchView musicSearchView = this.mSearchView;
        if (musicSearchView != null && this.mSearchMenuItem != null) {
            musicSearchView.setOnQueryTextListener(null);
            this.mSearchMenuItem.collapseActionView();
        }
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if (musicActivity == null || !musicActivity.isFragmentTransactionAllowed() || fragment == null) {
            return;
        }
        FragmentTransaction beginTransaction = musicActivity.getSupportFragmentManager().beginTransaction();
        int i = R.anim.fragment_open;
        int i2 = R.anim.fadeout;
        beginTransaction.setCustomAnimations(i, i2, R.anim.fragment_open_back, i2);
        musicActivity.getMusicFragmentManager().placeContent(beginTransaction, fragment, str);
        beginTransaction.addToBackStack(str);
        beginTransaction.commit();
    }

    private void playTrack(long j) {
        MusicActivity musicActivity = (MusicActivity) getActivity();
        final Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, j);
        DrmUtils drmUtils = musicActivity.getDrmUtils();
        int i = AnonymousClass10.$SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[drmUtils.hasValidRights(withAppendedId).ordinal()];
        if (i == 1) {
            new CheckMediaAvailableTask(withAppendedId, new MediaAvailabilityCallback() { // from class: com.sonyericsson.music.search.SearchFragment.7
                @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
                public void onAvailable() {
                    OpenAndPlayConditions shuffle = new OpenAndPlayConditions().setTracksPosition(0).setShuffle(false);
                    MusicActivity musicActivity2 = (MusicActivity) SearchFragment.this.getActivity();
                    if (musicActivity2 == null || musicActivity2.isFinishing()) {
                        return;
                    }
                    musicActivity2.openAndPlayContent(withAppendedId, shuffle);
                }

                @Override // com.sonyericsson.music.common.MediaAvailabilityCallback
                public void onError() {
                    SearchFragment.this.showContentUnavailableToast();
                }
            }).executeOnExecutor(sExecutor, getContext());
        } else if (i != 2) {
        } else {
            drmUtils.renewRights(musicActivity, withAppendedId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showContentUnavailableToast() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        MusicToast.show(activity, R.string.music_content_not_available, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void swapSearchResult(com.sonyericsson.music.search.SearchResult r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1e
            int r0 = r3.size()
            if (r0 != 0) goto Lf
            boolean r0 = r3.hasHistoryData()
            if (r0 != 0) goto Lf
            goto L1e
        Lf:
            android.view.View r0 = r2.mEmptySearchState
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L22
            android.view.View r0 = r2.mEmptySearchState
            r1 = 4
        L1a:
            r0.setVisibility(r1)
            goto L22
        L1e:
            android.view.View r0 = r2.mEmptySearchState
            r1 = 0
            goto L1a
        L22:
            com.sonyericsson.music.search.SearchAdapter r0 = r2.mSearchAdapter
            if (r0 == 0) goto L29
            r0.swapData(r3)
        L29:
            androidx.recyclerview.widget.RecyclerView r3 = r2.mSearchList
            if (r3 == 0) goto L3d
            android.os.Parcelable r0 = r2.mLayoutManagerState
            if (r0 == 0) goto L3d
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r3.getLayoutManager()
            android.os.Parcelable r0 = r2.mLayoutManagerState
            r3.onRestoreInstanceState(r0)
            r3 = 0
            r2.mLayoutManagerState = r3
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.search.SearchFragment.swapSearchResult(com.sonyericsson.music.search.SearchResult):void");
    }

    public void clearQuery() {
        RetainManager.getInstance().put(RETAIN_KEY, null);
        this.mQueryText = null;
        this.mShouldForceQueryText = false;
        this.mShouldToggleInput = true;
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected NavigationDrawerFragment.DrawerIndicator getDrawerIndicator() {
        return NavigationDrawerFragment.DrawerIndicator.BACK;
    }

    @Override // com.sonyericsson.music.library.PaddedHeaderListScroller.PaddedHeaderListScrollerListener
    public boolean getScrollAllowed(boolean z) {
        return true;
    }

    @Override // com.sonyericsson.music.library.PaddedHeaderListScroller.PaddedHeaderListScrollerListener
    public boolean isAtBottomOfList() {
        return ((LinearLayoutManager) this.mSearchList.getLayoutManager()).findLastCompletelyVisibleItemPosition() == this.mSearchList.getAdapter().getItemCount() - 1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RetainObject retainObject = (RetainObject) RetainManager.getInstance().remove(RETAIN_KEY);
        if (retainObject != null) {
            this.mQueryText = retainObject.getQueryText();
            this.mShouldToggleInput = retainObject.shouldToggleInput();
            this.mShouldClearFocus = true;
            this.mShouldForceQueryText = true;
            this.mLayoutManagerState = retainObject.getLayoutManagerState();
        }
        this.mShouldClose = true;
        Bundle bundle2 = new Bundle();
        bundle2.putString(KEY_QUERY_ARG, this.mQueryText);
        getLoaderManager().initLoader(0, bundle2, this);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected int onApplyTopPadding(int i, int i2) {
        return i;
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChanged() {
        String name;
        MenuItem menuItem;
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (supportFragmentManager == null || supportFragmentManager.getBackStackEntryCount() <= 0 || (name = supportFragmentManager.getBackStackEntryAt(supportFragmentManager.getBackStackEntryCount() - 1).getName()) == null || name.equals("search_result") || (menuItem = this.mSearchMenuItem) == null || !menuItem.isActionViewExpanded()) {
            return;
        }
        openFragment(null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        super.onContextItemSelected(menuItem);
        if (this.mSearchItem == null) {
            return false;
        }
        MusicActivity musicActivity = (MusicActivity) getActivity();
        int itemId = menuItem.getItemId();
        if (itemId == 7) {
            if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM) {
                AlbumActions.addToDialog(musicActivity, getFragmentManager(), new AlbumActions.CreatePlaylistFromAlbumData(String.valueOf(this.mSearchItem.getContentId()), this.mSearchItem.getArtistName(), this.mSearchItem.getAlbumName()));
            } else if (this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                TrackActions.addToDialog(musicActivity, true, String.valueOf(this.mSearchItem.getContentId()), null);
            }
            return true;
        } else if (itemId == 8) {
            if (this.mSearchItem.getType() == SearchConstants.Type.ARTIST) {
                ArtistActions.deleteArtist(musicActivity, this.mSearchItem.getContentId(), this.mSearchItem.getArtistName());
            } else if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM) {
                AlbumActions.deleteAlbum(musicActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, String.valueOf(this.mSearchItem.getContentId())), this.mSearchItem.getAlbumName());
            } else if (this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                TrackActions.deleteTrack(musicActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, String.valueOf(this.mSearchItem.getContentId())), this.mSearchItem.getTrackName());
            }
            return true;
        } else if (itemId == 10) {
            if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM) {
                AlbumActions.sendLocalAlbum(musicActivity, this.mSearchItem.getContentId());
            } else if (this.mSearchItem.getType() == SearchConstants.Type.ARTIST) {
                Sender.sendArtistTracks(musicActivity, this.mSearchItem.getContentId());
            } else {
                Sender.sendSingleFile(musicActivity.getApplicationContext(), (int) this.mSearchItem.getContentId());
            }
            return true;
        } else if (itemId == 12 || itemId == 21) {
            boolean z = menuItem.getItemId() == 21;
            if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM) {
                AlbumActions.enqueueLocalAlbum(this.mPlayerController, this.mSearchItem.getContentId(), z);
            } else if (this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                TrackActions.enqueueTrack(this.mPlayerController, this.mSearchItem.getContentId(), z);
            } else if (this.mSearchItem.getType() == SearchConstants.Type.ARTIST) {
                ArtistActions.enqueueArtist(this.mPlayerController, this.mSearchItem.getContentId(), z);
            }
            SearchHistory.insertAsync(getContext(), this.mSearchItem);
            return true;
        } else {
            switch (itemId) {
                case 15:
                    if (this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                        TrackActions.addToFavourites(musicActivity, this.mSearchItem.getContentId());
                    }
                    return true;
                case 16:
                    if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM || this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                        openArtist(this.mSearchItem);
                    }
                    return true;
                case 17:
                    if (this.mSearchItem.getType() == SearchConstants.Type.TRACK) {
                        openAlbum(this.mSearchItem);
                    }
                    return true;
                default:
                    return false;
            }
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mPaddedListScroller = new PaddedHeaderListScroller(this);
        setHasOptionsMenu(true);
        getActivity().getSupportFragmentManager().addOnBackStackChangedListener(this);
        if (bundle == null) {
            clearQuery();
        }
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        String str = GoogleAnalyticsConstants.EMPTY_LABEL;
        if (bundle != null) {
            str = bundle.getString(KEY_QUERY_ARG, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return new SearchLoader(getContext(), str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        hideAllItemsButSearch(menu);
        MusicSearchView musicSearchView = this.mSearchView;
        final String savedPreCollapseQuery = musicSearchView != null ? musicSearchView.getSavedPreCollapseQuery() : null;
        MenuItem findItem = menu.findItem(R.id.menu_option_search_frag);
        this.mSearchMenuItem = findItem;
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: com.sonyericsson.music.search.SearchFragment.6
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                SearchFragment.this.closeFragment();
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                MusicActivity musicActivity = (MusicActivity) SearchFragment.this.getActivity();
                if (musicActivity == null) {
                    return false;
                }
                musicActivity.closeAndLockDrawer();
                SearchFragment.this.mSearchView = (MusicSearchView) menuItem.getActionView();
                SearchFragment.this.mSearchView.setInputType(1);
                SearchFragment.this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.sonyericsson.music.search.SearchFragment.6.1
                    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextChange(String str) {
                        if (SearchFragment.this.mShouldForceQueryText) {
                            SearchFragment.this.mShouldForceQueryText = false;
                            SearchFragment.this.mSearchView.post(SearchFragment.this.mSetQueryText);
                            return true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            str = StringUtils.trimEnd(str);
                        }
                        if (SearchFragment.this.mSearchView.getMeasuredWidth() == 0) {
                            return true;
                        }
                        SearchFragment searchFragment = SearchFragment.this;
                        searchFragment.mLaunchQueryHandled = true;
                        searchFragment.mQueryText = str;
                        Bundle bundle = new Bundle();
                        bundle.putString(SearchFragment.KEY_QUERY_ARG, str);
                        Loader loader = SearchFragment.this.getLoaderManager().getLoader(0);
                        if (loader != null) {
                            loader.cancelLoad();
                        }
                        if (SearchFragment.this.getActivity() == null) {
                            return false;
                        }
                        SearchFragment.this.getLoaderManager().restartLoader(0, bundle, SearchFragment.this);
                        SearchFragment.this.onSearchStarting();
                        return true;
                    }

                    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                    public boolean onQueryTextSubmit(String str) {
                        SearchFragment.this.closeInputMethod();
                        return true;
                    }
                });
                if (!TextUtils.isEmpty(savedPreCollapseQuery)) {
                    SearchFragment.this.mSearchView.post(new Runnable() { // from class: com.sonyericsson.music.search.SearchFragment.6.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (SearchFragment.this.mSearchView == null || !TextUtils.isEmpty(SearchFragment.this.mSearchView.getQuery())) {
                                return;
                            }
                            SearchFragment.this.mSearchView.setQuery(savedPreCollapseQuery, false);
                        }
                    });
                }
                SearchFragment searchFragment = SearchFragment.this;
                if (!searchFragment.mLaunchQueryHandled) {
                    searchFragment.mQueryText = searchFragment.getArguments().getString(SearchFragment.KEY_QUERY_ARG);
                    SearchFragment.this.mShouldForceQueryText = true;
                } else if (!searchFragment.mShouldForceQueryText) {
                    SearchFragment.this.mSearchView.setQueryHint(SearchFragment.this.getResources().getString(R.string.search_hint));
                }
                SearchFragment.this.mHandler.removeCallbacks(SearchFragment.this.mClearFocus);
                SearchFragment.this.mHandler.postDelayed(SearchFragment.this.mClearFocus, 100L);
                return true;
            }
        });
        if (this.mSearchMenuItem.isActionViewExpanded()) {
            return;
        }
        this.mSearchMenuItem.expandActionView();
    }

    @Override // com.sonyericsson.music.search.SearchAdapter.OnClickListener
    public void onCreateSearchItemContextMenu(ContextMenu contextMenu, View view, SearchItem searchItem) {
        String str;
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        PlayerController playerController = this.mPlayerController;
        boolean z = playerController != null && playerController.getPlayerState().isInPlayQueueMode();
        this.mSearchItem = searchItem;
        if (searchItem.getType() == SearchConstants.Type.ALBUM) {
            str = searchItem.getAlbumName();
            contextMenuBuilder.setAddTo(true);
            contextMenuBuilder.setEnqueue(z);
            contextMenuBuilder.setGoToArtist(true);
        } else if (searchItem.getType() != SearchConstants.Type.ARTIST) {
            if (searchItem.getType() == SearchConstants.Type.TRACK) {
                str = searchItem.getTrackName();
                contextMenuBuilder.setAddTo(true);
                contextMenuBuilder.setEnqueue(z);
                contextMenuBuilder.setGoToArtist(true);
                contextMenuBuilder.setGoToAlbum(true);
                contextMenuBuilder.setDeleteFromStorage(true);
                contextMenuBuilder.setAddToFavorites(true);
            } else {
                str = GoogleAnalyticsConstants.EMPTY_LABEL;
            }
            contextMenuBuilder.setSend(true);
            contextMenuBuilder.setTitle(str).build(contextMenu);
        } else {
            str = searchItem.getArtistName();
            contextMenuBuilder.setEnqueue(z);
        }
        contextMenuBuilder.setDeleteFromStorage(true);
        contextMenuBuilder.setSend(true);
        contextMenuBuilder.setTitle(str).build(contextMenu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.frag_search, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        getActivity().getSupportFragmentManager().removeOnBackStackChangedListener(this);
        SearchAdapter searchAdapter = this.mSearchAdapter;
        if (searchAdapter != null) {
            searchAdapter.swapData(null);
            this.mSearchAdapter.setListener(null);
        }
        this.mHandler.removeCallbacks(this.mShowProgressRunnable);
        ArtDecoder artDecoder = this.mArtDecoder;
        if (artDecoder != null) {
            artDecoder.destroy();
            this.mArtDecoder = null;
        }
        UIUtils.unbindDrawables(getView());
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView.OnScrollListener onScrollListener;
        super.onDestroyView();
        MusicSearchView musicSearchView = this.mSearchView;
        if (musicSearchView != null) {
            musicSearchView.setOnQueryTextListener(null);
        }
        MenuItem menuItem = this.mSearchMenuItem;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        RecyclerView recyclerView = this.mSearchList;
        if (recyclerView != null && (onScrollListener = this.mOnScrollListener) != null) {
            recyclerView.removeOnScrollListener(onScrollListener);
        }
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if (musicActivity != null) {
            musicActivity.disableCastButtonVisibilityUpdate(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.BaseFragment
    public ToolbarControl.ToolbarScroller onGetToolbarScroller(ToolbarControl toolbarControl) {
        return this.mPaddedListScroller.getPaddingScroller(toolbarControl);
    }

    @Override // com.sonyericsson.music.search.SearchAdapter.OnClickListener
    public void onLabelItemClicked(Label label) {
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, SearchResult searchResult) {
        onSearchComplete(searchResult);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            this.mSearchMenuItem.collapseActionView();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if (musicActivity != null) {
            musicActivity.unlockDrawer();
        }
        this.mShouldToggleInput = false;
        MusicSearchView musicSearchView = this.mSearchView;
        if (musicSearchView != null) {
            this.mShouldToggleInput = musicSearchView.hasFocus();
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        hideAllItemsButSearch(menu);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        RetainManager retainManager = RetainManager.getInstance();
        if (this.mQueryText != null) {
            RecyclerView recyclerView = this.mSearchList;
            retainManager.put(RETAIN_KEY, new RetainObject(this.mQueryText, this.mShouldToggleInput, (recyclerView == null || recyclerView.getLayoutManager() == null) ? null : this.mSearchList.getLayoutManager().onSaveInstanceState()));
        }
    }

    @Override // com.sonyericsson.music.search.SearchAdapter.OnClickListener
    public void onSearchItemClicked(View view, SearchItem searchItem) {
        MusicSearchView musicSearchView = this.mSearchView;
        if (musicSearchView != null) {
            musicSearchView.clearFocus();
        }
        this.mSearchItem = searchItem;
        if (!isHistory()) {
            SearchHistory.insertAsync(getContext(), this.mSearchItem);
        }
        SearchItem searchItem2 = this.mSearchItem;
        if (searchItem2 != null) {
            if (searchItem2.getType() == SearchConstants.Type.TRACK) {
                playTrack(this.mSearchItem.getContentId());
            } else if (this.mSearchItem.getType() == SearchConstants.Type.ALBUM) {
                openAlbum(this.mSearchItem);
            } else if (this.mSearchItem.getType() == SearchConstants.Type.ARTIST) {
                openArtist(this.mSearchItem);
            }
        }
    }

    @Override // com.sonyericsson.music.search.SearchAdapter.OnClickListener
    public void onSearchItemContextClicked(View view, SearchItem searchItem) {
        if (this.mSearchAdapter.getData().hasHistoryData()) {
            SearchHistory.deleteAsync(getContext(), searchItem);
        } else {
            view.showContextMenu();
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity instanceof MusicActivity) {
            ((MusicActivity) activity).addMusicServiceConnectedListener(this.mServiceConnectionListener);
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity instanceof MusicActivity) {
            ((MusicActivity) activity).removeMusicServiceConnectedListener(this.mServiceConnectionListener);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mEmptySearchState = view.findViewById(R.id.empty_search_state);
        SearchAdapter newAdapter = getNewAdapter();
        this.mSearchAdapter = newAdapter;
        newAdapter.setHasStableIds(true);
        this.mSearchAdapter.setListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.search_list);
        this.mSearchList = recyclerView;
        recyclerView.setAdapter(this.mSearchAdapter);
        this.mSearchList.setLayoutManager(new LinearLayoutManager(view.getContext()));
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.sonyericsson.music.search.SearchFragment.5
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                SearchFragment.this.closeInputMethod();
                SearchFragment.this.mPaddedListScroller.onPaddedHeaderListScrollStateChanged(SearchFragment.this.getToolbarControl(), i);
            }
        };
        this.mOnScrollListener = onScrollListener;
        this.mSearchList.addOnScrollListener(onScrollListener);
        this.mProgress = (ProgressBar) view.findViewById(R.id.progress_bar);
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if (!UIUtils.isTabletLayout(musicActivity)) {
            musicActivity.setActionBarTitle(GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        musicActivity.disableCastButtonVisibilityUpdate(true);
        if (bundle == null && !TextUtils.isEmpty(getArguments().getString(KEY_QUERY_ARG))) {
            this.mLaunchQueryHandled = false;
        }
        this.mShouldClose = true;
    }

    @Override // com.sonyericsson.music.library.PaddedHeaderListScroller.PaddedHeaderListScrollerListener
    public int paddingHeightVisible() {
        return Math.max(0, this.mSearchList.getPaddingTop() - this.mSearchList.computeVerticalScrollOffset());
    }

    public void populateQuery(String str) {
        this.mQueryText = str;
        MusicSearchView musicSearchView = this.mSearchView;
        if (musicSearchView != null) {
            musicSearchView.setQuery(str, false);
        }
    }
}
