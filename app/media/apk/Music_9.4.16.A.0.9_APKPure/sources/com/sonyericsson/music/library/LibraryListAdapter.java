package com.sonyericsson.music.library;

import android.content.Context;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CursorAdapter;
import android.widget.ListAdapter;
import android.widget.SectionIndexer;
import com.sonyericsson.music.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class LibraryListAdapter extends BaseAdapter implements SectionIndexer {
    private final ListAdapter mAdapter;
    private List<Footer> mFooters;
    private LinkedList<Header> mHeaders;
    private View mLoadingView;
    private int mCountLimit = -1;
    private boolean mLoading = false;

    /* loaded from: classes.dex */
    public interface CursorOwner {
        Cursor getCursor();

        void swapCursor(Cursor cursor);
    }

    /* loaded from: classes.dex */
    public static class Footer extends SpecialItem {
        public Footer(View view) {
            super(view);
        }

        public Footer(View view, boolean z) {
            super(view, z);
        }

        @Override // com.sonyericsson.music.library.LibraryListAdapter.SpecialItem
        public boolean equals(Object obj) {
            if (obj instanceof Footer) {
                return super.equals(obj);
            }
            return false;
        }

        @Override // com.sonyericsson.music.library.LibraryListAdapter.SpecialItem
        public /* bridge */ /* synthetic */ int hashCode() {
            return super.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static class Header extends SpecialItem {
        public static final Comparator<Header> TYPE_COMPARATOR = new TypeComparator();
        public static final int TYPE_DEFAULT = 0;
        public static final int TYPE_IMPORTANT = -2;
        public static final int TYPE_NO_CONTENT = -1;
        public static final int TYPE_PADDING = -3;
        final int mType;

        /* loaded from: classes.dex */
        static class TypeComparator implements Comparator<Header> {
            TypeComparator() {
            }

            @Override // java.util.Comparator
            public int compare(Header header, Header header2) {
                return header.mType - header2.mType;
            }
        }

        public Header(View view) {
            this(view, true);
        }

        public Header(View view, boolean z) {
            this(view, z, 0);
        }

        public Header(View view, boolean z, int i) {
            super(view, z);
            this.mType = i;
        }

        @Override // com.sonyericsson.music.library.LibraryListAdapter.SpecialItem
        public boolean equals(Object obj) {
            if (obj instanceof Header) {
                return super.equals(obj);
            }
            return false;
        }

        @Override // com.sonyericsson.music.library.LibraryListAdapter.SpecialItem
        public /* bridge */ /* synthetic */ int hashCode() {
            return super.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SpecialItem {
        final boolean mSelectable;
        final View mView;

        SpecialItem(View view) {
            this.mView = view;
            this.mSelectable = true;
        }

        SpecialItem(View view, boolean z) {
            this.mView = view;
            this.mSelectable = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SpecialItem) && ((SpecialItem) obj).mView == this.mView;
        }

        public int hashCode() {
            return this.mView.hashCode();
        }
    }

    public LibraryListAdapter(ListAdapter listAdapter) {
        if (listAdapter == null) {
            throw new IllegalArgumentException("Null adapter not allowed");
        }
        if (!(listAdapter instanceof CursorAdapter) && !(listAdapter instanceof CursorOwner)) {
            throw new IllegalArgumentException("Adapter must support swapCursor " + listAdapter);
        }
        this.mAdapter = listAdapter;
        this.mHeaders = new LinkedList<>();
        this.mFooters = new ArrayList();
        listAdapter.registerDataSetObserver(new DataSetObserver() { // from class: com.sonyericsson.music.library.LibraryListAdapter.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                LibraryListAdapter.this.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                LibraryListAdapter.this.notifyDataSetInvalidated();
            }
        });
    }

    private int getInnerCount() {
        int i = this.mCountLimit;
        return i < 0 ? this.mAdapter.getCount() : i;
    }

    private int getLoadingCount() {
        return this.mLoading ? 1 : 0;
    }

    private View getLoadingView(Context context) {
        return View.inflate(context, R.layout.listitem_progress_large, null);
    }

    boolean addFooter(Footer footer) {
        if (this.mFooters.indexOf(footer) == -1) {
            this.mFooters.add(footer);
            return true;
        }
        return false;
    }

    public boolean addHeader(Header header) {
        if (this.mHeaders.indexOf(header) == -1) {
            this.mHeaders.add(header);
            Collections.sort(this.mHeaders, Header.TYPE_COMPARATOR);
            return true;
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    public int getColumnCount() {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter instanceof AlbumsAdapter) {
            return ((AlbumsAdapter) listAdapter).getColumnCount();
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return getHeaderCount() + getLoadingCount() + getFooterCount() + getInnerCount();
    }

    public Cursor getCursor() {
        ListAdapter listAdapter = this.mAdapter;
        return listAdapter instanceof CursorAdapter ? ((CursorAdapter) listAdapter).getCursor() : ((CursorOwner) listAdapter).getCursor();
    }

    public int getFooterCount() {
        return this.mFooters.size();
    }

    public int getHeaderCount() {
        return this.mHeaders.size();
    }

    public Header getHeaderView(int i) {
        return this.mHeaders.get(i);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2;
        int headerCount = getHeaderCount();
        if (i >= headerCount && (i2 = i - headerCount) < getInnerCount()) {
            return this.mAdapter.getItem(i2);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        int headerCount = getHeaderCount();
        if (i >= headerCount) {
            int i2 = i - headerCount;
            if (i2 < getInnerCount()) {
                return this.mAdapter.getItemId(i2);
            }
            return -1L;
        }
        return i + 4611686018427387904L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        int i2;
        int headerCount = getHeaderCount();
        if (i < headerCount || (i2 = i - headerCount) >= getInnerCount()) {
            return -2;
        }
        return this.mAdapter.getItemViewType(i2);
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter instanceof LabelCursorAdapter) {
            int positionForSection = ((LabelCursorAdapter) listAdapter).getPositionForSection(i);
            int headerCount = getHeaderCount();
            return positionForSection < headerCount ? headerCount : positionForSection;
        } else if (listAdapter instanceof RearrangeAdapter) {
            int positionForSection2 = ((RearrangeAdapter) listAdapter).getPositionForSection(i);
            int headerCount2 = getHeaderCount();
            return positionForSection2 < headerCount2 ? headerCount2 : positionForSection2;
        } else {
            return 0;
        }
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter instanceof LabelCursorAdapter) {
            return ((LabelCursorAdapter) listAdapter).getSectionForPosition(i);
        }
        if (listAdapter instanceof RearrangeAdapter) {
            return ((RearrangeAdapter) listAdapter).getSectionForPosition(i);
        }
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter instanceof LabelCursorAdapter) {
            return ((LabelCursorAdapter) listAdapter).getSections();
        }
        if (listAdapter instanceof RearrangeAdapter) {
            return ((RearrangeAdapter) listAdapter).getSections();
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        int headerCount = getHeaderCount();
        if (i < headerCount) {
            return this.mHeaders.get(i).mView;
        }
        int innerCount = getInnerCount();
        int i2 = i - headerCount;
        if (i2 < innerCount) {
            return this.mAdapter.getView(i2, view, viewGroup);
        }
        int i3 = i2 - innerCount;
        if (i3 < getLoadingCount()) {
            return this.mLoadingView;
        }
        int footerCount = getFooterCount();
        int loadingCount = i3 - getLoadingCount();
        return loadingCount < footerCount ? this.mFooters.get(loadingCount).mView : view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.mAdapter.getViewTypeCount();
    }

    public ListAdapter getWrappedAdapter() {
        return this.mAdapter;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.mAdapter.hasStableIds();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        int headerCount = getHeaderCount();
        if (i < headerCount) {
            return this.mHeaders.get(i).mSelectable;
        }
        int innerCount = getInnerCount();
        int i2 = i - headerCount;
        if (i2 < innerCount) {
            return this.mAdapter.isEnabled(i2);
        }
        int i3 = i2 - innerCount;
        if (i3 < getLoadingCount()) {
            return false;
        }
        int footerCount = getFooterCount();
        int loadingCount = i3 - getLoadingCount();
        if (loadingCount < footerCount) {
            return this.mFooters.get(loadingCount).mSelectable;
        }
        return true;
    }

    public void removeAllHeaders(int i) {
        Iterator<Header> it = this.mHeaders.iterator();
        while (it.hasNext()) {
            if (it.next().mType == i) {
                it.remove();
            }
        }
    }

    boolean removeFooter(Footer footer) {
        return this.mFooters.remove(footer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean removeHeader(Header header) {
        return this.mHeaders.remove(header);
    }

    public void setLoading(Context context, boolean z) {
        if (this.mLoading != z) {
            this.mLoading = z;
            this.mLoadingView = z ? getLoadingView(context) : null;
            notifyDataSetChanged();
        }
    }

    public void swapCursor(Cursor cursor) {
        this.mCountLimit = -1;
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter instanceof CursorAdapter) {
            ((CursorAdapter) listAdapter).swapCursor(cursor);
        } else {
            ((CursorOwner) listAdapter).swapCursor(cursor);
        }
    }
}
