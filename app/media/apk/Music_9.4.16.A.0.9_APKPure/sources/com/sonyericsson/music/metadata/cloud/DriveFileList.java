package com.sonyericsson.music.metadata.cloud;

import com.google.gson.annotations.SerializedName;
import java.util.List;
/* loaded from: classes.dex */
public class DriveFileList {
    @SerializedName("files")
    public List<DriveFile> mFiles;
    @SerializedName("nextPageToken")
    public String mNextPageToken;
}
