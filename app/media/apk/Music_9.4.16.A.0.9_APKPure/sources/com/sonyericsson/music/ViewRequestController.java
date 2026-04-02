package com.sonyericsson.music;

import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.IntentConstants;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonyericsson.music.library.AlbumFragment;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.library.artist.ArtistFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.playlist.PlaylistOperation;
import com.sonyericsson.music.search.PlayFromSearchHelper;
import com.sonyericsson.music.search.SearchConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public class ViewRequestController {
    private static final String GA_SOURCE_EXTERNAL_LINK = "external_link";
    private static final String GA_SOURCE_EXTERNAL_SEARCH = "external_search";
    private static final String PLAYLIST_FILEEXTENSION_M3U = ".m3u";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.ViewRequestController$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult;

        static {
            int[] iArr = new int[DrmUtils.RightsCheckResult.values().length];
            $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult = iArr;
            try {
                iArr[DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[DrmUtils.RightsCheckResult.HAS_NO_DRM_RIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class IntentHandler {
        final MusicActivity mActivity;
        final Intent mIntent;

        public IntentHandler(MusicActivity musicActivity, Intent intent) {
            this.mIntent = intent;
            this.mActivity = musicActivity;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract void runIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LandingPageHandler extends IntentHandler {
        public LandingPageHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            this.mActivity.showLandingPage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MediaSearchHandler extends IntentHandler {
        public MediaSearchHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        private void handleMediaSearch(Intent intent) {
            String stringExtra = intent.getStringExtra("query");
            String stringExtra2 = intent.getStringExtra(MusicInfoStore.EXTRA_MEDIA_FOCUS);
            String stringExtra3 = intent.getStringExtra(MusicInfoStore.EXTRA_MEDIA_ARTIST);
            String stringExtra4 = intent.getStringExtra(MusicInfoStore.EXTRA_MEDIA_ALBUM);
            String stringExtra5 = intent.getStringExtra(MusicInfoStore.EXTRA_MEDIA_TITLE);
            if (stringExtra2 != null) {
                if (stringExtra2.startsWith(SearchConstants.MIME_AUDIO) && stringExtra5 != null) {
                    stringExtra = stringExtra5;
                } else if (stringExtra2.equals(MusicInfoStore.Audio.Albums.ENTRY_CONTENT_TYPE)) {
                    if (stringExtra4 != null) {
                        if (stringExtra3 != null) {
                            stringExtra = stringExtra4 + " " + stringExtra3;
                        } else {
                            stringExtra = stringExtra4;
                        }
                    }
                } else if (stringExtra2.equals(MusicInfoStore.Audio.Artists.ENTRY_CONTENT_TYPE) && stringExtra3 != null) {
                    stringExtra = stringExtra3;
                }
            }
            this.mActivity.openSearchResultFragment(stringExtra);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            handleMediaSearch(this.mIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PlayFromSearchHandler extends IntentHandler {
        public PlayFromSearchHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            if (this.mIntent != null) {
                new PlayFromSearchHelper(this.mActivity).playFirstMatchingMusicItem(this.mIntent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SearchHandler extends IntentHandler {
        public SearchHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            this.mActivity.openSearchResultFragment(this.mIntent.getStringExtra("query"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewAlbumHandler extends IntentHandler {
        public ViewAlbumHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            new AsyncTask<Void, Void, Long>() { // from class: com.sonyericsson.music.ViewRequestController.ViewAlbumHandler.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Long doInBackground(Void... voidArr) {
                    String stringExtra = ViewAlbumHandler.this.mIntent.getStringExtra("ALBUM_NAME");
                    return Long.valueOf(stringExtra == null ? -1L : DBUtils.getAlbumId(ViewAlbumHandler.this.mActivity.getContentResolver(), stringExtra));
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public void onPostExecute(Long l) {
                    if (l == null || l.longValue() == -1) {
                        ViewAlbumHandler.this.mActivity.showLandingPage();
                        ViewRequestController.showFailedToast(ViewAlbumHandler.this.mActivity, R.string.music_album_nofind);
                        return;
                    }
                    ViewAlbumHandler.this.mActivity.getPlayerController().open(ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, l.longValue()), 0, false);
                    ViewRequestController.backToPlayer(ViewAlbumHandler.this.mActivity);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewArtistHandler extends IntentHandler {
        public ViewArtistHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            new AsyncTask<Void, Void, Long>() { // from class: com.sonyericsson.music.ViewRequestController.ViewArtistHandler.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Long doInBackground(Void... voidArr) {
                    String stringExtra = ViewArtistHandler.this.mIntent.getStringExtra(IntentConstants.EXTRA_ARTIST_NAME);
                    return Long.valueOf(stringExtra == null ? -1L : DBUtils.getArtistId(ViewArtistHandler.this.mActivity.getContentResolver(), stringExtra));
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public void onPostExecute(Long l) {
                    if (l == null || l.longValue() == -1) {
                        ViewRequestController.showFailedToast(ViewArtistHandler.this.mActivity, R.string.music_artist_nofind);
                        ViewArtistHandler.this.mActivity.showLandingPage();
                        return;
                    }
                    ViewArtistHandler.this.mActivity.getPlayerController().open(ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, l.longValue()), 0, false);
                    ViewRequestController.backToPlayer(ViewArtistHandler.this.mActivity);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewPlaylistHandler extends IntentHandler {
        public ViewPlaylistHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            new AsyncTask<Void, Void, String>() { // from class: com.sonyericsson.music.ViewRequestController.ViewPlaylistHandler.1
                int databaseId = -1;

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public String doInBackground(Void... voidArr) {
                    String stringExtra = ViewPlaylistHandler.this.mIntent.getStringExtra("playlist");
                    if (stringExtra != null) {
                        try {
                            this.databaseId = PlaylistOperation.convertMediastoreUriId(ViewPlaylistHandler.this.mActivity.getContentResolver(), Uri.withAppendedPath(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, stringExtra));
                        } catch (NumberFormatException unused) {
                            Log.e(Constants.LOG_TAG, "Attempted to VIEW playlist with non-numeric database Id");
                        }
                        if (this.databaseId > -1) {
                            return DBUtils.getPlaylistName(ViewPlaylistHandler.this.mActivity.getContentResolver(), this.databaseId);
                        }
                    }
                    return null;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public void onPostExecute(String str) {
                    int i;
                    if (str == null || (i = this.databaseId) == -1) {
                        ViewRequestController.showFailedToast(ViewPlaylistHandler.this.mActivity, R.string.music_playlist_nofind);
                        ViewPlaylistHandler.this.mActivity.showLandingPage();
                        return;
                    }
                    ViewPlaylistHandler.this.mActivity.getPlayerController().open(MusicInfoStore.Playlists.Members.getContentUri(i), 0, false);
                    ViewRequestController.backToPlayer(ViewPlaylistHandler.this.mActivity);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewSearchResultHandler extends IntentHandler {
        public ViewSearchResultHandler(MusicActivity musicActivity, Intent intent) {
            super(musicActivity, intent);
        }

        private void handleViewSearchResult(Intent intent) {
            Uri data = intent.getData();
            if (data != null) {
                int uriType = MediaStoreUriMatcher.getUriType(data);
                if (uriType == 1) {
                    String stringExtra = intent.getStringExtra(IntentConstants.EXTRA_ARTIST_NAME);
                    if (stringExtra == null) {
                        stringExtra = GoogleAnalyticsConstants.EMPTY_LABEL;
                    }
                    viewArtistFromSearch(data, stringExtra);
                } else if (uriType == 2) {
                    viewAlbumFromSearch(data);
                } else if (uriType != 3) {
                } else {
                    playTrackFromSearch(data);
                }
            }
        }

        private void playTrackFromSearch(Uri uri) {
            DrmUtils drmUtils = this.mActivity.getDrmUtils();
            int i = AnonymousClass2.$SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[drmUtils.hasValidRights(uri).ordinal()];
            if (i == 1) {
                this.mActivity.getPlayerController().open(uri, 0, false);
                MusicUtils.openPlayerFragment(this.mActivity, false);
            } else if (i != 2) {
            } else {
                drmUtils.renewRights(this.mActivity, uri);
            }
        }

        private void viewAlbumFromSearch(final Uri uri) {
            this.mActivity.doAsync(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.ViewSearchResultHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    final String str2;
                    final String str3;
                    long parseLong = Long.parseLong(uri.getLastPathSegment());
                    if (parseLong > -1) {
                        Cursor query = ViewSearchResultHandler.this.mActivity.getContentResolver().query(uri, new String[]{"album", "artist"}, null, null, null);
                        String str4 = null;
                        if (query != null) {
                            try {
                                if (query.moveToFirst()) {
                                    str4 = query.getString(query.getColumnIndex("artist"));
                                    str = query.getString(query.getColumnIndex("album"));
                                } else {
                                    str = null;
                                }
                                query.close();
                                str2 = str;
                                str3 = str4;
                            } catch (Throwable th) {
                                query.close();
                                throw th;
                            }
                        } else {
                            str2 = null;
                            str3 = null;
                        }
                        final Uri albumArtUri = AlbumArtUtils.getAlbumArtUri(str3, str2);
                        final Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, parseLong);
                        ViewSearchResultHandler.this.mActivity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.ViewSearchResultHandler.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ViewSearchResultHandler.this.mActivity.getMusicFragmentManager().openFragment(AlbumFragment.newInstance(withAppendedId, str2, str3, albumArtUri, null, null, new GoogleAnalyticsDataAggregator(ViewRequestController.GA_SOURCE_EXTERNAL_SEARCH)), "album", true, false);
                            }
                        });
                    }
                }
            });
        }

        private void viewArtistFromSearch(Uri uri, String str) {
            if (Long.parseLong(uri.getLastPathSegment()) > -1) {
                this.mActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, uri, str, null, new GoogleAnalyticsDataAggregator(ViewRequestController.GA_SOURCE_EXTERNAL_SEARCH)), "artist", true, false);
            }
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            handleViewSearchResult(this.mIntent);
        }
    }

    /* loaded from: classes.dex */
    public static class ViewUriHandler extends IntentHandler {
        private boolean mCheckDownload;
        private final boolean mStartPlayback;

        public ViewUriHandler(MusicActivity musicActivity, Intent intent, boolean z, boolean z2) {
            super(musicActivity, intent);
            this.mStartPlayback = z2;
            this.mCheckDownload = z;
        }

        private Uri getPlaylistUri(String str) {
            String substring;
            int lastIndexOf;
            int lastIndexOf2 = str.lastIndexOf(46);
            if (lastIndexOf2 <= 0 || lastIndexOf2 >= str.length() || (lastIndexOf = (substring = str.substring(0, lastIndexOf2)).lastIndexOf(47)) <= 0 || lastIndexOf >= substring.length()) {
                return null;
            }
            return MusicInfoStore.Playlists.Members.getContentUri(DBUtils.getPlaylistId(this.mActivity.getContentResolver(), substring.substring(lastIndexOf + 1, substring.length())));
        }

        private Uri getTrackUri(Uri uri, String str) {
            int trackIdBasedOnPath;
            String scheme = uri.getScheme();
            return ((scheme == null || "file".equals(scheme) || FirebaseConstants.EventParams.LANDINGPAGE_CONTENT.equals(scheme)) && (trackIdBasedOnPath = DBUtils.getTrackIdBasedOnPath(this.mActivity.getContentResolver(), str)) > -1) ? ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, trackIdBasedOnPath) : uri;
        }

        private void handleMusicIntentForContainers(Intent intent) {
            Uri data = intent.getData();
            if (!this.mActivity.isFinishing()) {
                this.mActivity.getPlayerController().open(data, 0, false);
            }
            ViewRequestController.backToPlayer(this.mActivity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleViewUriIntent(Intent intent, boolean z) {
            final String str;
            final String str2;
            final String str3;
            final int i;
            Uri data = intent.getData();
            if (z && shouldDownloadFileInstead(intent.getScheme(), intent.getType())) {
                this.mActivity.showToastOnUiThread(R.string.music_toast_hint_download_pending_message_txt, 1);
                startDownload(data);
                this.mActivity.finish();
            }
            String path = "file".equals(data.getScheme()) ? data.getPath() : DBUtils.isMediaStoreUri(data) ? DBUtils.getDataPathForMediaStoreUri(this.mActivity.getContentResolver(), data) : data.toString();
            if (path == null || path.length() <= 0) {
                return;
            }
            if (path.endsWith(ViewRequestController.PLAYLIST_FILEEXTENSION_M3U)) {
                final Uri playlistUri = getPlaylistUri(path);
                this.mActivity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.ViewUriHandler.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (playlistUri != null) {
                            ViewUriHandler.this.mActivity.getPlayerController().open(playlistUri, 0, false);
                        }
                        ViewRequestController.backToPlayer(ViewUriHandler.this.mActivity);
                    }
                });
                return;
            }
            final Uri trackUri = getTrackUri(data, path);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString(MusicIntent.EXTRA_MEDIA_ARTIST, extras.getString(MusicInfoStore.EXTRA_MEDIA_ARTIST));
                String string2 = extras.getString(MusicIntent.EXTRA_MEDIA_ALBUM, extras.getString(MusicInfoStore.EXTRA_MEDIA_ALBUM));
                String string3 = extras.getString(MusicIntent.EXTRA_MEDIA_TITLE, extras.getString(MusicInfoStore.EXTRA_MEDIA_TITLE));
                i = extras.getInt(MusicIntent.EXTRA_START_POSITION, 0);
                str = string;
                str2 = string2;
                str3 = string3;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                i = 0;
            }
            this.mActivity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.ViewUriHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    DrmUtils drmUtils;
                    if (ViewUriHandler.this.mActivity.isFinishing() || (drmUtils = ViewUriHandler.this.mActivity.getDrmUtils()) == null || drmUtils.hasValidRights(trackUri) == DrmUtils.RightsCheckResult.FILE_ACCESS_PERMISSION_DENIED) {
                        return;
                    }
                    if (drmUtils.hasValidRights(trackUri) == DrmUtils.RightsCheckResult.HAS_NO_DRM_RIGHTS) {
                        drmUtils.renewRights(ViewUriHandler.this.mActivity, trackUri);
                    }
                    PlayerController playerController = ViewUriHandler.this.mActivity.getPlayerController();
                    int i2 = i;
                    if (i2 == 0 && str == null && str2 == null && str3 == null) {
                        playerController.open(trackUri, 0, false);
                    } else {
                        playerController.open(trackUri, str3, str2, str, i2);
                    }
                    playerController.setRepeatMode(0);
                    ViewRequestController.backToPlayer(ViewUriHandler.this.mActivity);
                }
            });
        }

        private boolean isStreamable(String str) {
            return (str.equalsIgnoreCase("audio/midi") || str.equalsIgnoreCase(Constants.MIME_SP_MIDI) || str.equalsIgnoreCase(Constants.MIME_MID) || str.equalsIgnoreCase(Constants.MIME_IMY) || str.equalsIgnoreCase(Constants.MIME_IMELODY)) ? false : true;
        }

        private boolean shouldDownloadFileInstead(String str, String str2) {
            return (!"http".equalsIgnoreCase(str) || str2 == null || isStreamable(str2)) ? false : true;
        }

        private void startDownload(Uri uri) {
            new Thread(new DownloadViewContent(this.mActivity, uri)).start();
        }

        @Override // com.sonyericsson.music.ViewRequestController.IntentHandler
        public void runIntent() {
            if (this.mStartPlayback && DBUtils.isContainerUri(this.mIntent.getData())) {
                handleMusicIntentForContainers(this.mIntent);
            } else {
                this.mActivity.doAsync(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.ViewUriHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ViewUriHandler viewUriHandler = ViewUriHandler.this;
                        viewUriHandler.handleViewUriIntent(viewUriHandler.mIntent, viewUriHandler.mCheckDownload);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void backToPlayer(MusicActivity musicActivity) {
        if (musicActivity == null || musicActivity.isFinishing()) {
            return;
        }
        if (musicActivity.isFragmentTransactionAllowed()) {
            MusicUtils.openPlayerFragment(musicActivity, false);
        } else {
            musicActivity.triggerOpenPlayerTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IntentHandler getIntentHandler(MusicActivity musicActivity, Intent intent) {
        if (intent == null) {
            return null;
        }
        String action = intent.getAction();
        boolean z = (intent.getFlags() & 1048576) != 0;
        if (!PermissionUtils.isReadStoragePermissionGranted(musicActivity)) {
            if (MusicUtils.ACTION_SHOW_LANDING_PAGE.equals(action)) {
                return new LandingPageHandler(musicActivity, intent);
            }
            return null;
        } else if ("android.intent.action.VIEW".equals(action) && !z) {
            Uri data = intent.getData();
            if (data == null || data.toString().trim().length() <= 0) {
                if (MusicInfoStore.Audio.Playlists.CONTENT_TYPE.equals(intent.getType())) {
                    return new ViewPlaylistHandler(musicActivity, intent);
                }
                if (MusicInfoStore.Audio.Artists.CONTENT_TYPE.equals(intent.getType())) {
                    return new ViewArtistHandler(musicActivity, intent);
                }
                if (MusicInfoStore.Audio.Albums.CONTENT_TYPE.equals(intent.getType())) {
                    return new ViewAlbumHandler(musicActivity, intent);
                }
                return null;
            }
            return new ViewUriHandler(musicActivity, intent, true, false);
        } else if (MusicInfoStore.INTENT_ACTION_MEDIA_PLAY_FROM_SEARCH.equals(action)) {
            return new PlayFromSearchHandler(musicActivity, intent);
        } else {
            if ("android.intent.action.SEARCH".equals(action)) {
                if (z) {
                    return null;
                }
                return new SearchHandler(musicActivity, intent);
            } else if (MusicInfoStore.INTENT_ACTION_MEDIA_SEARCH.equals(action)) {
                if (z) {
                    return null;
                }
                return new MediaSearchHandler(musicActivity, intent);
            } else if (!MusicIntent.ACTION_START_PLAYBACK.equals(action) || z) {
                if (!SearchConstants.ACTION_VIEW_SEARCH_RESULT.equals(action) || z) {
                    return null;
                }
                return new ViewSearchResultHandler(musicActivity, intent);
            } else {
                Uri data2 = intent.getData();
                if (data2 == null || data2.toString().trim().length() <= 0) {
                    return null;
                }
                return new ViewUriHandler(musicActivity, intent, false, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showFailedToast(final MusicActivity musicActivity, final int i) {
        musicActivity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.ViewRequestController.1
            @Override // java.lang.Runnable
            public void run() {
                MusicToast.show(MusicActivity.this.getApplicationContext(), i, 1);
            }
        });
    }
}
