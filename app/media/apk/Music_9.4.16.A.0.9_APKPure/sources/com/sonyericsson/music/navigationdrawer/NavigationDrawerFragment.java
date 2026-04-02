package com.sonyericsson.music.navigationdrawer;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.MusicApplication;
import com.sonyericsson.music.MusicFragmentManager;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.AvailabilityUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.common.ViewUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsProxy;
import com.sonyericsson.music.extension.ExtensionProvider;
import com.sonyericsson.music.fullplayer.PlayerFragment;
import com.sonyericsson.music.landingpage.LandingPageFragment;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.FoldersFragment;
import com.sonyericsson.music.library.GoogleDriveFragment;
import com.sonyericsson.music.library.Page;
import com.sonyericsson.music.library.store.MoraChartsGenres;
import com.sonyericsson.music.library.store.MoraNewReleasesGenres;
import com.sonyericsson.music.metadata.cloud.GoogleDriveUtils;
import com.sonyericsson.music.navigationdrawer.NavigationDrawerAdapter;
import com.sonyericsson.music.playqueue.PlayqueueFragment;
import com.sonyericsson.music.ui.BlurredDrawerContainer;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class NavigationDrawerFragment extends BaseFragment implements LoaderManager.LoaderCallbacks, View.OnTouchListener, FragmentManager.OnBackStackChangedListener, MusicApplication.ConfigFetchCompleteListener, View.OnClickListener {
    private static final int EXTENSIONS_MENU_ITEMS_LOADER = 12;
    private static final int NO_CURRENT_SELECTION = -1;
    private static final String PREF_KEY_IS_MORA_DISABLED = "is_mora_disabled";
    private static final String PREF_USER_LEARNED_DRAWER = "navigation_drawer_learned";
    private static final String STATE_SELECTED_POSITION = "selected_navigation_drawer_position";
    private View mContent;
    private NavigationDrawerDelegate mDelegate;
    private NavigationMenuItem mDividerMenuItem;
    private BlurredDrawerContainer mDrawerBackground;
    private DrawerLayout mDrawerLayout;
    private RecyclerView mDrawerListView;
    private ActionBarDrawerToggle mDrawerToggle;
    private View mDrawerTopShade;
    private RecyclerView mExtensionsListView;
    private NavigationDrawerAdapter mExtensionsMenuAdapter;
    private View mExtensionsWrapper;
    private View mFragmentContainerView;
    private boolean mFromSavedInstanceState;
    private Handler mHandler;
    private NavigationDrawerAdapter mMenuAdapter;
    private NavigationMenuItem mPodcastMenuItem;
    private View mRootView;
    private NavigationMenuItem mSettingsMenuItem;
    private boolean mUserLearnedDrawer;
    private NavigationMenuTopItem menuTopItem;
    private int mCurrentSelectedPosition = -1;
    private final List<NavigationMenuItem> mMenuItems = new ArrayList();
    private final List<NavigationMenuItem> mStaticMenuItems = new ArrayList();
    private final List<NavigationMenuItem> mExtensionMenuItems = new ArrayList();
    private final ArrayList<MenuLoadedListener> mMenuLoadedListeners = new ArrayList<>();
    private AtomicBoolean mListenersNotified = new AtomicBoolean(false);
    private boolean mDrawerItemClicked = false;
    private boolean mIsMoraDisabled = false;
    private boolean mIsGoogleDriveDisabled = false;
    private final ContentObserver mExtensionsObserver = new ContentObserver(new Handler()) { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.1
        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            FragmentActivity activity = NavigationDrawerFragment.this.getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            NavigationDrawerFragment.this.getLoaderManager().restartLoader(12, null, NavigationDrawerFragment.this);
        }
    };
    private NavigationDrawerAdapter.NavigationMenuItemListener mDrawerListener = new NavigationDrawerAdapter.NavigationMenuItemListener() { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.2
        private void reportMoraClicks(NavigationMenuItem navigationMenuItem) {
            String str;
            String menuItemTag = navigationMenuItem.getMenuItemTag();
            String str2 = "mora_new_releases";
            if ("mora_new_releases".equals(menuItemTag)) {
                str = GoogleAnalyticsConstants.Labels.NEW_RELEASES;
            } else {
                str2 = "mora_charts";
                if ("mora_charts".equals(menuItemTag)) {
                    str = GoogleAnalyticsConstants.Labels.CHARTS;
                } else {
                    str2 = null;
                    str = null;
                }
            }
            if (str != null) {
                FirebaseAnalyticsProxy.logEvent(NavigationDrawerFragment.this.getMusicActivity(), str2);
                GoogleAnalyticsProxy.sendEvent(NavigationDrawerFragment.this.getMusicActivity(), GoogleAnalyticsConstants.Categories.MORA, GoogleAnalyticsConstants.Actions.OPEN, str, 0L);
            }
        }

        @Override // com.sonyericsson.music.navigationdrawer.NavigationDrawerAdapter.NavigationMenuItemListener
        public void onItemClick(int i) {
            NavigationMenuItem item = NavigationDrawerFragment.this.mMenuAdapter.getItem(i);
            if (item != null) {
                reportMoraClicks(item);
                NavigationDrawerFragment.this.mCurrentSelectedPosition = i;
                NavigationDrawerFragment.this.mDrawerItemClicked = true;
                NavigationDrawerFragment.this.closeDrawer();
            }
        }
    };
    private NavigationDrawerAdapter.NavigationMenuItemListener mExtensionsListener = new NavigationDrawerAdapter.NavigationMenuItemListener() { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.3
        @Override // com.sonyericsson.music.navigationdrawer.NavigationDrawerAdapter.NavigationMenuItemListener
        public void onItemClick(int i) {
            NavigationMenuItem item = NavigationDrawerFragment.this.mExtensionsMenuAdapter.getItem(i);
            if (item != null) {
                item.menuItemAction(NavigationDrawerFragment.this.getMusicActivity(), null);
                NavigationDrawerFragment.this.closeDrawer();
            }
        }
    };

    /* loaded from: classes.dex */
    public enum DrawerIndicator {
        DRAWER(0),
        BACK(R.drawable.ic_arrow_back),
        MINIMIZE(R.drawable.ic_minimize),
        CLOSE(R.drawable.ic_close);
        
        private int mResId;

        DrawerIndicator(int i) {
            this.mResId = i;
        }

        public Drawable getDrawable(Context context) {
            int i = this.mResId;
            if (i == 0) {
                return null;
            }
            return ContextCompat.getDrawable(context, i);
        }
    }

    /* loaded from: classes.dex */
    public interface MenuLoadedListener {
        void onStaticItemsLoaded();
    }

    /* loaded from: classes.dex */
    public interface NavigationDrawerDelegate {
        void onNavigationDrawerItemSelected(NavigationMenuListItem navigationMenuListItem);
    }

    private int getLandingPagePosition() {
        if (this.mMenuItems.isEmpty()) {
            return -1;
        }
        int i = 0;
        for (NavigationMenuItem navigationMenuItem : this.mMenuItems) {
            if (navigationMenuItem.isInitialItem()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private void initStaticItems() {
        if (!this.mStaticMenuItems.isEmpty()) {
            this.mStaticMenuItems.clear();
        }
        MusicActivity musicActivity = getMusicActivity();
        this.menuTopItem = new NavigationMenuTopItem();
        this.mDividerMenuItem = new NavigationMenuDividerItem();
        NavigationMenuListItem navigationMenuListItem = new NavigationMenuListItem(getString(R.string.music_home), R.drawable.drawer_home, LandingPageFragment.class, LandingPageFragment.TAG);
        navigationMenuListItem.setIsInitialItem(true);
        navigationMenuListItem.setActionBarTitle(getString(R.string.music_app_action_bar_title_txt));
        this.mStaticMenuItems.add(navigationMenuListItem);
        this.mStaticMenuItems.add(new NavigationMenuListItem(getString(R.string.tile_playqueue), R.drawable.drawer_playqueue, PlayqueueFragment.class, PlayqueueFragment.TAG));
        for (Page page : Page.getEnabledPages(musicActivity)) {
            this.mStaticMenuItems.add(new MyLibraryNavigationMenuItem(musicActivity, page));
        }
        this.mStaticMenuItems.add(new NavigationMenuListItem(getString(R.string.tile_folders), R.drawable.drawer_folders, FoldersFragment.class, FoldersFragment.TAG));
        if (GoogleDriveUtils.isGoogleDriveAvailable(musicActivity)) {
            this.mStaticMenuItems.add(new NoFragmentMenuItem(getString(R.string.music_notification_channel_google_drive), R.drawable.drawer_drive, GoogleDriveFragment.TAG));
        }
        this.mPodcastMenuItem = new NoFragmentMenuItem(getString(R.string.tile_podcast), R.drawable.drawer_podcast, "Podcast");
        if (AvailabilityUtils.isMoraStoreEnabled(musicActivity) && !this.mIsMoraDisabled) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(MoraNewReleasesGenres.TOTAL.getStorePage());
            arrayList.add(MoraNewReleasesGenres.JAPANESE.getStorePage());
            arrayList.add(MoraNewReleasesGenres.WESTERN_AND_ASIAN.getStorePage());
            arrayList.add(MoraNewReleasesGenres.HIRES.getStorePage());
            List<NavigationMenuItem> list = this.mStaticMenuItems;
            int i = R.string.mora_section_new_releases;
            list.add(new MoraNavigationMenuItem(musicActivity, i, R.drawable.drawer_new_releases, arrayList, i, "mora_new_releases"));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(MoraChartsGenres.TOTAL.getStorePage());
            arrayList2.add(MoraChartsGenres.JAPANESE.getStorePage());
            arrayList2.add(MoraChartsGenres.WESTERN_AND_ASIAN.getStorePage());
            arrayList2.add(MoraChartsGenres.HIRES.getStorePage());
            List<NavigationMenuItem> list2 = this.mStaticMenuItems;
            int i2 = R.string.mora_section_charts;
            list2.add(new MoraNavigationMenuItem(musicActivity, i2, R.drawable.drawer_charts, arrayList2, i2, "mora_charts"));
        }
        this.mSettingsMenuItem = new NoFragmentMenuItem(getString(R.string.music_settings_option), R.drawable.drawer_settings, "Settings");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNotOpenPlayer() {
        return getMusicActivity() == null || getMusicActivity().getTopFragment() == null || !PlayerFragment.TAG.equals(getMusicActivity().getTopFragment().getTag());
    }

    private void populateList() {
        View view;
        int i;
        MusicActivity musicActivity = getMusicActivity();
        if (musicActivity == null) {
            return;
        }
        this.mMenuItems.clear();
        this.mMenuItems.add(this.menuTopItem);
        if (!this.mStaticMenuItems.isEmpty()) {
            List<NavigationMenuItem> list = this.mMenuItems;
            list.addAll(list.size(), this.mStaticMenuItems);
        }
        if (AvailabilityUtils.isPodcastAvailable(musicActivity) && PermissionUtils.isDataAllowed(musicActivity)) {
            this.mMenuItems.add(this.mPodcastMenuItem);
        }
        this.mMenuItems.add(this.mDividerMenuItem);
        this.mMenuItems.add(this.mSettingsMenuItem);
        this.mExtensionsMenuAdapter.swapData(this.mExtensionMenuItems);
        if (this.mExtensionMenuItems.size() > 0) {
            if (UIUtils.isEteEnabled() && UIUtils.isScreenPortrait(musicActivity)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mExtensionsWrapper.getLayoutParams();
                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, UIUtils.getNavigationBarHeight(musicActivity));
                this.mExtensionsWrapper.setLayoutParams(layoutParams);
            }
            view = this.mExtensionsWrapper;
            i = 0;
        } else {
            view = this.mExtensionsWrapper;
            i = 8;
        }
        view.setVisibility(i);
        this.mMenuAdapter.swapData(this.mMenuItems);
        if (!this.mListenersNotified.get() && !this.mStaticMenuItems.isEmpty()) {
            this.mListenersNotified.set(true);
            this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = new ArrayList(NavigationDrawerFragment.this.mMenuLoadedListeners).iterator();
                    while (it.hasNext()) {
                        ((MenuLoadedListener) it.next()).onStaticItemsLoaded();
                    }
                }
            });
        }
        BaseFragment topFragment = musicActivity.getTopFragment();
        if (topFragment != null) {
            setFocus(topFragment.getSubTag() != null ? topFragment.getSubTag() : topFragment.getTag());
        }
    }

    private void scheduleInitLoaders() {
        getMusicActivity().runAfterStartup(new MusicActivity.StartupTask() { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.4
            @Override // com.sonyericsson.music.MusicActivity.StartupTask
            public void run(MusicActivity musicActivity) {
                if (musicActivity.isFinishing() || !NavigationDrawerFragment.this.isAdded()) {
                    return;
                }
                NavigationDrawerFragment.this.getLoaderManager().initLoader(12, null, NavigationDrawerFragment.this);
            }
        });
    }

    public void addMenuLoadedListener(MenuLoadedListener menuLoadedListener) {
        if (!this.mMenuLoadedListeners.contains(menuLoadedListener)) {
            this.mMenuLoadedListeners.add(menuLoadedListener);
        }
        if (this.mListenersNotified.get()) {
            menuLoadedListener.onStaticItemsLoaded();
        }
    }

    public void closeAndLockDrawer() {
        this.mDrawerLayout.setDrawerLockMode(1);
    }

    public void closeDrawer() {
        DrawerLayout drawerLayout = this.mDrawerLayout;
        if (drawerLayout != null) {
            drawerLayout.closeDrawer(this.mFragmentContainerView);
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected BaseFragment.BackgroundColorSetting getBackgroundColorSetting() {
        return BaseFragment.BackgroundColorSetting.NONE;
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected boolean isContentFragment() {
        return false;
    }

    public boolean isDrawerOpen() {
        DrawerLayout drawerLayout = this.mDrawerLayout;
        return drawerLayout != null && drawerLayout.isDrawerOpen(this.mFragmentContainerView);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected boolean isTargetForBackgroundColor() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        populateList();
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChanged() {
        String rootFragmentTag;
        FragmentManager fragmentManager = getFragmentManager();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        this.mCurrentSelectedPosition = backStackEntryCount > 0 ? -1 : getLandingPagePosition();
        FragmentManager.BackStackEntry backStackEntryAt = backStackEntryCount == 0 ? null : fragmentManager.getBackStackEntryAt(backStackEntryCount - 1);
        BaseFragment baseFragment = backStackEntryAt != null ? (BaseFragment) fragmentManager.findFragmentByTag(backStackEntryAt.getName()) : null;
        if (baseFragment != null) {
            rootFragmentTag = baseFragment.getSubTag();
        } else {
            MusicActivity musicActivity = getMusicActivity();
            MusicFragmentManager musicFragmentManager = musicActivity != null ? musicActivity.getMusicFragmentManager() : null;
            if (musicFragmentManager == null) {
                return;
            }
            rootFragmentTag = musicFragmentManager.getRootFragmentTag();
        }
        setFocus(rootFragmentTag);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((MusicActivity) getActivity()).onBackPressedInner(MusicActivity.BackSource.HOME);
    }

    @Override // com.sonyericsson.music.MusicApplication.ConfigFetchCompleteListener
    public void onConfigFetchComplete() {
        boolean z;
        boolean isMoraDisabled = MusicApplication.isMoraDisabled();
        if (this.mIsMoraDisabled != isMoraDisabled) {
            this.mIsMoraDisabled = isMoraDisabled;
            PreferenceManager.getDefaultSharedPreferences(getActivity()).edit().putBoolean(PREF_KEY_IS_MORA_DISABLED, this.mIsMoraDisabled).apply();
            z = true;
        } else {
            z = false;
        }
        if (this.mIsGoogleDriveDisabled == ActivityProcessPreferenceUtils.getGoogleDriveDisabled(getActivity()) && !z) {
            return;
        }
        initStaticItems();
        populateList();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mDrawerToggle.onConfigurationChanged(configuration);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        this.mUserLearnedDrawer = defaultSharedPreferences.getBoolean(PREF_USER_LEARNED_DRAWER, false);
        NavigationDrawerAdapter navigationDrawerAdapter = new NavigationDrawerAdapter(getMusicActivity());
        this.mMenuAdapter = navigationDrawerAdapter;
        navigationDrawerAdapter.setHasStableIds(true);
        NavigationDrawerAdapter navigationDrawerAdapter2 = new NavigationDrawerAdapter(getMusicActivity());
        this.mExtensionsMenuAdapter = navigationDrawerAdapter2;
        navigationDrawerAdapter2.setHasStableIds(true);
        if (bundle != null) {
            this.mCurrentSelectedPosition = bundle.getInt(STATE_SELECTED_POSITION);
            this.mFromSavedInstanceState = true;
        }
        this.mHandler = new Handler();
        getFragmentManager().addOnBackStackChangedListener(this);
        this.mIsMoraDisabled = defaultSharedPreferences.getBoolean(PREF_KEY_IS_MORA_DISABLED, false);
        this.mIsGoogleDriveDisabled = ActivityProcessPreferenceUtils.getGoogleDriveDisabled(getActivity());
        initStaticItems();
        scheduleInitLoaders();
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        if (i != 12) {
            return null;
        }
        return new LoaderExtensionsMenu(getMusicActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.frag_navigation_drawer, viewGroup, false);
        inflate.setOnTouchListener(this);
        this.mRootView = inflate;
        this.mContent = inflate.findViewById(R.id.content);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.drawer_list);
        this.mDrawerListView = recyclerView;
        recyclerView.setNextFocusDownId(R.id.extensions_list);
        this.mDrawerListView.setAdapter(this.mMenuAdapter);
        this.mDrawerListView.setLayoutManager(new LinearLayoutManager(this.mRootView.getContext()));
        this.mMenuAdapter.setListener(this.mDrawerListener);
        this.mExtensionsWrapper = inflate.findViewById(R.id.extensions_wrap);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.extensions_list);
        this.mExtensionsListView = recyclerView2;
        recyclerView2.setAdapter(this.mExtensionsMenuAdapter);
        this.mExtensionsListView.setLayoutManager(new LinearLayoutManager(this.mRootView.getContext()));
        this.mExtensionsMenuAdapter.setListener(this.mExtensionsListener);
        this.mDrawerTopShade = inflate.findViewById(R.id.navigation_drawer_top_shade);
        MusicApplication.addConfigFetchCompleteListener(this);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getFragmentManager().removeOnBackStackChangedListener(this);
        MusicApplication.removeConfigFetchCompleteListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        UIUtils.setNavigationBarContrastEnforced(getActivity(), false);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, com.sonyericsson.music.ui.MusicLayout.OnInsetsListener
    public void onInsetsChanged(Rect rect) {
        super.onInsetsChanged(rect);
        boolean z = getResources().getConfiguration().getLayoutDirection() == 1;
        boolean isSeascapeMode = UIUtils.isSeascapeMode(getContext());
        int i = (!z || isSeascapeMode) ? 0 : rect.right;
        int i2 = (!isSeascapeMode || z) ? 0 : rect.left;
        ViewUtils.safeSetWidth(this.mRootView, ((int) getResources().getDimension(R.dimen.navigation_drawer_width)) + i + i2);
        ViewUtils.safeSetPadding(this.mContent, i2, 0, i, 0);
        ViewUtils.safeSetHeight(this.mDrawerTopShade, rect.top);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, List<NavigationMenuItem> list) {
        if (loader.getId() == 12) {
            this.mExtensionMenuItems.clear();
            this.mExtensionMenuItems.addAll(list);
        }
        populateList();
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.mDrawerToggle.onOptionsItemSelected(menuItem) || super.onOptionsItemSelected(menuItem);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isDrawerOpen() && isNotOpenPlayer()) {
            UIUtils.setNavigationBarContrastEnforced(getActivity(), true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(STATE_SELECTED_POSITION, this.mCurrentSelectedPosition);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        MusicActivity musicActivity = (MusicActivity) getActivity();
        musicActivity.getContentResolver().registerContentObserver(ExtensionProvider.getExtensionManagerContentUri(musicActivity), true, this.mExtensionsObserver);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((MusicActivity) getActivity()).getContentResolver().unregisterContentObserver(this.mExtensionsObserver);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return true;
    }

    public void openDrawer() {
        this.mDrawerLayout.openDrawer(this.mFragmentContainerView);
    }

    public void removeMenuLoadedListener(MenuLoadedListener menuLoadedListener) {
        this.mMenuLoadedListeners.remove(menuLoadedListener);
    }

    public void reset() {
        this.mCurrentSelectedPosition = -1;
    }

    public void setDelegate(NavigationDrawerDelegate navigationDrawerDelegate) {
        this.mDelegate = navigationDrawerDelegate;
    }

    public void setDrawerIndicator(DrawerIndicator drawerIndicator) {
        ActionBarDrawerToggle actionBarDrawerToggle;
        boolean z;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (drawerIndicator == DrawerIndicator.DRAWER) {
                actionBarDrawerToggle = this.mDrawerToggle;
                z = true;
            } else {
                this.mDrawerToggle.setHomeAsUpIndicator(drawerIndicator.getDrawable(activity));
                actionBarDrawerToggle = this.mDrawerToggle;
                z = false;
            }
            actionBarDrawerToggle.setDrawerIndicatorEnabled(z);
        }
    }

    public void setFocus(String str) {
        NavigationDrawerAdapter navigationDrawerAdapter = this.mMenuAdapter;
        if (navigationDrawerAdapter != null) {
            int positionOfFragment = navigationDrawerAdapter.getPositionOfFragment(str);
            if (positionOfFragment == -1) {
                this.mMenuAdapter.updateListItemHighlight(-1);
            } else if (this.mMenuItems.get(positionOfFragment).isStickySelect()) {
                this.mMenuAdapter.updateListItemHighlight(positionOfFragment);
            }
        }
    }

    public void setToolbarNavigationClickListener(View.OnClickListener onClickListener) {
        ActionBarDrawerToggle actionBarDrawerToggle = this.mDrawerToggle;
        if (onClickListener == null) {
            onClickListener = this;
        }
        actionBarDrawerToggle.setToolbarNavigationClickListener(onClickListener);
    }

    public void setup(int i, DrawerLayout drawerLayout) {
        this.mFragmentContainerView = getActivity().findViewById(i);
        this.mDrawerLayout = drawerLayout;
        MusicActivity musicActivity = getMusicActivity();
        BlurredDrawerContainer blurredDrawerContainer = (BlurredDrawerContainer) this.mFragmentContainerView;
        this.mDrawerBackground = blurredDrawerContainer;
        blurredDrawerContainer.attachToDrawerLayout(this.mDrawerLayout);
        this.mDrawerBackground.setBlurSource(this.mDrawerLayout.findViewById(R.id.content_group));
        this.mDrawerToggle = new ActionBarDrawerToggle(musicActivity, this.mDrawerLayout, musicActivity.getToolbar(), R.string.navigation_drawer_open, R.string.navigation_drawer_close) { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.5
            @Override // androidx.appcompat.app.ActionBarDrawerToggle, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(View view) {
                NavigationMenuItem item;
                super.onDrawerClosed(view);
                FragmentActivity activity = NavigationDrawerFragment.this.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                UIUtils.setNavigationBarContrastEnforced(NavigationDrawerFragment.this.getActivity(), false);
                NavigationDrawerFragment.this.mDrawerLayout.setFocusable(false);
                if (!NavigationDrawerFragment.this.mUserLearnedDrawer) {
                    NavigationDrawerFragment.this.mUserLearnedDrawer = true;
                    PreferenceManager.getDefaultSharedPreferences(activity).edit().putBoolean(NavigationDrawerFragment.PREF_USER_LEARNED_DRAWER, true).apply();
                }
                if (NavigationDrawerFragment.this.isAdded() && NavigationDrawerFragment.this.mDrawerItemClicked) {
                    if (NavigationDrawerFragment.this.mCurrentSelectedPosition != -1 && (item = NavigationDrawerFragment.this.mMenuAdapter.getItem(NavigationDrawerFragment.this.mCurrentSelectedPosition)) != null) {
                        item.menuItemAction(NavigationDrawerFragment.this.getMusicActivity(), NavigationDrawerFragment.this.mDelegate);
                        NavigationDrawerFragment.this.mDrawerItemClicked = false;
                    }
                    activity.invalidateOptionsMenu();
                }
            }

            @Override // androidx.appcompat.app.ActionBarDrawerToggle, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerOpened(View view) {
                super.onDrawerOpened(view);
                if (NavigationDrawerFragment.this.isAdded()) {
                    NavigationDrawerFragment.this.mDrawerLayout.setFocusable(true);
                    NavigationDrawerFragment.this.mDrawerListView.requestFocus();
                    MusicActivity musicActivity2 = NavigationDrawerFragment.this.getMusicActivity();
                    if (musicActivity2 == null || musicActivity2.isFinishing()) {
                        return;
                    }
                    musicActivity2.invalidateOptionsMenu();
                }
            }

            @Override // androidx.appcompat.app.ActionBarDrawerToggle, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerSlide(View view, float f) {
                if (NavigationDrawerFragment.this.isNotOpenPlayer()) {
                    UIUtils.setNavigationBarContrastEnforced(NavigationDrawerFragment.this.getActivity(), f > 0.0f);
                }
                super.onDrawerSlide(view, 0.0f);
            }
        };
        setToolbarNavigationClickListener(null);
        if (!this.mUserLearnedDrawer && !this.mFromSavedInstanceState && ((MusicActivity) getActivity()).isLandingPageToBeShown()) {
            this.mDrawerLayout.openDrawer(this.mFragmentContainerView);
        }
        this.mDrawerLayout.post(new Runnable() { // from class: com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.6
            @Override // java.lang.Runnable
            public void run() {
                FragmentActivity activity = NavigationDrawerFragment.this.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                if (NavigationDrawerFragment.this.isDrawerOpen()) {
                    NavigationDrawerFragment.this.mDrawerBackground.onDrawerOpened(NavigationDrawerFragment.this.mFragmentContainerView);
                } else {
                    NavigationDrawerFragment.this.mDrawerBackground.onDrawerClosed(NavigationDrawerFragment.this.mFragmentContainerView);
                }
                NavigationDrawerFragment.this.mDrawerToggle.syncState();
            }
        });
        this.mDrawerLayout.addDrawerListener(this.mDrawerToggle);
    }

    public void showLandingPage() {
        NavigationMenuItem item;
        int landingPagePosition = getLandingPagePosition();
        NavigationDrawerAdapter navigationDrawerAdapter = this.mMenuAdapter;
        if (navigationDrawerAdapter == null || navigationDrawerAdapter.getItemCount() <= landingPagePosition || (item = this.mMenuAdapter.getItem(landingPagePosition)) == null || landingPagePosition == this.mCurrentSelectedPosition) {
            return;
        }
        this.mCurrentSelectedPosition = landingPagePosition;
        item.menuItemAction(getMusicActivity(), this.mDelegate);
    }

    public void toggleDrawer() {
        if (isDrawerOpen()) {
            closeDrawer();
        } else {
            openDrawer();
        }
    }

    public void tryToShowInitialPage() {
        NavigationDrawerAdapter navigationDrawerAdapter = this.mMenuAdapter;
        if (navigationDrawerAdapter == null || navigationDrawerAdapter.getItemCount() <= 0 || this.mCurrentSelectedPosition != -1) {
            return;
        }
        showLandingPage();
    }

    public void unlockDrawer() {
        this.mDrawerLayout.setDrawerLockMode(0);
    }
}
