package com.sonyericsson.music.search;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.artdecoder.ArtDecoderListener;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.search.SearchConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public class SearchAdapter extends RecyclerView.Adapter {
    private static final int TYPE_LABEL = 0;
    private static final int TYPE_SEARCH_HISTORY = 1;
    private static final int TYPE_SEARCH_RESULT = 2;
    private final ArtDecoder mArtDecoder;
    private SearchResult mData;
    private BitmapDrawable mDefaultAlbumIcon;
    private BitmapDrawable mDefaultArtistIcon;
    private final int mImageSize;
    private OnClickListener mListener;
    private BitmapDrawable mPlaceHolderIcon;
    private final Resources mResources;
    private final SparseBooleanArray mCacheMissCache = new SparseBooleanArray();
    private final List<Object> mItems = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.search.SearchAdapter$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type;

        static {
            int[] iArr = new int[SearchConstants.Type.values().length];
            $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type = iArr;
            try {
                iArr[SearchConstants.Type.ARTIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LabelVH extends RecyclerView.ViewHolder implements View.OnClickListener {
        static final int LAYOUT = R.layout.listitem_label_with_button;
        final TextView mButton;
        private LabelItem mItem;
        final TextView mLabel;
        private OnClickListener mListener;

        public LabelVH(View view) {
            super(view);
            this.mLabel = (TextView) view.findViewById(R.id.label_string);
            TextView textView = (TextView) view.findViewById(R.id.label_button);
            this.mButton = textView;
            textView.setOnClickListener(this);
        }

        public void bindListener(OnClickListener onClickListener, LabelItem labelItem) {
            this.mListener = onClickListener;
            this.mItem = labelItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OnClickListener onClickListener = this.mListener;
            if (onClickListener != null) {
                onClickListener.onLabelItemClicked(this.mItem.getLabel());
            }
        }
    }

    /* loaded from: classes.dex */
    public interface OnClickListener {
        void onCreateSearchItemContextMenu(ContextMenu contextMenu, View view, SearchItem searchItem);

        void onLabelItemClicked(Label label);

        void onSearchItemClicked(View view, SearchItem searchItem);

        void onSearchItemContextClicked(View view, SearchItem searchItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SearchVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnCreateContextMenuListener {
        static final int LAYOUT = R.layout.listitem_search;
        final ImageView mContextIcon;
        final FrameLayout mContextMenuTouchArea;
        final ImageView mImgArt;
        private SearchItem mItem;
        private OnClickListener mListener;
        final TextView mTxtPrimary;
        final TextView mTxtSecondary;

        public SearchVH(View view, int i) {
            super(view);
            this.mTxtPrimary = (TextView) view.findViewById(R.id.text1);
            this.mTxtSecondary = (TextView) view.findViewById(R.id.text2);
            this.mImgArt = (ImageView) view.findViewById(R.id.image);
            this.mContextIcon = (ImageView) view.findViewById(R.id.context_menu_icon);
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.context_menu_touch_area);
            this.mContextMenuTouchArea = frameLayout;
            view.setOnClickListener(this);
            frameLayout.setOnClickListener(this);
            if (i == 2) {
                view.setOnCreateContextMenuListener(this);
            }
        }

        public void bindListener(OnClickListener onClickListener, SearchItem searchItem) {
            this.mListener = onClickListener;
            this.mItem = searchItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OnClickListener onClickListener = this.mListener;
            if (onClickListener != null) {
                if (view == this.itemView) {
                    onClickListener.onSearchItemClicked(view, this.mItem);
                } else {
                    onClickListener.onSearchItemContextClicked(view, this.mItem);
                }
            }
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            OnClickListener onClickListener = this.mListener;
            if (onClickListener != null) {
                onClickListener.onCreateSearchItemContextMenu(contextMenu, view, this.mItem);
            }
        }
    }

    public SearchAdapter(ArtDecoder artDecoder, Context context) {
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mArtDecoder = artDecoder;
        this.mDefaultAlbumIcon = (BitmapDrawable) resources.getDrawable(R.drawable.music_list_default_album);
        this.mDefaultArtistIcon = (BitmapDrawable) resources.getDrawable(R.drawable.music_list_default_artist);
        this.mPlaceHolderIcon = (BitmapDrawable) resources.getDrawable(R.drawable.list_icon_empty);
        this.mImageSize = resources.getDimensionPixelSize(R.dimen.listitem_image_size);
    }

    private void bindLabel(LabelVH labelVH, LabelItem labelItem) {
        labelVH.mLabel.setText(labelItem.getTitle());
        if (labelItem.isClickable()) {
            setText(labelVH.mButton, this.mResources.getString(R.string.button_show_all));
            labelVH.bindListener(this.mListener, labelItem);
            return;
        }
        setText(labelVH.mButton, GoogleAnalyticsConstants.EMPTY_LABEL);
        labelVH.bindListener(null, null);
    }

    private void bindSearchItem(SearchVH searchVH, SearchItem searchItem) {
        Drawable drawable;
        int i;
        String replaceUnknownArtistWithLocalizedString;
        String string;
        String string2;
        SearchConstants.Type type = searchItem.getType();
        Context context = searchVH.itemView.getContext();
        boolean hasHistoryData = this.mData.hasHistoryData();
        searchVH.bindListener(this.mListener, searchItem);
        if (hasHistoryData) {
            drawable = AppCompatResources.getDrawable(context, R.drawable.ic_close);
            i = R.string.clear_item_description_txt;
        } else {
            drawable = AppCompatResources.getDrawable(context, R.drawable.ic_more_vertical);
            i = R.string.context_menu_description_txt;
        }
        String string3 = context.getString(i);
        searchVH.mContextIcon.setImageDrawable(drawable);
        searchVH.mContextMenuTouchArea.setContentDescription(string3);
        String artistName = searchItem.getArtistName();
        int i2 = AnonymousClass1.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[type.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                replaceUnknownArtistWithLocalizedString = searchItem.getTrackName();
                string2 = hasHistoryData ? this.mResources.getString(R.string.music_song_type) : StringUtils.replaceUnknownArtistWithLocalizedString(context, artistName);
            } else {
                replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(context, searchItem.getAlbumName());
                string2 = hasHistoryData ? this.mResources.getString(R.string.music_album_type) : StringUtils.replaceUnknownArtistWithLocalizedString(context, artistName);
            }
            string = string2;
            setAlbumArt(searchVH.mImgArt, searchItem.getContentId(), searchItem.getArtUri(), replaceUnknownArtistWithLocalizedString);
        } else {
            replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(context, artistName);
            string = hasHistoryData ? this.mResources.getString(R.string.music_artist_type) : null;
            setArtistArt(searchVH.mImgArt, searchItem.getContentId(), searchItem.getArtUri(), replaceUnknownArtistWithLocalizedString);
        }
        setText(searchVH.mTxtPrimary, replaceUnknownArtistWithLocalizedString);
        setText(searchVH.mTxtSecondary, string);
    }

    private int generateIdentifier(String str, String str2) {
        return ((str.hashCode() + 31) * 31) + str2.hashCode();
    }

    private View inflate(ViewGroup viewGroup, int i) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
    }

    private void setAlbumArt(ImageView imageView, long j, Uri uri, String str) {
        BitmapDrawable bitmapDrawable;
        int generateIdentifier = generateIdentifier(String.valueOf(j), str);
        imageView.setTag(Integer.valueOf(generateIdentifier));
        if (uri == null || this.mArtDecoder == null || this.mCacheMissCache.get(generateIdentifier) || TextUtils.isEmpty(str)) {
            bitmapDrawable = this.mDefaultAlbumIcon;
        } else {
            ArtDecoder artDecoder = this.mArtDecoder;
            String uri2 = uri.toString();
            int hashCode = str.hashCode();
            int i = this.mImageSize;
            if (artDecoder.load(uri2, hashCode, i, i, str, new ArtDecoderListener(imageView, generateIdentifier, this.mDefaultAlbumIcon, this.mCacheMissCache, uri, str.hashCode(), imageView.getContext()))) {
                return;
            }
            bitmapDrawable = this.mPlaceHolderIcon;
        }
        imageView.setImageDrawable(bitmapDrawable);
    }

    private void setArtistArt(ImageView imageView, long j, Uri uri, String str) {
        BitmapDrawable bitmapDrawable;
        int generateIdentifier = generateIdentifier(String.valueOf(j), str);
        imageView.setTag(Integer.valueOf(generateIdentifier));
        if (uri == null || this.mArtDecoder == null || this.mCacheMissCache.get(generateIdentifier) || TextUtils.isEmpty(str)) {
            bitmapDrawable = this.mDefaultArtistIcon;
        } else {
            ArtDecoder artDecoder = this.mArtDecoder;
            String uri2 = uri.toString();
            int hashCode = str.hashCode();
            int i = this.mImageSize;
            if (artDecoder.load(uri2, hashCode, i, i, str, new ArtDecoderListener(imageView, generateIdentifier, this.mDefaultArtistIcon, this.mCacheMissCache, uri, str.hashCode(), imageView.getContext()))) {
                return;
            }
            bitmapDrawable = this.mPlaceHolderIcon;
        }
        imageView.setImageDrawable(bitmapDrawable);
    }

    private void setText(TextView textView, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        textView.setVisibility(isEmpty ? 4 : 0);
        if (isEmpty) {
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
        }
        textView.setText(str);
    }

    public SearchResult getData() {
        return this.mData;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        int hashCode = this.mItems.get(i).hashCode();
        return hashCode + (hashCode * 31) + (!this.mData.hasHistoryData());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.mItems.get(i) instanceof SearchItem) {
            return this.mData.hasHistoryData() ? 1 : 2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object obj = this.mItems.get(i);
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 0) {
            bindLabel((LabelVH) viewHolder, (LabelItem) obj);
        } else if (itemViewType == 1 || itemViewType == 2) {
            bindSearchItem((SearchVH) viewHolder, (SearchItem) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return new SearchVH(inflate(viewGroup, SearchVH.LAYOUT), i);
            }
            return null;
        }
        return new LabelVH(inflate(viewGroup, LabelVH.LAYOUT));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof SearchVH) {
            ((SearchVH) viewHolder).bindListener(null, null);
        } else if (viewHolder instanceof LabelVH) {
            ((LabelVH) viewHolder).bindListener(null, null);
        }
    }

    public void setListener(OnClickListener onClickListener) {
        this.mListener = onClickListener;
        notifyDataSetChanged();
    }

    public void swapData(SearchResult searchResult) {
        String string;
        Label label;
        this.mData = searchResult;
        this.mItems.clear();
        if (searchResult != null && searchResult.size() > 0) {
            if (searchResult.hasHistoryData()) {
                this.mItems.add(new LabelItem(Label.RECENT_SEARCHES, this.mResources.getString(R.string.search_recent_divider), false));
                this.mItems.addAll(searchResult.toList());
            } else {
                HashSet hashSet = new HashSet();
                for (SearchItem searchItem : searchResult.toList()) {
                    SearchConstants.Type type = searchItem.getType();
                    if (!hashSet.contains(type)) {
                        hashSet.add(type);
                        int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[type.ordinal()];
                        if (i == 1) {
                            string = this.mResources.getString(R.string.tile_artists);
                            label = Label.ARTIST;
                        } else if (i == 2) {
                            string = this.mResources.getString(R.string.tile_albums);
                            label = Label.ALBUM;
                        } else if (i == 3) {
                            string = this.mResources.getString(R.string.tile_tracks);
                            label = Label.TRACK;
                        }
                        this.mItems.add(new LabelItem(label, string, false));
                    }
                    this.mItems.add(searchItem);
                }
            }
        }
        notifyDataSetChanged();
    }
}
