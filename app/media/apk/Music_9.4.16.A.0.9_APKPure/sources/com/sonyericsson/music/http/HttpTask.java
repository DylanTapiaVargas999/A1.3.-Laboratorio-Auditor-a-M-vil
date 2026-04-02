package com.sonyericsson.music.http;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.RequestLine;
import org.apache.http.protocol.HttpRequestHandler;
/* loaded from: classes.dex */
public class HttpTask implements HttpRequestHandler {
    private final Context mContext;

    public HttpTask(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                inputStream.close();
                outputStream.close();
                return;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    private InputStream getAlbumArtInputStream(ContentResolver contentResolver, Uri uri, String str, boolean z) {
        if (HttpServer.URL_TYPE_ALBUM_ART.equals(str)) {
            if (!z) {
                try {
                    return contentResolver.openInputStream(uri);
                } catch (FileNotFoundException unused) {
                }
            }
            return this.mContext.getResources().openRawResource(R.raw.cast_default_art);
        }
        return null;
    }

    private Uri getLocalAlbumArtUrl(String str) {
        String str2;
        String str3;
        Cursor query = this.mContext.getContentResolver().query(Uri.parse(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI + FolderUtils.SLASH + str), new String[]{"album", "artist"}, null, null, null);
        String str4 = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("artist"));
                    str4 = query.getString(query.getColumnIndex("album"));
                    str2 = string;
                } else {
                    str2 = null;
                }
                query.close();
                String str5 = str4;
                str4 = str2;
                str3 = str5;
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        } else {
            str3 = null;
        }
        return AlbumArtUtils.getAlbumArtUri(str4, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendAsFixedLength(OutputStream outputStream, RequestLine requestLine, RangeFile rangeFile, ByteRange byteRange) throws IOException {
        long j;
        long j2;
        try {
            long fileLength = rangeFile.getFileLength();
            if (byteRange != null) {
                j2 = byteRange.getStart(fileLength);
                j = byteRange.getEnd(fileLength);
            } else {
                j = fileLength - 1;
                j2 = 0;
            }
            if (!requestLine.getMethod().equals("HEAD")) {
                byte[] bArr = new byte[8192];
                long j3 = (j - j2) + 1;
                int i = j3 < ((long) 8192) ? (int) j3 : 8192;
                loop0: while (true) {
                    int range = rangeFile.getRange(bArr, j2, i);
                    while (j2 < j && range != -1) {
                        outputStream.write(bArr, 0, range);
                        j2 += range;
                        long j4 = (j - j2) + 1;
                        if (j4 < i) {
                            i = (int) j4;
                        }
                        if (j2 < j) {
                            break;
                        }
                    }
                }
                outputStream.flush();
            }
            rangeFile.close();
        } catch (Throwable th) {
            rangeFile.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handle(org.apache.http.HttpRequest r23, org.apache.http.HttpResponse r24, org.apache.http.protocol.HttpContext r25) throws org.apache.http.HttpException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.http.HttpTask.handle(org.apache.http.HttpRequest, org.apache.http.HttpResponse, org.apache.http.protocol.HttpContext):void");
    }
}
