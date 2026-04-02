package com.sonyericsson.music.navigationdrawer;

import android.content.Context;
import android.view.View;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment;
import com.sonyericsson.music.navigationdrawer.NavigationMenuItem;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class NavigationMenuTopItem extends NavigationMenuItem {
    static int dividerId;
    private final String mStableId;

    /* loaded from: classes.dex */
    static class MenuTopItemVH extends NavigationMenuItem.MenuItemVH {
        static final int LAYOUT = R.layout.navigation_drawer_top_item;

        /* JADX INFO: Access modifiers changed from: package-private */
        public MenuTopItemVH(View view) {
            super(view);
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + UIUtils.getStatusBarHeight(), view.getPaddingRight(), view.getPaddingBottom());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.sonyericsson.music.navigationdrawer.NavigationMenuItem.MenuItemVH
        public void recycleView(Context context) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NavigationMenuTopItem() {
        super(2, "MenuTopItem");
        StringBuilder sb = new StringBuilder();
        sb.append(getMenuItemTag());
        int i = dividerId;
        dividerId = i + 1;
        sb.append(i);
        this.mStableId = sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.navigationdrawer.NavigationMenuItem
    public long getStableId() {
        return this.mStableId.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.navigationdrawer.NavigationMenuItem
    public boolean menuItemAction(MusicActivity musicActivity, NavigationDrawerFragment.NavigationDrawerDelegate navigationDrawerDelegate) {
        return false;
    }
}
