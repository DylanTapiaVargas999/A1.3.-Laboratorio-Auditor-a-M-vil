package com.sonyericsson.music.library;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public abstract class Page {
    private static final int INVALID_POSITION = Integer.MIN_VALUE;
    private final int mIcon;
    private WeakReference<Fragment> mPageRef;
    private final int mPageTitleResId;
    private final String mTag;
    private final int mTitle;
    public static final Page PLAYLISTS = new AnonymousClass1("PLAYLISTS", 0, R.string.tile_playlists, R.drawable.drawer_playlists, PlaylistsFragment.TAG, R.string.tab_header_playlists);
    public static final Page ARTISTS = new AnonymousClass2("ARTISTS", 1, R.string.tile_artists, R.drawable.drawer_artist, ArtistsFragment.TAG, R.string.tab_header_artists);
    public static final Page ALBUMS = new AnonymousClass3("ALBUMS", 2, R.string.tile_albums, R.drawable.drawer_album, AlbumsFragment.TAG, R.string.tab_header_albums);
    public static final Page SONGS = new AnonymousClass4("SONGS", 3, R.string.tile_tracks, R.drawable.drawer_track, TracksFragment.TAG, R.string.tab_header_tracks);
    public static final Page GENRES = new AnonymousClass5("GENRES", 4, R.string.tile_genres, R.drawable.drawer_genre, GenresFragment.TAG, R.string.tab_header_genres);
    private static final /* synthetic */ Page[] $VALUES = $values();

    /* renamed from: com.sonyericsson.music.library.Page$1  reason: invalid class name */
    /* loaded from: classes.dex */
    enum AnonymousClass1 extends Page {
        private AnonymousClass1(String str, int i, int i2, int i3, String str2, int i4) {
            super(str, i, i2, i3, str2, i4);
        }

        @Override // com.sonyericsson.music.library.Page
        LibraryBaseFragment getLibraryBaseFragment(int i) {
            return PlaylistsFragment.newInstance(i);
        }
    }

    /* renamed from: com.sonyericsson.music.library.Page$2  reason: invalid class name */
    /* loaded from: classes.dex */
    enum AnonymousClass2 extends Page {
        private AnonymousClass2(String str, int i, int i2, int i3, String str2, int i4) {
            super(str, i, i2, i3, str2, i4);
        }

        @Override // com.sonyericsson.music.library.Page
        LibraryBaseFragment getLibraryBaseFragment(int i) {
            return ArtistsFragment.newInstance(i);
        }
    }

    /* renamed from: com.sonyericsson.music.library.Page$3  reason: invalid class name */
    /* loaded from: classes.dex */
    enum AnonymousClass3 extends Page {
        private AnonymousClass3(String str, int i, int i2, int i3, String str2, int i4) {
            super(str, i, i2, i3, str2, i4);
        }

        @Override // com.sonyericsson.music.library.Page
        LibraryBaseFragment getLibraryBaseFragment(int i) {
            return AlbumsFragment.newInstance(i, true);
        }
    }

    /* renamed from: com.sonyericsson.music.library.Page$4  reason: invalid class name */
    /* loaded from: classes.dex */
    enum AnonymousClass4 extends Page {
        private AnonymousClass4(String str, int i, int i2, int i3, String str2, int i4) {
            super(str, i, i2, i3, str2, i4);
        }

        @Override // com.sonyericsson.music.library.Page
        LibraryBaseFragment getLibraryBaseFragment(int i) {
            return TracksFragment.newInstance(i);
        }
    }

    /* renamed from: com.sonyericsson.music.library.Page$5  reason: invalid class name */
    /* loaded from: classes.dex */
    enum AnonymousClass5 extends Page {
        private AnonymousClass5(String str, int i, int i2, int i3, String str2, int i4) {
            super(str, i, i2, i3, str2, i4);
        }

        @Override // com.sonyericsson.music.library.Page
        LibraryBaseFragment getLibraryBaseFragment(int i) {
            return GenresFragment.newInstance(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CustomizedPageContainer {
        final boolean mIsEnabled;
        final String mPageName;

        CustomizedPageContainer(String str, boolean z) {
            this.mPageName = str;
            this.mIsEnabled = z;
        }
    }

    /* loaded from: classes.dex */
    public static class PageContainer {
        public boolean mIsEnabled;
        public final Page mPage;

        PageContainer(Page page, boolean z) {
            this.mPage = page;
            this.mIsEnabled = z;
        }
    }

    private static /* synthetic */ Page[] $values() {
        return new Page[]{PLAYLISTS, ARTISTS, ALBUMS, SONGS, GENRES};
    }

    private Page(String str, int i, int i2, int i3, String str2, int i4) {
        this.mTitle = i2;
        this.mIcon = i3;
        this.mTag = str2;
        this.mPageTitleResId = i4;
        this.mPageRef = new WeakReference<>(null);
    }

    public static void clearCustomizedMyLibraryPages(Context context) {
        ActivityProcessPreferenceUtils.clearCustomizedMyLibraryPages(context);
    }

    public static void customizePagesOrder(Context context, List<PageContainer> list) {
        ActivityProcessPreferenceUtils.setCustomizedMyLibraryPages(context, new Gson().toJson(getCustomizedPageContainers(list), CustomizedPageContainer[].class));
    }

    private static CustomizedPageContainer[] getCustomizedPageContainers(List<PageContainer> list) {
        int size = list.size();
        CustomizedPageContainer[] customizedPageContainerArr = new CustomizedPageContainer[size];
        for (int i = 0; i < size; i++) {
            PageContainer pageContainer = list.get(i);
            customizedPageContainerArr[i] = new CustomizedPageContainer(pageContainer.mPage.name(), pageContainer.mIsEnabled);
        }
        return customizedPageContainerArr;
    }

    public static int getCustomizedPagePosition(Context context, String str) {
        int i = 0;
        for (PageContainer pageContainer : getPageContainers(context)) {
            if (pageContainer.mPage.getTag().equals(str)) {
                return i;
            }
            i++;
        }
        return Integer.MIN_VALUE;
    }

    private static List<PageContainer> getCustomizedPagesOrder(Context context) {
        String customizedMyLibraryPages = ActivityProcessPreferenceUtils.getCustomizedMyLibraryPages(context);
        if (TextUtils.isEmpty(customizedMyLibraryPages)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(values()));
        ArrayList arrayList2 = new ArrayList();
        CustomizedPageContainer[] customizedPageContainerArr = (CustomizedPageContainer[]) new Gson().fromJson(customizedMyLibraryPages, CustomizedPageContainer[].class);
        int size = arrayList.size();
        if (customizedPageContainerArr != null && size == customizedPageContainerArr.length) {
            for (CustomizedPageContainer customizedPageContainer : customizedPageContainerArr) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Page page = (Page) it.next();
                        if (page.name().equals(customizedPageContainer.mPageName)) {
                            arrayList2.add(new PageContainer(page, customizedPageContainer.mIsEnabled));
                            size--;
                            break;
                        }
                    }
                }
            }
        }
        if (size > 0) {
            clearCustomizedMyLibraryPages(context);
            arrayList2.clear();
            return null;
        }
        return arrayList2;
    }

    public static List<PageContainer> getDefaultPageContainers() {
        ArrayList arrayList = new ArrayList();
        for (Page page : values()) {
            arrayList.add(new PageContainer(page, true));
        }
        return arrayList;
    }

    public static Page[] getEnabledPages(Context context) {
        List<PageContainer> customizedPagesOrder = getCustomizedPagesOrder(context);
        if (customizedPagesOrder != null) {
            ArrayList arrayList = new ArrayList();
            for (PageContainer pageContainer : customizedPagesOrder) {
                if (pageContainer.mIsEnabled) {
                    arrayList.add(pageContainer.mPage);
                }
            }
            if (arrayList.size() != 0) {
                return (Page[]) arrayList.toArray(new Page[arrayList.size()]);
            }
            throw new IllegalArgumentException("Customized pages size is 0, should not be possible");
        }
        return values();
    }

    public static List<PageContainer> getPageContainers(Context context) {
        List<PageContainer> customizedPagesOrder = getCustomizedPagesOrder(context);
        return customizedPagesOrder == null ? getDefaultPageContainers() : customizedPagesOrder;
    }

    public static Page valueOf(String str) {
        return (Page) Enum.valueOf(Page.class, str);
    }

    public static Page[] values() {
        return (Page[]) $VALUES.clone();
    }

    public int getDrawableResId() {
        return this.mIcon;
    }

    public Fragment getFragment() {
        return this.mPageRef.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract LibraryBaseFragment getLibraryBaseFragment(int i);

    public int getPageTitleResId() {
        return this.mPageTitleResId;
    }

    public String getTag() {
        return this.mTag;
    }

    public int getTitleResId() {
        return this.mTitle;
    }

    public void setFragment(Fragment fragment) {
        this.mPageRef = new WeakReference<>(fragment);
    }
}
