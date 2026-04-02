package com.sonyericsson.music.search;

import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public final class SearchConstants {
    public static final String ACTION_VIEW_SEARCH_RESULT = "com.sonyericsson.music.action.VIEW_SEARCH_RESULT";
    static final int MAX_SEARCH_HISTORY_RESULT = 10;
    static final int MAX_SEARCH_RESULT_PER_CATEGORY = 10;
    public static final String MIME_ALBUM = "album";
    public static final String MIME_ARTIST = "artist";
    public static final String MIME_AUDIO = "audio/";
    public static final String MIME_ITUNES = "application/itunes";
    public static final String MIME_OGG = "application/ogg";
    public static final String MIME_XOGG = "application/x-ogg";

    /* renamed from: com.sonyericsson.music.search.SearchConstants$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Source;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Type;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$search$SearchConstants$Source;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type;

        static {
            int[] iArr = new int[MusicInfoStore.SearchHistoryTable.Source.values().length];
            $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Source = iArr;
            try {
                iArr[MusicInfoStore.SearchHistoryTable.Source.MEDIA_STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[Source.values().length];
            $SwitchMap$com$sonyericsson$music$search$SearchConstants$Source = iArr2;
            try {
                iArr2[Source.MEDIA_STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr3 = new int[MusicInfoStore.SearchHistoryTable.Type.values().length];
            $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Type = iArr3;
            try {
                iArr3[MusicInfoStore.SearchHistoryTable.Type.ARTIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Type[MusicInfoStore.SearchHistoryTable.Type.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Type[MusicInfoStore.SearchHistoryTable.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr4 = new int[Type.values().length];
            $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type = iArr4;
            try {
                iArr4[Type.ARTIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[Type.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Priority {
        VERY_HIGH(4),
        HIGH(3),
        MEDIUM(2),
        LOW(1),
        VERY_LOW(0),
        NO_MATCH(-1);
        
        int mValue;

        Priority(int i) {
            this.mValue = i;
        }

        public static Priority from(int i) {
            Priority[] values;
            for (Priority priority : values()) {
                if (priority.mValue == i) {
                    return priority;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int value() {
            return this.mValue;
        }
    }

    /* loaded from: classes.dex */
    public enum Source {
        MEDIA_STORE;

        public static Source fromTableSource(MusicInfoStore.SearchHistoryTable.Source source) {
            if (AnonymousClass1.$SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Source[source.ordinal()] == 1) {
                return MEDIA_STORE;
            }
            throw new IllegalArgumentException("Can't convert from: " + source);
        }

        public MusicInfoStore.SearchHistoryTable.Source toTableSource() {
            if (AnonymousClass1.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Source[ordinal()] == 1) {
                return MusicInfoStore.SearchHistoryTable.Source.MEDIA_STORE;
            }
            throw new IllegalStateException("No table source for: " + this);
        }
    }

    /* loaded from: classes.dex */
    public enum Type {
        ARTIST,
        ALBUM,
        TRACK;

        public static Type fromTableType(MusicInfoStore.SearchHistoryTable.Type type) {
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$metadata$provider$MusicInfoStore$SearchHistoryTable$Type[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return TRACK;
                    }
                    throw new IllegalArgumentException("Can't convert from: " + type);
                }
                return ALBUM;
            }
            return ARTIST;
        }

        public MusicInfoStore.SearchHistoryTable.Type toTableType() {
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return MusicInfoStore.SearchHistoryTable.Type.TRACK;
                    }
                    throw new IllegalStateException("No table type for: " + this);
                }
                return MusicInfoStore.SearchHistoryTable.Type.ALBUM;
            }
            return MusicInfoStore.SearchHistoryTable.Type.ARTIST;
        }
    }

    private SearchConstants() {
    }
}
