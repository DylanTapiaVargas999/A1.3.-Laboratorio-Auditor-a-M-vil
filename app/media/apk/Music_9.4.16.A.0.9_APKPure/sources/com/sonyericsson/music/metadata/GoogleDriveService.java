package com.sonyericsson.music.metadata;

import com.sonyericsson.music.metadata.cloud.DriveFile;
import com.sonyericsson.music.metadata.cloud.DriveFileList;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
/* loaded from: classes.dex */
public interface GoogleDriveService {
    @Streaming
    @GET("/drive/v3/files/{fileId}")
    Call<ResponseBody> downloadFile(@Header("Authorization") String str, @Path("fileId") String str2, @Query("alt") String str3);

    @GET("/drive/v3/files/{fileId}")
    Call<DriveFile> getFile(@Header("Authorization") String str, @Path("fileId") String str2);

    @GET("/drive/v3/files")
    Call<DriveFileList> getFiles(@Header("Authorization") String str, @Query("q") String str2, @Query("fields") String str3, @Query("pageSize") int i, @Query("pageToken") String str4);
}
