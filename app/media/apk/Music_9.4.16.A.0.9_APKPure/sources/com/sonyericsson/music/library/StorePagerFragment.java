package com.sonyericsson.music.library;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ToolbarControl;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.library.store.StoreFragment;
import com.sonyericsson.music.library.store.StorePage;
import com.sonyericsson.music.ui.SlidingTabLayout;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class StorePagerFragment extends BaseFragment {
    public static final String FRAGMENT_TAG = "fragment_tag";
    public static final String KEY_PAGE = "page_key";
    public static final String KEY_STORE_PAGES = "key_store_pages";
    public static final String TAG_CHARTS = "mora_charts";
    public static final String TAG_NEW_RELEASES = "mora_new_releases";
    String mFragmentTag;
    private boolean mIsSearchVisible;
    private MenuItem mSearchMenuItem;
    private SlidingTabLayout mSlidingTabLayout;
    private StorePagerAdapter mStorePagerAdapter;
    private List<StorePage> mStorePages;
    private ViewPager mViewPager;

    /* loaded from: classes.dex */
    private static class StorePagerAdapter extends FragmentPagerAdapter {
        private final Context mContext;
        private final String mFragmentTag;
        private final List<StorePage> mStorePages;

        StorePagerAdapter(FragmentManager fragmentManager, Context context, List<StorePage> list, String str) {
            super(fragmentManager);
            this.mContext = context;
            this.mStorePages = list;
            this.mFragmentTag = str;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.mStorePages.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return StoreFragment.newInstance(i, this.mStorePages.get(i).getStorePageContent(), "mora_charts".equals(this.mFragmentTag));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return this.mContext.getString(this.mStorePages.get(i).getTitleResId());
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    public String getSubTag() {
        return this.mFragmentTag;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem findItem = menu.findItem(R.id.menu_option_search);
        this.mSearchMenuItem = findItem;
        if (findItem != null) {
            this.mIsSearchVisible = findItem.isVisible();
            this.mSearchMenuItem.setVisible(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string = getArguments().getString(FRAGMENT_TAG);
        this.mFragmentTag = string;
        if (string != null) {
            ArrayList parcelableArrayList = getArguments().getParcelableArrayList(KEY_STORE_PAGES);
            this.mStorePages = parcelableArrayList;
            if (parcelableArrayList != null) {
                View inflate = layoutInflater.inflate(R.layout.store_pager, viewGroup, false);
                this.mStorePagerAdapter = new StorePagerAdapter(getChildFragmentManager(), getContext(), this.mStorePages, this.mFragmentTag);
                ViewPager viewPager = (ViewPager) inflate.findViewById(R.id.pager);
                this.mViewPager = viewPager;
                viewPager.setOffscreenPageLimit(1);
                this.mViewPager.setAdapter(this.mStorePagerAdapter);
                SlidingTabLayout slidingTabLayout = (SlidingTabLayout) layoutInflater.inflate(R.layout.sliding_tab_layout, viewGroup, false);
                this.mSlidingTabLayout = slidingTabLayout;
                setAppBarFooter(slidingTabLayout);
                this.mSlidingTabLayout.setCustomTabColorizer(new SlidingTabLayout.TabColorizer() { // from class: com.sonyericsson.music.library.StorePagerFragment.1
                    @Override // com.sonyericsson.music.ui.SlidingTabLayout.TabColorizer
                    public int getDividerColor(int i) {
                        return 0;
                    }

                    @Override // com.sonyericsson.music.ui.SlidingTabLayout.TabColorizer
                    public int getIndicatorColor(int i) {
                        MusicActivity musicActivity = StorePagerFragment.this.getMusicActivity();
                        if (musicActivity != null) {
                            return ThemeColor.accent(musicActivity);
                        }
                        return -1;
                    }
                });
                this.mSlidingTabLayout.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.sonyericsson.music.library.StorePagerFragment.2
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageSelected(int i) {
                        ToolbarControl toolbarControl = StorePagerFragment.this.getToolbarControl();
                        if (toolbarControl != null) {
                            toolbarControl.animateTo(0.0f);
                        }
                    }
                });
                this.mSlidingTabLayout.setViewPager(this.mViewPager);
                setTitle();
                setHasOptionsMenu(true);
                return inflate;
            }
            throw new IllegalArgumentException("KEY_STORE_PAGES can not return a null value");
        }
        throw new IllegalArgumentException("TAG can not return a null value");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        setAppBarFooter(null);
        this.mSlidingTabLayout.setOnPageChangeListener(null);
        MenuItem menuItem = this.mSearchMenuItem;
        if (menuItem != null) {
            menuItem.setVisible(this.mIsSearchVisible);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null) {
            bundle.putInt("page_key", viewPager.getCurrentItem());
        }
        super.onSaveInstanceState(bundle);
    }
}
