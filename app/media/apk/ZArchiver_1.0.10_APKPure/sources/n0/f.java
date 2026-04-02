package n0;

import java.io.DataInputStream;
/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: k  reason: collision with root package name */
    public static boolean f1112k;

    /* renamed from: l  reason: collision with root package name */
    public static byte f1113l;

    public f() {
        try {
            e(new ProcessBuilder(new String[0]).command("su").start());
            if (f1112k) {
                return;
            }
            String o2 = o();
            if (o2 != null && !o2.isEmpty() && this.f1098h == 0) {
                f1112k = true;
            } else {
                this.f1094d = null;
                this.f1095e = null;
                this.f1096f = null;
                this.f1100j = 1;
            }
        } catch (Exception unused) {
        }
    }

    @Override // n0.a
    public final int d() {
        return 1;
    }

    public final String o() {
        String str;
        int read;
        this.f1099i = false;
        this.f1098h = -1;
        try {
            StringBuilder sb = new StringBuilder();
            this.f1095e.write("id ; echo -e \"\\n#@#[$?]#@#\\n\" \r\n".getBytes("UTF-8"));
            this.f1095e.flush();
            int i2 = 60000;
            boolean z2 = false;
            while (!this.f1099i) {
                j(10L);
                if (this.f1096f.available() >= 6) {
                    DataInputStream dataInputStream = this.f1096f;
                    byte[] bArr = new byte[1024];
                    int i3 = 0;
                    while (dataInputStream.available() > 0 && (read = dataInputStream.read()) != -1) {
                        if (read != 13) {
                            bArr[i3] = (byte) read;
                            i3++;
                        }
                    }
                    if (i3 == 0) {
                        str = null;
                    } else {
                        str = new String(bArr, 0, i3, "UTF-8");
                    }
                    if (str != null) {
                        sb.append(str);
                        if (!z2 && sb.indexOf("uid") != -1) {
                            z2 = true;
                        }
                        int indexOf = sb.indexOf("#@#[");
                        int indexOf2 = sb.indexOf("]#@#");
                        if (indexOf != -1 && indexOf2 != -1) {
                            this.f1099i = true;
                            try {
                                this.f1098h = Integer.parseInt(sb.substring(indexOf + 4, indexOf2));
                            } catch (Exception unused) {
                                this.f1098h = -1;
                            }
                        }
                    }
                }
                if (!z2 && i2 - 1 <= 0) {
                    break;
                } else if (h()) {
                    this.f1099i = true;
                    return null;
                }
            }
            if (!z2) {
                return null;
            }
            return sb.toString();
        } catch (Exception unused2) {
            this.f1099i = true;
            return null;
        }
    }
}
