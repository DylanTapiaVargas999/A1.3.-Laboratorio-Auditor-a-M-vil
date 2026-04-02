package c;

import java.util.ArrayList;
/* loaded from: classes.dex */
public class g extends c {
    public final ArrayList<c> M = new ArrayList<>();

    @Override // c.c
    public void g() {
        this.M.clear();
        super.g();
    }

    @Override // c.c
    public final void h(b.c cVar) {
        super.h(cVar);
        ArrayList<c> arrayList = this.M;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.get(i2).h(cVar);
        }
    }

    @Override // c.c
    public final void m(int i2, int i3) {
        this.f274x = i2;
        this.f275y = i3;
        ArrayList<c> arrayList = this.M;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).m(this.f268r + this.f274x, this.f269s + this.f275y);
        }
    }

    @Override // c.c
    public final void q() {
        super.q();
        ArrayList<c> arrayList = this.M;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = arrayList.get(i2);
            cVar.m(this.f270t + this.f274x, this.f271u + this.f275y);
            if (!(cVar instanceof d)) {
                cVar.q();
            }
        }
    }

    public void s() {
        q();
        ArrayList<c> arrayList = this.M;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = arrayList.get(i2);
            if (cVar instanceof g) {
                ((g) cVar).s();
            }
        }
    }
}
