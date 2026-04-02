package com.sonyericsson.music.navigationdrawer;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.sonyericsson.music.library.StorePagerFragment;
import com.sonyericsson.music.library.store.StorePage;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MoraNavigationMenuItem extends NavigationMenuListItem {
    private final String mFragmentTitle;
    private ArrayList<StorePage> mStorePages;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MoraNavigationMenuItem(Context context, int i, int i2, ArrayList<StorePage> arrayList, int i3, String str) {
        super(context.getString(i), i2, StorePagerFragment.class, str);
        this.mStorePages = arrayList;
        this.mFragmentTitle = context.getString(i3);
    }

    @Override // com.sonyericsson.music.navigationdrawer.NavigationMenuListItem
    protected Fragment getDestinationFragment() {
        Class<? extends Fragment> cls = this.mDestinationFragmentClass;
        if (cls != null) {
            try {
                Constructor<? extends Fragment> constructor = cls.getConstructor(new Class[0]);
                constructor.setAccessible(true);
                Fragment newInstance = constructor.newInstance(new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putString("title", this.mFragmentTitle);
                bundle.putString(StorePagerFragment.FRAGMENT_TAG, getMenuItemTag());
                bundle.putParcelableArrayList(StorePagerFragment.KEY_STORE_PAGES, this.mStorePages);
                newInstance.setArguments(bundle);
                return newInstance;
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        return null;
    }
}
