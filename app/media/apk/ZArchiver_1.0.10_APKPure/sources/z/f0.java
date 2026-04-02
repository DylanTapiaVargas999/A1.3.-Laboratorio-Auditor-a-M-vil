package z;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import ru.zdevs.zarchiver.R;
import v0.a;
/* loaded from: classes.dex */
public final class f0 extends v0.c {

    /* loaded from: classes.dex */
    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return !str.endsWith(".hash");
        }
    }

    public f0(Context context) {
        context.getString(R.string.MENU_COMPRESS_TO);
    }

    @Override // v0.c
    public final a.b f() {
        File[] listFiles;
        String str;
        CheckedInputStream checkedInputStream;
        String str2;
        byte[] bArr;
        File file = new File(m0.d.g());
        CheckedInputStream checkedInputStream2 = null;
        if (!file.exists() || (listFiles = file.listFiles(new a())) == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis() - 10800000;
        ArrayList arrayList = null;
        for (File file2 : listFiles) {
            if (isCancelled()) {
                return null;
            }
            File file3 = new File(file2.getAbsolutePath() + ".hash");
            if (!file3.exists()) {
                if (file2.lastModified() < currentTimeMillis) {
                    file2.getAbsolutePath();
                    file2.delete();
                }
            } else {
                try {
                    FileReader fileReader = new FileReader(file3);
                    LineNumberReader lineNumberReader = new LineNumberReader(fileReader);
                    str = lineNumberReader.readLine();
                    try {
                        lineNumberReader.close();
                        fileReader.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    str = null;
                }
                if (str != null) {
                    if (str.startsWith("S:")) {
                        str2 = "S:" + file2.length();
                    } else {
                        try {
                            checkedInputStream = new CheckedInputStream(new FileInputStream(file2.getAbsolutePath()), new CRC32());
                            try {
                                bArr = new byte[128];
                            } catch (Exception unused3) {
                            } catch (Throwable th) {
                                th = th;
                                checkedInputStream2 = checkedInputStream;
                                m0.d.d(checkedInputStream2);
                                throw th;
                            }
                        } catch (Exception unused4) {
                            checkedInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        while (checkedInputStream.read(bArr) >= 0) {
                            if (Thread.interrupted()) {
                                m0.d.d(checkedInputStream);
                                str2 = null;
                                break;
                            }
                        }
                        str2 = Long.toString(checkedInputStream.getChecksum().getValue());
                        m0.d.d(checkedInputStream);
                    }
                    if (!str.isEmpty() && str2 != null && !str.equals(str2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(1);
                        }
                        arrayList.add(file2);
                    } else if (file3.lastModified() < currentTimeMillis) {
                        file2.getAbsolutePath();
                        file3.delete();
                        file2.delete();
                    }
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new q(arrayList);
    }

    @Override // v0.c
    public final int j() {
        return 10;
    }
}
