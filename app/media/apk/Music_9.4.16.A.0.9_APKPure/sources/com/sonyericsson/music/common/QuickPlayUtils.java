package com.sonyericsson.music.common;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsProxy;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class QuickPlayUtils {
    private static final String ALL_TRACKS = "all_tracks";
    private static final String HIDE_BUTTON = "hide_button";
    private static final String USER_PLAYLIST = "user_playlist";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.common.QuickPlayUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type = iArr;
            try {
                iArr[Type.ALL_TRACKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.USER_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.FAVORITES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.NEWLY_ADDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.MOST_PLAYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.RECENTLY_PLAYED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[Type.HIDE_BUTTON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class StartPlaybackTask extends AsyncTask<Void, Void, Integer> {
        private final WeakReference<MusicActivity> mActivity;
        private final Context mAppContext;
        private final Type mType;

        public StartPlaybackTask(MusicActivity musicActivity, Type type) {
            this.mActivity = new WeakReference<>(musicActivity);
            this.mAppContext = musicActivity.getApplicationContext();
            this.mType = type;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
            if (r0 != null) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
            r2 = com.sonyericsson.music.common.DBUtils.getSmartPlaylistTracksCursor(r7, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
            if (r0 != null) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
            if (r0 != null) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
            if (r0 != null) goto L10;
         */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Integer doInBackground(java.lang.Void... r7) {
            /*
                r6 = this;
                android.content.Context r7 = r6.mAppContext
                boolean r7 = com.sonyericsson.music.common.PermissionUtils.isReadStoragePermissionGranted(r7)
                r0 = -1
                if (r7 != 0) goto Le
                java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                return r7
            Le:
                android.content.Context r7 = r6.mAppContext
                android.content.ContentResolver r7 = r7.getContentResolver()
                int[] r1 = com.sonyericsson.music.common.QuickPlayUtils.AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type
                com.sonyericsson.music.common.QuickPlayUtils$Type r2 = r6.mType
                int r2 = r2.ordinal()
                r1 = r1[r2]
                r2 = 0
                java.lang.String r3 = "_id"
                r4 = 0
                switch(r1) {
                    case 1: goto L92;
                    case 2: goto L57;
                    case 3: goto L50;
                    case 4: goto L45;
                    case 5: goto L38;
                    case 6: goto L27;
                    default: goto L25;
                }
            L25:
                goto L9a
            L27:
                java.lang.String[] r0 = new java.lang.String[]{r3}
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType r1 = com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getPlayedPlaylistDescProperty(r7, r0, r4, r1)
                if (r0 == 0) goto L9a
            L33:
                android.database.Cursor r2 = com.sonyericsson.music.common.DBUtils.getSmartPlaylistTracksCursor(r7, r0)
                goto L9a
            L38:
                java.lang.String[] r0 = new java.lang.String[]{r3}
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType r1 = com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getPlayedPlaylistDescProperty(r7, r0, r4, r1)
                if (r0 == 0) goto L9a
                goto L33
            L45:
                java.lang.String[] r1 = new java.lang.String[]{r3}
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getNewlyAddedDescProperty(r1, r0)
                if (r0 == 0) goto L9a
                goto L33
            L50:
                com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getFavouritesProperties(r7)
                if (r0 == 0) goto L9a
                goto L33
            L57:
                android.content.Context r1 = r6.mAppContext
                android.net.Uri r1 = com.sonyericsson.music.common.ActivityProcessPreferenceUtils.getQuickPlayPlaylistUri(r1)
                if (r1 == 0) goto L9a
                boolean r5 = com.sonyericsson.music.metadata.provider.MusicInfoStore.isMediaStoreUri(r1)
                if (r5 == 0) goto L79
                int r1 = com.sonyericsson.music.playlist.PlaylistOperation.convertMediastoreUriId(r7, r1)
                if (r1 == r0) goto L71
                android.net.Uri r0 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Playlists.getContentUri(r1)
            L6f:
                r1 = r0
                goto L74
            L71:
                android.net.Uri r0 = android.net.Uri.EMPTY
                goto L6f
            L74:
                android.content.Context r0 = r6.mAppContext
                com.sonyericsson.music.common.ActivityProcessPreferenceUtils.setQuickPlayPlaylistUri(r0, r1)
            L79:
                android.net.Uri r0 = android.net.Uri.EMPTY
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L9a
                int r0 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Playlists.getPlaylistIdParam(r1)
                android.net.Uri r0 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Playlists.Members.getContentUri(r0)
                java.lang.String[] r1 = new java.lang.String[]{r3}
                android.database.Cursor r2 = com.sonyericsson.music.common.DBUtils.getMyPlaylistTracksCursor(r7, r1, r0)
                goto L9a
            L92:
                java.lang.String[] r1 = new java.lang.String[]{r3}
                android.database.Cursor r2 = com.sonyericsson.music.common.DBUtils.getAllTracksCursor(r7, r1, r0, r2)
            L9a:
                if (r2 == 0) goto La9
                int r4 = r2.getCount()     // Catch: java.lang.Throwable -> La4
                r2.close()
                goto La9
            La4:
                r7 = move-exception
                r2.close()
                throw r7
            La9:
                java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.QuickPlayUtils.StartPlaybackTask.doInBackground(java.lang.Void[]):java.lang.Integer");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            String str;
            int i;
            MusicActivity musicActivity = this.mActivity.get();
            if (musicActivity != null && num != null) {
                try {
                    musicActivity.getPlayerController();
                    if (num.intValue() > 0) {
                        OpenAndPlayConditions shuffle = new OpenAndPlayConditions().setTracksPosition(0).setShuffle(true);
                        switch (AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$QuickPlayUtils$Type[this.mType.ordinal()]) {
                            case 1:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                String sharedPrefsValue = this.mType.getSharedPrefsValue();
                                i = this.mType.getPlayToastResId();
                                musicActivity.openAndPlaySmartPlaylist(this.mType.getSmartPlaylistId(), shuffle);
                                str = sharedPrefsValue;
                                break;
                            case 2:
                                String sharedPrefsValue2 = this.mType.getSharedPrefsValue();
                                Uri quickPlayPlaylistUri = ActivityProcessPreferenceUtils.getQuickPlayPlaylistUri(this.mAppContext);
                                if (quickPlayPlaylistUri == null) {
                                    str = sharedPrefsValue2;
                                    i = -1;
                                    break;
                                } else {
                                    int playToastResId = this.mType.getPlayToastResId();
                                    musicActivity.openAndPlayContent(Uri.withAppendedPath(quickPlayPlaylistUri, "members"), shuffle);
                                    str = sharedPrefsValue2;
                                    i = playToastResId;
                                    break;
                                }
                            default:
                                str = null;
                                i = -1;
                                break;
                        }
                        if (str != null) {
                            FirebaseAnalyticsProxy.logEvent(musicActivity, "quick_play");
                            GoogleAnalyticsProxy.sendEvent(musicActivity, "quick_play", "play", str, 0L);
                        }
                        if (i != -1) {
                            musicActivity.showToastOnUiThread(i, 0);
                        }
                    } else if (num.intValue() != 0) {
                    } else {
                        musicActivity.showToastOnUiThread(this.mType.getEmptyToastResId(), 0);
                    }
                } catch (IllegalStateException unused) {
                }
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum MOST_PLAYED uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes.dex */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type FAVORITES;
        public static final Type HIDE_BUTTON;
        public static final Type MOST_PLAYED;
        public static final Type NEWLY_ADDED;
        public static final Type RECENTLY_PLAYED;
        private final int mContentDescriptionResId;
        private final int mEmptyToastResId;
        private final int mFabImageResId;
        private final int mPlayToastResId;
        private final int mRadioButtonTextResId;
        private final String mSharedPrefsValue;
        private final int mSmartPlaylistId;
        public static final Type ALL_TRACKS = new Type("ALL_TRACKS", 0, QuickPlayUtils.ALL_TRACKS, R.string.quick_play_shuffle_all_tracks, R.drawable.quick_play_shuffle, 3, R.string.quick_play_all_tracks_toast, R.string.quick_play_all_tracks_empty_toast, R.string.quick_play_all_tracks_content_description);
        public static final Type USER_PLAYLIST = new Type("USER_PLAYLIST", 1, QuickPlayUtils.USER_PLAYLIST, R.string.quick_play_shuffle_user_selected_playlist, R.drawable.quick_play_shuffle, -1, R.string.quick_play_user_selected_playlist_toast, R.string.quick_play_user_selected_playlist_empty_toast, R.string.quick_play_user_selected_content_description);

        private static /* synthetic */ Type[] $values() {
            return new Type[]{ALL_TRACKS, USER_PLAYLIST, MOST_PLAYED, NEWLY_ADDED, RECENTLY_PLAYED, FAVORITES, HIDE_BUTTON};
        }

        static {
            SmartPlaylistUtils.SmartPlaylistType smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED;
            MOST_PLAYED = new Type("MOST_PLAYED", 2, smartPlaylistType.getId(), -1, R.drawable.quick_play_shuffle, smartPlaylistType.getMediaPlaybackConstant(), R.string.quick_play_user_selected_playlist_toast, R.string.quick_play_user_selected_playlist_empty_toast, R.string.quick_play_user_selected_content_description);
            SmartPlaylistUtils.SmartPlaylistType smartPlaylistType2 = SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED;
            NEWLY_ADDED = new Type("NEWLY_ADDED", 3, smartPlaylistType2.getId(), -1, R.drawable.quick_play_shuffle, smartPlaylistType2.getMediaPlaybackConstant(), R.string.quick_play_user_selected_playlist_toast, R.string.quick_play_user_selected_playlist_empty_toast, R.string.quick_play_user_selected_content_description);
            SmartPlaylistUtils.SmartPlaylistType smartPlaylistType3 = SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED;
            RECENTLY_PLAYED = new Type("RECENTLY_PLAYED", 4, smartPlaylistType3.getId(), -1, R.drawable.quick_play_shuffle, smartPlaylistType3.getMediaPlaybackConstant(), R.string.quick_play_user_selected_playlist_toast, R.string.quick_play_user_selected_playlist_empty_toast, R.string.quick_play_user_selected_content_description);
            SmartPlaylistUtils.SmartPlaylistType smartPlaylistType4 = SmartPlaylistUtils.SmartPlaylistType.FAVOURITES;
            FAVORITES = new Type("FAVORITES", 5, smartPlaylistType4.getId(), -1, R.drawable.quick_play_shuffle, smartPlaylistType4.getMediaPlaybackConstant(), R.string.quick_play_user_selected_playlist_toast, R.string.quick_play_user_selected_playlist_empty_toast, R.string.quick_play_user_selected_content_description);
            HIDE_BUTTON = new Type("HIDE_BUTTON", 6, QuickPlayUtils.HIDE_BUTTON, R.string.quick_play_hide, -1, -1, -1, -1, -1);
            $VALUES = $values();
        }

        private Type(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.mSharedPrefsValue = str2;
            this.mRadioButtonTextResId = i2;
            this.mFabImageResId = i3;
            this.mSmartPlaylistId = i4;
            this.mPlayToastResId = i5;
            this.mEmptyToastResId = i6;
            this.mContentDescriptionResId = i7;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public int getContentDescription() {
            return this.mContentDescriptionResId;
        }

        public int getEmptyToastResId() {
            return this.mEmptyToastResId;
        }

        public int getFabImageResId() {
            return this.mFabImageResId;
        }

        public int getPlayToastResId() {
            return this.mPlayToastResId;
        }

        public int getRadioButtonTextResId() {
            return this.mRadioButtonTextResId;
        }

        public String getSharedPrefsValue() {
            return this.mSharedPrefsValue;
        }

        public int getSmartPlaylistId() {
            return this.mSmartPlaylistId;
        }
    }

    private QuickPlayUtils() {
    }

    public static Type translateSharedPrefsValueToType(String str) {
        if (str != null) {
            Type type = Type.ALL_TRACKS;
            if (str.equals(type.getSharedPrefsValue())) {
                return type;
            }
            Type type2 = Type.USER_PLAYLIST;
            if (str.equals(type2.getSharedPrefsValue())) {
                return type2;
            }
            Type type3 = Type.NEWLY_ADDED;
            if (str.equals(type3.getSharedPrefsValue())) {
                return type3;
            }
            Type type4 = Type.FAVORITES;
            if (str.equals(type4.getSharedPrefsValue())) {
                return type4;
            }
            Type type5 = Type.RECENTLY_PLAYED;
            if (str.equals(type5.getSharedPrefsValue())) {
                return type5;
            }
            Type type6 = Type.MOST_PLAYED;
            if (str.equals(type6.getSharedPrefsValue())) {
                return type6;
            }
            Type type7 = Type.HIDE_BUTTON;
            if (str.equals(type7.getSharedPrefsValue())) {
                return type7;
            }
        }
        return Type.ALL_TRACKS;
    }

    public static SmartPlaylistUtils.SmartPlaylistType translateSmartPlaylistContainerUriToType(Uri uri) {
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.FAVOURITES;
        if (smartPlaylistType.getContainerUri().equals(uri)) {
            return smartPlaylistType;
        }
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType2 = SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED;
        if (smartPlaylistType2.getContainerUri().equals(uri)) {
            return smartPlaylistType2;
        }
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType3 = SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED;
        if (smartPlaylistType3.getContainerUri().equals(uri)) {
            return smartPlaylistType3;
        }
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType4 = SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED;
        if (smartPlaylistType4.getContainerUri().equals(uri)) {
            return smartPlaylistType4;
        }
        return null;
    }
}
