package b0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class k extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f195a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<a> f196b = new ArrayList<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f197a;

        /* renamed from: b  reason: collision with root package name */
        public final String f198b;

        public a(int i2, String str) {
            this.f197a = i2;
            this.f198b = str;
        }

        public final String toString() {
            int i2 = this.f197a;
            String str = this.f198b;
            if (i2 == -1) {
                return "\n" + str + '\n';
            }
            return "\t" + str.replace("\n", "\n\t") + '\n';
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f199a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f200b;
    }

    public k(ZArchiver zArchiver, d0.i[] iVarArr) {
        String str;
        String str2;
        this.f195a = (LayoutInflater) zArchiver.getSystemService("layout_inflater");
        for (d0.i iVar : iVarArr) {
            if (iVar != null) {
                this.f196b.add(new a(-1, b.d.y(iVar.f448a)));
                ArrayList<a> arrayList = this.f196b;
                StringBuilder sb = new StringBuilder();
                sb.append(zArchiver.getString(R.string.FINFO_ARCHIVE_TYPE));
                sb.append(" ");
                sb.append(iVar.f449b);
                sb.append("\n");
                sb.append(zArchiver.getString(R.string.FINFO_ARCHIVE_FILE_COUNT));
                sb.append(" ");
                sb.append(iVar.f451d);
                sb.append("\n");
                sb.append(zArchiver.getString(R.string.FINFO_ARCHIVE_SIZE));
                sb.append(" ");
                sb.append(u0.h.b(iVar.f452e, 2, null));
                if (b.d.K(iVar.f453f, 3)) {
                    StringBuilder sb2 = new StringBuilder("\n");
                    sb2.append(zArchiver.getString(R.string.FINFO_ARCHIVE_SOLID));
                    sb2.append(" ");
                    if (b.d.K(iVar.f453f, 1)) {
                        str2 = "+";
                    } else {
                        str2 = "-";
                    }
                    sb2.append(str2);
                    str = sb2.toString();
                } else {
                    str = "";
                }
                sb.append(str);
                arrayList.add(new a(0, sb.toString()));
            }
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f196b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f196b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar = this.f196b.get(i2);
        if (view == null) {
            view = this.f195a.inflate(R.layout.item_error, viewGroup, false);
            b bVar = new b();
            bVar.f199a = (TextView) view.findViewById(R.id.f2336n);
            bVar.f200b = (TextView) view.findViewById(R.id.text);
            view.setTag(bVar);
        }
        b bVar2 = (b) view.getTag();
        if (aVar.f197a == -1) {
            bVar2.f199a.setVisibility(8);
            bVar2.f200b.setTypeface(null, 1);
        } else {
            bVar2.f199a.setVisibility(8);
            bVar2.f200b.setTypeface(null, 0);
        }
        bVar2.f200b.setText(aVar.f198b);
        return view;
    }
}
