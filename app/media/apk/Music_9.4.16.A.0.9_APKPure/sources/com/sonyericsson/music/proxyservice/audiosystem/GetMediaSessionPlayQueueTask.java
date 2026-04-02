package com.sonyericsson.music.proxyservice.audiosystem;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.playqueue.PlayqueueStore;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
class GetMediaSessionPlayQueueTask extends AsyncTask<Void, Void, List<MediaSessionCompat.QueueItem>> {
    private final Context mAppContext;
    private TaskListener mListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface TaskListener {
        void onPlayQueueRetrieved(List<MediaSessionCompat.QueueItem> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GetMediaSessionPlayQueueTask(Context context, TaskListener taskListener) {
        this.mAppContext = context.getApplicationContext();
        this.mListener = taskListener;
    }

    private String[] getSelectionArgs() {
        return MusicUtils.SUPPORT_SDK_V_API ? new String[]{"title", "artist", "track_uri", "album", "duration"} : new String[]{"title", "artist", "track_uri"};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public List<MediaSessionCompat.QueueItem> doInBackground(Void... voidArr) {
        Cursor query;
        int i;
        int i2;
        int i3;
        MediaDescriptionCompat build;
        GetMediaSessionPlayQueueTask getMediaSessionPlayQueueTask = this;
        ArrayList arrayList = new ArrayList();
        String[] selectionArgs = getSelectionArgs();
        if (!MusicUtils.mlcUserNotAllowedReadAudio(getMediaSessionPlayQueueTask.mAppContext) && (query = getMediaSessionPlayQueueTask.mAppContext.getContentResolver().query(PlayqueueStore.Playqueue.getContentUri(), selectionArgs, null, null, "play_order")) != null) {
            try {
                int columnIndex = query.getColumnIndex("title");
                int columnIndex2 = query.getColumnIndex("artist");
                int columnIndex3 = query.getColumnIndex("track_uri");
                if (MusicUtils.SUPPORT_SDK_V_API) {
                    i = query.getColumnIndex("album");
                    i2 = query.getColumnIndex("duration");
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i4 = 1;
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    String string3 = query.getString(columnIndex3);
                    if (MusicUtils.SUPPORT_SDK_V_API) {
                        String string4 = query.getString(i);
                        long j = query.getLong(i2);
                        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(getMediaSessionPlayQueueTask.mAppContext, string2);
                        String replaceUnknownAlbumWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(getMediaSessionPlayQueueTask.mAppContext, string4);
                        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
                        i3 = columnIndex;
                        builder.putString("android.media.metadata.ARTIST", replaceUnknownArtistWithLocalizedString).putString("android.media.metadata.ALBUM_ARTIST", replaceUnknownArtistWithLocalizedString).putString("android.media.metadata.ALBUM", replaceUnknownAlbumWithLocalizedString).putString("android.media.metadata.TITLE", string).putString("android.media.metadata.DISPLAY_SUBTITLE", replaceUnknownArtistWithLocalizedString).putString("android.media.metadata.MEDIA_URI", string3).putString("android.media.metadata.MEDIA_ID", string3).putLong("android.media.metadata.DURATION", j);
                        build = builder.build().getDescription();
                    } else {
                        i3 = columnIndex;
                        build = new MediaDescriptionCompat.Builder().setMediaId(string3).setMediaUri(Uri.parse(string3)).setTitle(string).setSubtitle(string2).setIconUri(null).setExtras(null).build();
                    }
                    int i5 = i4 + 1;
                    arrayList.add(new MediaSessionCompat.QueueItem(build, i4));
                    getMediaSessionPlayQueueTask = this;
                    columnIndex = i3;
                    i4 = i5;
                }
                query.close();
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(List<MediaSessionCompat.QueueItem> list) {
        super.onPostExecute((GetMediaSessionPlayQueueTask) list);
        TaskListener taskListener = this.mListener;
        if (taskListener != null) {
            taskListener.onPlayQueueRetrieved(list);
        }
    }
}
