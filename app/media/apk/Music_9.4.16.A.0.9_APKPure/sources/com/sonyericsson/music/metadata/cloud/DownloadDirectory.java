package com.sonyericsson.music.metadata.cloud;

import android.os.Environment;
import android.text.TextUtils;
import com.sonyericsson.music.common.FolderUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
class DownloadDirectory {
    private static final String DOWNLOAD_DIRECTORY = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) + "/Download/Google Drive/";

    static {
        createDownloadDirectoryIfNeeded();
    }

    DownloadDirectory() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File create(String str) {
        return new File(DOWNLOAD_DIRECTORY, str);
    }

    private static void createDownloadDirectoryIfNeeded() {
        String str = DOWNLOAD_DIRECTORY;
        File file = new File(str.substring(0, str.lastIndexOf(FolderUtils.SLASH)));
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File getNextAvailable(String str) {
        String substring;
        String join;
        String[] list = new File(DOWNLOAD_DIRECTORY).list();
        List asList = list != null ? Arrays.asList(list) : new ArrayList(0);
        int lastIndexOf = str.lastIndexOf(".");
        int i = 1;
        if (lastIndexOf == -1) {
            substring = null;
        } else {
            String substring2 = str.substring(0, lastIndexOf);
            substring = str.substring(lastIndexOf + 1);
            str = substring2;
        }
        do {
            if (TextUtils.isEmpty(substring)) {
                join = str + i;
            } else {
                join = TextUtils.join(".", new String[]{str + i, substring});
            }
            i++;
        } while (asList.contains(join));
        return create(join);
    }
}
