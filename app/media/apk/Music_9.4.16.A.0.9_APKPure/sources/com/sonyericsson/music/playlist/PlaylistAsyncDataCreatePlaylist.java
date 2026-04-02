package com.sonyericsson.music.playlist;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class PlaylistAsyncDataCreatePlaylist {
    private String mAddtionalMessage;
    private List<Long> mItemsToAdd;
    private String mOrigPlaylistName;
    private long mResultPlaylistId;
    private String mResultPlaylistName;

    public PlaylistAsyncDataCreatePlaylist(String str, ArrayList<Long> arrayList) {
        this(str, arrayList, null);
    }

    public PlaylistAsyncDataCreatePlaylist(String str, List<Long> list, String str2) {
        this.mResultPlaylistName = null;
        this.mOrigPlaylistName = str;
        this.mItemsToAdd = list;
        this.mAddtionalMessage = str2;
    }

    public String getAdditionalMessage() {
        return this.mAddtionalMessage;
    }

    public List<Long> getItemsToAdd() {
        return this.mItemsToAdd;
    }

    public String getOrigPlaylistName() {
        return this.mOrigPlaylistName;
    }

    public long getResultPlaylistId() {
        return this.mResultPlaylistId;
    }

    public String getResultPlaylistName() {
        return this.mResultPlaylistName;
    }

    public void setResultPlaylistId(long j) {
        this.mResultPlaylistId = j;
    }

    public void setResultPlaylistName(String str) {
        this.mResultPlaylistName = str;
    }
}
