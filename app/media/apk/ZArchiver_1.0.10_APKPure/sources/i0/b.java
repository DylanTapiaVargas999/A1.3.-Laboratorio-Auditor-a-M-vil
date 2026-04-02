package i0;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import android.system.StructStatVfs;
import c0.i;
import g0.e;
import g0.h;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b extends a {
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f1  */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(g0.h r30, c0.b r31, int r32) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.b.b(g0.h, c0.b, int):boolean");
    }

    @Override // g0.b
    public final i c(i iVar) {
        i iVar2 = new i(iVar.size());
        Iterator<c0.d> it = iVar.iterator();
        while (it.hasNext()) {
            c0.f fVar = (c0.f) it.next();
            try {
                if (Os.access(fVar.f320k.f923c + '/' + fVar.f307a, OsConstants.F_OK)) {
                    iVar2.i(fVar);
                }
            } catch (ErrnoException unused) {
            }
        }
        return iVar2;
    }

    @Override // i0.a, g0.b
    public final e.b e(h hVar, u0.d dVar) {
        e.b e2 = super.e(hVar, dVar);
        if (e2 != null && hVar != null) {
            try {
                StructStat stat = Os.stat(hVar.f923c);
                if (stat != null) {
                    int i2 = stat.st_mode;
                    int i3 = 1;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < 3) {
                        i5 += (i2 % 8) * i3;
                        i4++;
                        i3 *= 10;
                        i2 /= 8;
                    }
                    e2.f911i = i5;
                }
            } catch (Exception unused) {
            }
        }
        return e2;
    }

    @Override // g0.b
    public final e.a h(h hVar) {
        if (hVar.j() && !hVar.l()) {
            try {
                StructStatVfs statvfs = Os.statvfs(hVar.r());
                long j2 = statvfs.f_bavail;
                long j3 = statvfs.f_bsize;
                return new e.a("Local", j2 * j3, statvfs.f_blocks * j3);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
