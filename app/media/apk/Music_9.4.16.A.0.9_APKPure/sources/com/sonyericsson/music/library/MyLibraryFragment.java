package com.sonyericsson.music.library;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ToolbarControl;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.ui.SlidingTabLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class MyLibraryFragment extends BaseFragment {
    public static final String KEY_PAGE = "page_key";
    static final int SCROLL_STATE_NOT_INITIALIZED = -1;
    public static final String TAG = "my_library_tag";
    MyLibraryAdapter mAdapter;
    Handler mHandler;
    boolean mIsPaging = false;
    ViewPager mPager;
    private List<Page> mPages;
    int mScrollState;
    SlidingTabLayout mSlidingTabLayout;

    /* loaded from: classes.dex */
    private class DelegateActivePageScroller extends ToolbarControl.ToolbarScroller {
        public DelegateActivePageScroller(ToolbarControl toolbarControl) {
            super(toolbarControl);
        }

        private ToolbarControl.ToolbarScroller getCurrentScroller() {
            MyLibraryFragment myLibraryFragment = MyLibraryFragment.this;
            return myLibraryFragment.mAdapter.getChildScroller(myLibraryFragment.mPager.getCurrentItem());
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScroll(int i) {
            ToolbarControl.ToolbarScroller currentScroller = getCurrentScroller();
            if (MyLibraryFragment.this.mIsPaging || currentScroller == null) {
                return;
            }
            currentScroller.onScroll(i);
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScrollEnd(boolean z, float f) {
            ToolbarControl.ToolbarScroller currentScroller = getCurrentScroller();
            if (currentScroller != null) {
                currentScroller.onScrollEnd(z, f);
            }
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScrollStart() {
            ToolbarControl.ToolbarScroller currentScroller = getCurrentScroller();
            if (currentScroller != null) {
                currentScroller.onScrollStart();
            }
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void setScrollAllowed(boolean z) {
            ToolbarControl.ToolbarScroller currentScroller = getCurrentScroller();
            if (currentScroller != null) {
                currentScroller.setScrollAllowed(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MyLibraryAdapter extends FragmentPagerAdapter {
        @SuppressLint({"UseSparseArrays"})
        private final Map<Integer, ToolbarControl.ToolbarScroller> mChildScrollers;
        private final Context mContext;
        private final List<Page> mPageList;
        private final ToolbarControl mToolbarControl;

        public MyLibraryAdapter(Context context, FragmentManager fragmentManager, List<Page> list, ToolbarControl toolbarControl) {
            super(fragmentManager);
            this.mChildScrollers = new HashMap();
            this.mContext = context;
            this.mPageList = list;
            this.mToolbarControl = toolbarControl;
        }

        public void destroyItem(ViewGroup viewGroup, int i) {
            Page page;
            Fragment fragment;
            List<Page> list = this.mPageList;
            if (list == null || i >= list.size() || (fragment = (page = this.mPageList.get(i)).getFragment()) == null) {
                return;
            }
            destroyItem(viewGroup, i, (Object) fragment);
            page.setFragment(null);
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            super.destroyItem(viewGroup, i, obj);
            this.mChildScrollers.remove(Integer.valueOf(i));
        }

        public ToolbarControl.ToolbarScroller getChildScroller(int i) {
            return this.mChildScrollers.get(Integer.valueOf(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.mPageList.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return this.mPageList.get(i).getLibraryBaseFragment(i);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            if (obj instanceof AlbumsFragment) {
                return -2;
            }
            ((LibraryListFragment) obj).update();
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return this.mContext.getString(this.mPageList.get(i).getPageTitleResId());
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            Object instantiateItem = super.instantiateItem(viewGroup, i);
            if (instantiateItem != null) {
                BaseFragment baseFragment = (BaseFragment) instantiateItem;
                this.mPageList.get(i).setFragment(baseFragment);
                this.mChildScrollers.put(Integer.valueOf(i), baseFragment.onGetToolbarScroller(this.mToolbarControl));
                baseFragment.setUserVisibleHint(true);
            }
            return instantiateItem;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
            super.setPrimaryItem(viewGroup, i, obj);
            if (obj != null) {
                ((Fragment) obj).setUserVisibleHint(true);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Updateable {
        void update();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreToolbar(int i) {
        ToolbarControl toolbarControl = getToolbarControl();
        if (toolbarControl != null) {
            toolbarControl.animateTo(0.0f);
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    public String getSubTag() {
        ViewPager viewPager;
        List<Page> list = this.mPages;
        if (list == null || (viewPager = this.mPager) == null) {
            return null;
        }
        return list.get(viewPager.getCurrentItem()).getTag();
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected boolean isTargetForBackgroundColor() {
        return false;
    }

    public void moveToPage(final Page page) {
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.library.MyLibraryFragment.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentActivity activity = MyLibraryFragment.this.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                ViewPager viewPager = MyLibraryFragment.this.mPager;
                int currentItem = viewPager != null ? viewPager.getCurrentItem() : -1;
                int indexOf = MyLibraryFragment.this.mPages.indexOf(page);
                if (currentItem == -1 || currentItem == indexOf) {
                    return;
                }
                MyLibraryFragment.this.mPager.setCurrentItem(indexOf, true);
            }
        }, 300L);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected int onApplyTopPadding(int i, int i2) {
        return i;
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Page page;
        this.mScrollState = -1;
        View inflate = layoutInflater.inflate(R.layout.frag_viewpager, viewGroup, false);
        this.mHandler = new Handler();
        ViewPager viewPager = (ViewPager) inflate.findViewById(R.id.pager);
        this.mPager = viewPager;
        viewPager.setOffscreenPageLimit(3);
        Page[] enabledPages = Page.getEnabledPages(getContext());
        this.mPages = new ArrayList(enabledPages.length);
        for (Page page2 : enabledPages) {
            this.mPages.add(page2);
        }
        if (UIUtils.isRTL(getActivity())) {
            Collections.reverse(this.mPages);
        }
        MyLibraryAdapter myLibraryAdapter = new MyLibraryAdapter(getActivity(), getChildFragmentManager(), this.mPages, getToolbarControl());
        this.mAdapter = myLibraryAdapter;
        this.mPager.setAdapter(myLibraryAdapter);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) layoutInflater.inflate(R.layout.sliding_tab_layout, viewGroup, false);
        this.mSlidingTabLayout = slidingTabLayout;
        setAppBarFooter(slidingTabLayout);
        this.mSlidingTabLayout.setCustomTabColorizer(new SlidingTabLayout.TabColorizer() { // from class: com.sonyericsson.music.library.MyLibraryFragment.1
            @Override // com.sonyericsson.music.ui.SlidingTabLayout.TabColorizer
            public int getDividerColor(int i) {
                return 0;
            }

            @Override // com.sonyericsson.music.ui.SlidingTabLayout.TabColorizer
            public int getIndicatorColor(int i) {
                MusicActivity musicActivity = MyLibraryFragment.this.getMusicActivity();
                if (musicActivity != null) {
                    return ThemeColor.accent(musicActivity);
                }
                return -1;
            }
        });
        this.mSlidingTabLayout.setViewPager(this.mPager);
        this.mSlidingTabLayout.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.sonyericsson.music.library.MyLibraryFragment.2
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                MyLibraryFragment myLibraryFragment = MyLibraryFragment.this;
                myLibraryFragment.mScrollState = i;
                myLibraryFragment.mIsPaging = i != 0;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(final int i) {
                MusicActivity musicActivity = MyLibraryFragment.this.getMusicActivity();
                if (musicActivity != null && !musicActivity.isFinishing()) {
                    musicActivity.setDrawerHighlight(((Page) MyLibraryFragment.this.mPages.get(i)).getTag());
                }
                MyLibraryFragment myLibraryFragment = MyLibraryFragment.this;
                if (myLibraryFragment.mScrollState == -1) {
                    myLibraryFragment.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.library.MyLibraryFragment.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MyLibraryFragment.this.mSlidingTabLayout.scrollToTab(i, 0);
                        }
                    });
                }
                MyLibraryFragment.this.restoreToolbar(i);
            }
        });
        setTitle();
        if (bundle == null) {
            Page page3 = this.mPages.get(0);
            if (getArguments() != null && (page = (Page) getArguments().getSerializable("page_key")) != null) {
                page3 = page;
            }
            this.mPager.setCurrentItem(this.mPages.indexOf(page3));
        }
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        setAppBarFooter(null);
        this.mSlidingTabLayout.setOnPageChangeListener(null);
        getActivity().invalidateOptionsMenu();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.BaseFragment
    public ToolbarControl.ToolbarScroller onGetToolbarScroller(ToolbarControl toolbarControl) {
        return new DelegateActivePageScroller(toolbarControl);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ViewPager viewPager = this.mPager;
        if (viewPager != null) {
            bundle.putInt("page_key", viewPager.getCurrentItem());
        }
    }

    public void reloadCurrentMyLibraryFragment() {
        int currentItem = this.mPager.getCurrentItem();
        if (currentItem < 0 || currentItem >= this.mAdapter.getCount()) {
            return;
        }
        this.mAdapter.notifyDataSetChanged();
        this.mAdapter.destroyItem(this.mPager, currentItem);
        this.mAdapter.instantiateItem((ViewGroup) this.mPager, currentItem);
        this.mAdapter.finishUpdate((ViewGroup) this.mPager);
    }
}
