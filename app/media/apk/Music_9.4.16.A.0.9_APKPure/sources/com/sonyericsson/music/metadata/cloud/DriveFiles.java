package com.sonyericsson.music.metadata.cloud;

import com.sonyericsson.music.metadata.GoogleDriveService;
import com.sonyericsson.music.metadata.cloud.GoogleDriveToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Response;
/* loaded from: classes.dex */
public class DriveFiles {
    private static final String FIELDS = "nextPageToken, files(id, name, mimeType, parents)";
    static final String FILES = "'me' in owners AND trashed = false AND (mimeType = 'audio/aac' OR mimeType = 'audio/aifc' OR mimeType = 'audio/alac' OR mimeType = 'audio/amr' OR mimeType = 'audio/dsd' OR mimeType = 'audio/flac' OR mimeType = 'audio/x-flac' OR mimeType = 'audio/mid' OR mimeType = 'audio/x-mid' OR mimeType = 'audio/midi' OR mimeType = 'audio/x-midi' OR mimeType = 'x-music/x-midi' OR mimeType = 'audio/m4a' OR mimeType = 'audio/x-m4a' OR mimeType = 'audio/mp3' OR mimeType = 'audio/x-mp3' OR mimeType = 'audio/mp4' OR mimeType = 'audio/mpeg' OR mimeType = 'audio/mpeg3' OR mimeType = 'audio/x-mpeg3' OR mimeType = 'audio/mpg' OR mimeType = 'audio/x-mpeg' OR mimeType = 'audio/x-mpg' OR mimeType = 'audio/ogg' OR mimeType = 'audio/wav' OR mimeType = 'audio/x-wav' OR mimeType = 'audio/x-ms-wma' OR mimeType = 'audio/x-aiff')";
    static final String FOLDERS = "'me' in owners AND trashed = false AND mimeType = 'application/vnd.google-apps.folder'";
    private static final String MIME_TYPE_AAC = "audio/aac";
    private static final String MIME_TYPE_AIFC = "audio/aifc";
    private static final String MIME_TYPE_ALAC = "audio/alac";
    private static final String MIME_TYPE_AMR = "audio/amr";
    private static final String MIME_TYPE_DSD = "audio/dsd";
    private static final String MIME_TYPE_FLAC = "audio/flac";
    public static final String MIME_TYPE_FOLDER = "application/vnd.google-apps.folder";
    private static final String MIME_TYPE_M4A = "audio/m4a";
    private static final String MIME_TYPE_MID = "audio/mid";
    private static final String MIME_TYPE_MIDI = "audio/midi";
    private static final String MIME_TYPE_MP3 = "audio/mp3";
    private static final String MIME_TYPE_MP4 = "audio/mp4";
    private static final String MIME_TYPE_MPEG = "audio/mpeg";
    private static final String MIME_TYPE_MPEG3 = "audio/mpeg3";
    private static final String MIME_TYPE_MPG = "audio/mpg";
    private static final String MIME_TYPE_OGG = "audio/ogg";
    private static final String MIME_TYPE_WAV = "audio/wav";
    private static final String MIME_TYPE_XAIFF = "audio/x-aiff";
    private static final String MIME_TYPE_XFLAC = "audio/x-flac";
    private static final String MIME_TYPE_XM4A = "audio/x-m4a";
    private static final String MIME_TYPE_XMID = "audio/x-mid";
    private static final String MIME_TYPE_XMIDI = "audio/x-midi";
    private static final String MIME_TYPE_XMP3 = "audio/x-mp3";
    private static final String MIME_TYPE_XMPEG = "audio/x-mpeg";
    private static final String MIME_TYPE_XMPEG3 = "audio/x-mpeg3";
    private static final String MIME_TYPE_XMPG = "audio/x-mpg";
    private static final String MIME_TYPE_XMSWMA = "audio/x-ms-wma";
    private static final String MIME_TYPE_XMUSIC_XMIDI = "x-music/x-midi";
    private static final String MIME_TYPE_XWAV = "audio/x-wav";
    private static final int PAGE_SIZE = 1000;
    private final GoogleDriveService mDriveService;
    private final String mToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DriveFiles(GoogleDriveService googleDriveService, String str) {
        this.mDriveService = googleDriveService;
        this.mToken = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List<DriveFile> fetch(String str) throws IOException, GoogleDriveToken.UnauthorizedException {
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        do {
            GoogleDriveService googleDriveService = this.mDriveService;
            Response<DriveFileList> execute = googleDriveService.getFiles("Bearer " + this.mToken, str, FIELDS, PAGE_SIZE, str2).execute();
            if (execute.isSuccessful()) {
                arrayList.addAll(execute.body().mFiles);
                str2 = execute.body().mNextPageToken;
                continue;
            } else if (execute.code() == 401) {
                throw new GoogleDriveToken.UnauthorizedException();
            }
        } while (str2 != null);
        return arrayList;
    }
}
