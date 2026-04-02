package b0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f170a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f171b = new ArrayList();

    public f(Context context) {
        this.f170a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f171b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return (h) this.f171b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        ImageView imageView;
        h hVar = (h) this.f171b.get(i2);
        if (view == null) {
            view = this.f170a.inflate(R.layout.item_icon, viewGroup, false);
            imageView = (ImageView) view.findViewById(R.id.icon);
            view.setTag(imageView);
        } else {
            imageView = (ImageView) view.getTag();
        }
        imageView.setImageDrawable(hVar.f176b);
        return view;
    }
}
