package com.sonyericsson.music.library.store;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ToolbarControl;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.store.StoreAdapter;
import com.sonyericsson.music.library.store.StorePageContent;
import com.sonyericsson.music.ui.GridItemSpacingDecoration;
import com.sonyericsson.music.ui.LibraryDividerItemDecoration;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
/* loaded from: classes.dex */
public class StoreFragment extends BaseFragment implements StoreAdapter.StoreItemListener {
    private static final int DELAY_PROGRESS_BAR = 300;
    private static final String KEY_CONTEXT_GROUP_ID = "context_group_id";
    private static final String KEY_SCROLL_POSITION = "scroll_position";
    private static final String KEY_SHOW_RANK = "show_rank";
    private static final String KEY_STORE_PAGE_CONTENT = "store_page_content";
    private static final String KEY_STORE_PAGE_POSITION = "store_page_position";
    private static final String MORA_HTTP_CACHE_SUB_FOLDER = "mora_http";
    private int mCurrentScrollPosition;
    StorePageContent mCurrentStorePageContent;
    private TextView mErrorText;
    private AsyncTask<String, Void, StoreResponse> mGetStoreResponseTask;
    private RecyclerView.ItemDecoration mItemDecoration;
    private ProgressBar mProgressBar;
    RecyclerView mRecyclerView;
    private MenuItem mRefreshMenuItem;
    private StoreOnScrollListener mScrollListener;
    StoreAdapter mStoreAdapter;
    private Handler mTimerHandler = new Handler();
    private int mCurrentStorePagePosition = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.library.store.StoreFragment$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$library$store$StorePageContent$ContentType;

        static {
            int[] iArr = new int[StorePageContent.ContentType.values().length];
            $SwitchMap$com$sonyericsson$music$library$store$StorePageContent$ContentType = iArr;
            try {
                iArr[StorePageContent.ContentType.ALBUMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$library$store$StorePageContent$ContentType[StorePageContent.ContentType.TRACKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class GetStoreResponseTask extends AsyncTask<String, Void, StoreResponse> {
        private static final int CACHE_SIZE = 5242880;
        private static final int CACHE_TIME_EXPIRE = 10;
        private static OkHttpClient sOkHttpClient;
        private final File mCacheDirectory;
        private final boolean mForceNoCache;
        private WeakReference<StoreFragment> mFragRef;

        GetStoreResponseTask(StoreFragment storeFragment, File file, boolean z) {
            this.mFragRef = new WeakReference<>(storeFragment);
            this.mCacheDirectory = file;
            this.mForceNoCache = z;
        }

        private static synchronized OkHttpClient getOkHttpClient(File file) {
            OkHttpClient okHttpClient;
            synchronized (GetStoreResponseTask.class) {
                try {
                    if (sOkHttpClient == null) {
                        OkHttpClient.Builder builder = new OkHttpClient.Builder();
                        builder.cache(new Cache(file, 5242880L));
                        sOkHttpClient = builder.build();
                    }
                    okHttpClient = sOkHttpClient;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return okHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Not initialized variable reg: 2, insn: 0x0078: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x0078 */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.sonyericsson.music.library.store.StoreResponse doInBackground(java.lang.String... r8) {
            /*
                r7 = this;
                java.lang.Class<com.sonyericsson.music.library.store.StoreFragment> r0 = com.sonyericsson.music.library.store.StoreFragment.class
                r1 = 0
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r3 = 0
                r8 = r8[r3]     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r2.<init>(r8)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                java.io.File r8 = r7.mCacheDirectory     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.OkHttpClient r8 = getOkHttpClient(r8)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                com.google.gson.Gson r3 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r3.<init>()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                boolean r4 = r7.mForceNoCache     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                if (r4 == 0) goto L36
                okhttp3.CacheControl$Builder r4 = new okhttp3.CacheControl$Builder     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r4.<init>()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.CacheControl$Builder r4 = r4.noCache()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
            L23:
                okhttp3.CacheControl r4 = r4.build()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                goto L44
            L28:
                r8 = move-exception
                goto Lae
            L2b:
                r8 = move-exception
                r2 = r1
                goto L8d
            L2e:
                r8 = move-exception
                r2 = r1
                goto L98
            L32:
                r8 = move-exception
                r2 = r1
                goto La3
            L36:
                okhttp3.CacheControl$Builder r4 = new okhttp3.CacheControl$Builder     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r4.<init>()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MINUTES     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r6 = 10
                okhttp3.CacheControl$Builder r4 = r4.maxAge(r6, r5)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                goto L23
            L44:
                okhttp3.Request$Builder r5 = new okhttp3.Request$Builder     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                r5.<init>()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.Request$Builder r2 = r5.url(r2)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.Request$Builder r2 = r2.cacheControl(r4)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.Request r2 = r2.build()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.Call r8 = r8.newCall(r2)     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.Response r8 = r8.execute()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                okhttp3.ResponseBody r2 = r8.body()     // Catch: java.lang.Throwable -> L28 com.google.gson.JsonSyntaxException -> L2b com.google.gson.JsonIOException -> L2e java.io.IOException -> L32
                boolean r8 = r8.isSuccessful()     // Catch: java.lang.Throwable -> L77 com.google.gson.JsonSyntaxException -> L7a com.google.gson.JsonIOException -> L7c java.io.IOException -> L7e
                if (r8 == 0) goto L80
                if (r2 == 0) goto L80
                java.io.Reader r8 = r2.charStream()     // Catch: java.lang.Throwable -> L77 com.google.gson.JsonSyntaxException -> L7a com.google.gson.JsonIOException -> L7c java.io.IOException -> L7e
                java.lang.Class<com.sonyericsson.music.library.store.MoraResponse> r4 = com.sonyericsson.music.library.store.MoraResponse.class
                java.lang.Object r8 = r3.fromJson(r8, r4)     // Catch: java.lang.Throwable -> L77 com.google.gson.JsonSyntaxException -> L7a com.google.gson.JsonIOException -> L7c java.io.IOException -> L7e
                com.sonyericsson.music.library.store.StoreResponse r8 = (com.sonyericsson.music.library.store.StoreResponse) r8     // Catch: java.lang.Throwable -> L77 com.google.gson.JsonSyntaxException -> L7a com.google.gson.JsonIOException -> L7c java.io.IOException -> L7e
                r1 = r8
                goto L80
            L77:
                r8 = move-exception
                r1 = r2
                goto Lae
            L7a:
                r8 = move-exception
                goto L8d
            L7c:
                r8 = move-exception
                goto L98
            L7e:
                r8 = move-exception
                goto La3
            L80:
                if (r2 == 0) goto Lad
                r2.close()     // Catch: java.lang.Exception -> L86
                goto Lad
            L86:
                r8 = move-exception
                com.sonyericsson.music.common.Debug r2 = com.sonyericsson.music.common.Debug.DEBUG
                r2.logE(r0, r8)
                goto Lad
            L8d:
                com.sonyericsson.music.common.Debug r3 = com.sonyericsson.music.common.Debug.DEBUG     // Catch: java.lang.Throwable -> L77
                r3.logE(r0, r8)     // Catch: java.lang.Throwable -> L77
                if (r2 == 0) goto Lad
                r2.close()     // Catch: java.lang.Exception -> L86
                goto Lad
            L98:
                com.sonyericsson.music.common.Debug r3 = com.sonyericsson.music.common.Debug.DEBUG     // Catch: java.lang.Throwable -> L77
                r3.logE(r0, r8)     // Catch: java.lang.Throwable -> L77
                if (r2 == 0) goto Lad
                r2.close()     // Catch: java.lang.Exception -> L86
                goto Lad
            La3:
                com.sonyericsson.music.common.Debug r3 = com.sonyericsson.music.common.Debug.DEBUG     // Catch: java.lang.Throwable -> L77
                r3.logE(r0, r8)     // Catch: java.lang.Throwable -> L77
                if (r2 == 0) goto Lad
                r2.close()     // Catch: java.lang.Exception -> L86
            Lad:
                return r1
            Lae:
                if (r1 == 0) goto Lba
                r1.close()     // Catch: java.lang.Exception -> Lb4
                goto Lba
            Lb4:
                r1 = move-exception
                com.sonyericsson.music.common.Debug r2 = com.sonyericsson.music.common.Debug.DEBUG
                r2.logE(r0, r1)
            Lba:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.store.StoreFragment.GetStoreResponseTask.doInBackground(java.lang.String[]):com.sonyericsson.music.library.store.StoreResponse");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(StoreResponse storeResponse) {
            StoreFragment storeFragment = this.mFragRef.get();
            if (storeFragment != null) {
                storeFragment.setStoreResponse(storeResponse, this.mForceNoCache);
            }
        }
    }

    /* loaded from: classes.dex */
    private class StoreOnScrollListener extends RecyclerView.OnScrollListener {
        private final View mPaddingView;
        private int mScrollState;

        StoreOnScrollListener(View view) {
            this.mPaddingView = view;
        }

        private boolean isToolbarMostlyVisible(ToolbarControl toolbarControl) {
            return ((int) toolbarControl.getToolbarWrapper().getTranslationY()) > (-toolbarControl.getToolbar().getHeight()) / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            ToolbarControl toolbarControl = StoreFragment.this.getToolbarControl();
            if (toolbarControl != null) {
                int i2 = this.mScrollState;
                if (i2 == 2 || (i2 == 1 && i == 0)) {
                    View view = this.mPaddingView;
                    toolbarControl.animateTo(((view == null || !view.isShown() || this.mPaddingView.getTop() + this.mPaddingView.getHeight() <= 0) && !isToolbarMostlyVisible(toolbarControl)) ? -1.0f : 0.0f);
                } else if (i2 == 0) {
                    toolbarControl.cancelAnimation();
                }
            }
            this.mScrollState = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            ToolbarControl toolbarControl = StoreFragment.this.getToolbarControl();
            if (toolbarControl != null) {
                View toolbarWrapper = toolbarControl.getToolbarWrapper();
                toolbarWrapper.setTranslationY(ToolbarControl.clamp(-toolbarControl.getToolbar().getHeight(), 0, ((int) toolbarWrapper.getTranslationY()) - i2));
            }
        }
    }

    public static StoreFragment newInstance(int i, ArrayList<StorePageContent> arrayList, boolean z) {
        StoreFragment storeFragment = new StoreFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(KEY_CONTEXT_GROUP_ID, i);
        bundle.putParcelableArrayList(KEY_STORE_PAGE_CONTENT, arrayList);
        bundle.putBoolean(KEY_SHOW_RANK, z);
        storeFragment.setArguments(bundle);
        return storeFragment;
    }

    private void refreshLayout(boolean z, boolean z2) {
        LinearLayoutManager linearLayoutManager = null;
        this.mTimerHandler.removeCallbacksAndMessages(null);
        int i = 8;
        this.mProgressBar.setVisibility(8);
        if (!z && z2) {
            MusicToast.show(getActivity(), R.string.music_general_server_error_text, 0);
        }
        TextView textView = this.mErrorText;
        if (!z && this.mStoreAdapter.getItemCount() <= 2) {
            i = 0;
        }
        textView.setVisibility(i);
        RecyclerView.ItemDecoration itemDecoration = this.mItemDecoration;
        if (itemDecoration != null) {
            this.mRecyclerView.removeItemDecoration(itemDecoration);
        }
        Context context = getContext();
        int i2 = AnonymousClass3.$SwitchMap$com$sonyericsson$music$library$store$StorePageContent$ContentType[this.mCurrentStorePageContent.getContentType().ordinal()];
        if (i2 == 1) {
            final int integer = getResources().getInteger(R.integer.store_grid_columns);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, integer);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.sonyericsson.music.library.store.StoreFragment.2
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i3) {
                    if (i3 > 1) {
                        return 1;
                    }
                    return integer;
                }
            });
            this.mItemDecoration = new GridItemSpacingDecoration(2, integer, getResources().getDimensionPixelSize(R.dimen.grid_item_spacing), UIUtils.isRTL(context));
            this.mRecyclerView.setBackgroundColor(ThemeColor.window(context));
            linearLayoutManager = gridLayoutManager;
        } else if (i2 == 2) {
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(context, 1, false);
            this.mItemDecoration = new LibraryDividerItemDecoration(context, 1);
            this.mRecyclerView.setBackgroundColor(0);
            linearLayoutManager = linearLayoutManager2;
        }
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
        this.mRecyclerView.addItemDecoration(this.mItemDecoration);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected int onApplyTopPadding(int i, int i2) {
        this.mStoreAdapter.applyTopPadding(i2 + i);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mProgressBar.getLayoutParams();
        layoutParams.topMargin = i;
        this.mProgressBar.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mErrorText.getLayoutParams();
        layoutParams2.topMargin = i;
        this.mErrorText.setLayoutParams(layoutParams2);
        return 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem findItem = menu.findItem(R.id.menu_option_refresh);
        this.mRefreshMenuItem = findItem;
        if (findItem != null) {
            findItem.setVisible(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z = getArguments().getBoolean(KEY_SHOW_RANK);
        setHasOptionsMenu(true);
        ArrayList parcelableArrayList = getArguments().getParcelableArrayList(KEY_STORE_PAGE_CONTENT);
        if (parcelableArrayList != null) {
            if (bundle != null) {
                this.mCurrentStorePagePosition = bundle.getInt(KEY_STORE_PAGE_POSITION);
                this.mCurrentScrollPosition = bundle.getInt(KEY_SCROLL_POSITION);
            }
            this.mCurrentStorePageContent = (StorePageContent) parcelableArrayList.get(this.mCurrentStorePagePosition);
            View inflate = layoutInflater.inflate(R.layout.store_fragment, viewGroup, false);
            this.mRecyclerView = (RecyclerView) inflate.findViewById(R.id.store_recycler_view);
            this.mErrorText = (TextView) inflate.findViewById(R.id.store_error_text);
            this.mRecyclerView.setHasFixedSize(true);
            StoreAdapter storeAdapter = new StoreAdapter(getContext(), this, parcelableArrayList, this.mCurrentStorePagePosition, z);
            this.mStoreAdapter = storeAdapter;
            StoreOnScrollListener storeOnScrollListener = new StoreOnScrollListener(storeAdapter.getTopPaddingView(this.mRecyclerView));
            this.mScrollListener = storeOnScrollListener;
            this.mRecyclerView.addOnScrollListener(storeOnScrollListener);
            this.mRecyclerView.setAdapter(this.mStoreAdapter);
            this.mProgressBar = (ProgressBar) inflate.findViewById(R.id.progress_spinner);
            requestStoreResponse(false);
            return inflate;
        }
        throw new IllegalArgumentException("Argument key=store_page_content can not return a null value.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AsyncTask<String, Void, StoreResponse> asyncTask = this.mGetStoreResponseTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mGetStoreResponseTask = null;
        }
        StoreAdapter storeAdapter = this.mStoreAdapter;
        if (storeAdapter != null) {
            storeAdapter.destroy();
            this.mStoreAdapter = null;
        }
        this.mTimerHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRecyclerView.removeOnScrollListener(this.mScrollListener);
        MenuItem menuItem = this.mRefreshMenuItem;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_option_refresh) {
            requestStoreResponse(true);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        bundle.putInt(KEY_STORE_PAGE_POSITION, this.mCurrentStorePagePosition);
        AsyncTask<String, Void, StoreResponse> asyncTask = this.mGetStoreResponseTask;
        if (asyncTask != null && asyncTask.getStatus() != AsyncTask.Status.RUNNING && this.mCurrentStorePageContent != null && (layoutManager = this.mRecyclerView.getLayoutManager()) != null) {
            int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$library$store$StorePageContent$ContentType[this.mCurrentStorePageContent.getContentType().ordinal()];
            if (i == 1) {
                linearLayoutManager = (GridLayoutManager) layoutManager;
            } else if (i == 2) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            }
            bundle.putInt(KEY_SCROLL_POSITION, linearLayoutManager.findFirstCompletelyVisibleItemPosition());
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.sonyericsson.music.library.store.StoreAdapter.StoreItemListener
    public void onStoreItemClicked(int i, StoreResponse storeResponse) {
        try {
            startActivity(storeResponse.getLaunchIntent(getContext(), i));
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // com.sonyericsson.music.library.store.StoreAdapter.StoreItemListener
    public void onStorePageContentChanged(int i, List<StorePageContent> list) {
        this.mCurrentStorePagePosition = i;
        this.mCurrentStorePageContent = list.get(i);
        requestStoreResponse(false);
    }

    void requestStoreResponse(boolean z) {
        this.mErrorText.setVisibility(8);
        this.mTimerHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.library.store.StoreFragment.1
            @Override // java.lang.Runnable
            public void run() {
                StoreFragment.this.mProgressBar.setVisibility(0);
            }
        }, 300L);
        AsyncTask<String, Void, StoreResponse> asyncTask = this.mGetStoreResponseTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        GetStoreResponseTask getStoreResponseTask = new GetStoreResponseTask(this, new File(getActivity().getCacheDir(), MORA_HTTP_CACHE_SUB_FOLDER), z);
        this.mGetStoreResponseTask = getStoreResponseTask;
        getStoreResponseTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.mCurrentStorePageContent.getUri());
    }

    void setStoreResponse(StoreResponse storeResponse, boolean z) {
        refreshLayout(storeResponse != null, z);
        if (storeResponse != null) {
            this.mStoreAdapter.swapStoreResponse(storeResponse, this.mCurrentStorePageContent.getContentType());
        }
        this.mRecyclerView.scrollToPosition(this.mCurrentScrollPosition);
        this.mCurrentScrollPosition = 0;
    }
}
