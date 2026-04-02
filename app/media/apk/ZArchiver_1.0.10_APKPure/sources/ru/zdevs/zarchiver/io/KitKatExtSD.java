package ru.zdevs.zarchiver.io;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import g0.h;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public class KitKatExtSD {
    public static Uri a(File file) {
        if (file.exists() && file.isDirectory()) {
            return null;
        }
        try {
            ContentResolver a2 = ZApp.a();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            a2.delete(contentUri, "_data=?", new String[]{file.getAbsolutePath()});
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", file.getAbsolutePath());
            contentValues.put("_size", (Integer) 1);
            return a2.insert(contentUri, contentValues);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Uri b(String str) {
        Cursor query;
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return null;
        }
        try {
            query = ZApp.a().query(MediaStore.Files.getContentUri("external"), new String[]{"_id"}, "_data=?", new String[]{file.getAbsolutePath()}, "_id");
        } catch (Throwable unused) {
        }
        if (query == null) {
            return null;
        }
        if (query.getCount() == 1) {
            int columnIndex = query.getColumnIndex("_id");
            query.moveToFirst();
            Uri contentUri = MediaStore.Files.getContentUri("external", query.getLong(columnIndex));
            query.close();
            return contentUri;
        }
        query.close();
        return null;
    }

    public static Uri c(h hVar) {
        File file = hVar.toFile();
        if (file == null) {
            return null;
        }
        return Uri.fromFile(file);
    }

    public static int close(int i2) {
        return 0;
    }

    public static int errno() {
        return 13;
    }

    public static int mkdir(String str) {
        File file = new File(str);
        if (file.exists()) {
            return -1;
        }
        OutputStream outputStream = null;
        try {
            Uri a2 = a(new File(file.getAbsoluteFile() + "/.za_tmp.txt"));
            if (a2 != null) {
                outputStream = ZApp.a().openOutputStream(a2);
            }
        } catch (Exception unused) {
        }
        if (outputStream == null) {
            return -1;
        }
        try {
            outputStream.close();
            return 0;
        } catch (IOException unused2) {
            return 0;
        }
    }

    public static int mkdirs(String str, int i2) {
        return mkdir(str);
    }

    public static int open(String str, int i2) {
        Uri b2;
        try {
            if ((i2 & 65) != 0) {
                if ((i2 & 1026) != 0) {
                    b2 = b(str);
                } else {
                    b2 = null;
                }
                if (b2 == null) {
                    b2 = a(new File(str));
                }
            } else {
                b2 = b(str);
            }
            if (b2 == null) {
                return -2;
            }
            ParcelFileDescriptor openFileDescriptor = ZApp.a().openFileDescriptor(b2, ZAIO.d(i2));
            if (openFileDescriptor == null) {
                return -3;
            }
            return openFileDescriptor.detachFd();
        } catch (Exception unused) {
            return -4;
        }
    }

    public static int remove(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return 0;
        }
        file.getAbsolutePath();
        return -1;
    }

    public static int rename(String str, String str2) {
        return -1;
    }
}
