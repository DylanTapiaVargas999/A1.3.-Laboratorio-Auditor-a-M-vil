package com.sonyericsson.music.common;

import android.database.AbstractCursor;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Bundle;
import com.sonyericsson.music.common.MixedContentCursor;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public class AlphabeticalMergeCursor extends AbstractCursor implements MixedContentCursor {
    private Bundle mBundle;
    private final ColumnComparator mComparator;
    private Cursor mCursor;
    private Cursor mCursorA;
    private Cursor mCursorB;
    private boolean mEmittedA;
    private boolean mEmittedB;
    private boolean mExhausedA;
    private boolean mExhausedB;
    private EndOfCursorReachedListener mListener;
    private final long[] mPosMap;
    private final MixedContentCursor.ContentType mTypeA;
    private final MixedContentCursor.ContentType mTypeB;

    /* loaded from: classes.dex */
    public interface ColumnComparator {
        int compare(Cursor cursor, Cursor cursor2);
    }

    /* loaded from: classes.dex */
    private static class DefaultComparator implements ColumnComparator {
        private final int mColIndexA;
        private final int mColIndexB;

        public DefaultComparator(int i, int i2) {
            this.mColIndexA = i;
            this.mColIndexB = i2;
        }

        @Override // com.sonyericsson.music.common.AlphabeticalMergeCursor.ColumnComparator
        public int compare(Cursor cursor, Cursor cursor2) {
            String string = cursor.getString(this.mColIndexA);
            String string2 = cursor2.getString(this.mColIndexB);
            if (string == null) {
                string = GoogleAnalyticsConstants.EMPTY_LABEL;
            }
            if (string2 == null) {
                string2 = GoogleAnalyticsConstants.EMPTY_LABEL;
            }
            return string.compareToIgnoreCase(string2);
        }
    }

    /* loaded from: classes.dex */
    public interface EndOfCursorReachedListener {
        void onEndOfCursorReached(Cursor cursor, MixedContentCursor.ContentType contentType, int i);
    }

    public AlphabeticalMergeCursor(Cursor cursor, Cursor cursor2, MixedContentCursor.ContentType contentType, MixedContentCursor.ContentType contentType2, ColumnComparator columnComparator) {
        this.mBundle = Bundle.EMPTY;
        if (cursor == null || cursor2 == null || columnComparator == null) {
            throw new IllegalArgumentException("Null arguments to AlphabeticalMergeCursor");
        }
        this.mTypeA = contentType;
        this.mTypeB = contentType2;
        this.mCursorA = cursor;
        this.mCursorB = cursor2;
        this.mCursor = cursor;
        this.mPosMap = new long[getCount()];
        this.mComparator = columnComparator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AlphabeticalMergeCursor(android.database.Cursor r8, android.database.Cursor r9, java.lang.String r10, java.lang.String r11) {
        /*
            r7 = this;
            com.sonyericsson.music.common.MixedContentCursor$ContentType r6 = com.sonyericsson.music.common.MixedContentCursor.ContentType.TYPE1
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r6
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.AlphabeticalMergeCursor.<init>(android.database.Cursor, android.database.Cursor, java.lang.String, java.lang.String):void");
    }

    public AlphabeticalMergeCursor(Cursor cursor, Cursor cursor2, String str, String str2, MixedContentCursor.ContentType contentType, MixedContentCursor.ContentType contentType2) {
        this(cursor, cursor2, contentType, contentType2, new DefaultComparator(cursor.getColumnIndexOrThrow(str), cursor2.getColumnIndexOrThrow(str2)));
    }

    public void clear() {
        this.mListener = null;
        this.mCursorA = null;
        this.mCursorB = null;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Cursor cursor = this.mCursorA;
        if (cursor != null) {
            cursor.close();
        }
        Cursor cursor2 = this.mCursorB;
        if (cursor2 != null) {
            cursor2.close();
        }
        super.close();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        return this.mCursor.getBlob(i);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        Cursor cursor = this.mCursor;
        return cursor != null ? cursor.getColumnNames() : new String[0];
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.mCursorA.getCount() + this.mCursorB.getCount();
    }

    @Override // com.sonyericsson.music.common.MixedContentCursor
    public MixedContentCursor.CursorType getCursorType() {
        return MixedContentCursor.CursorType.MIXED;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i) {
        return this.mCursor.getDouble(i);
    }

    public EndOfCursorReachedListener getEndOfCursorReachedListener() {
        return this.mListener;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle getExtras() {
        return this.mBundle;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i) {
        return this.mCursor.getFloat(i);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int i) {
        return this.mCursor.getInt(i);
    }

    @Override // com.sonyericsson.music.common.MixedContentCursor
    public MixedContentCursor.ContentType getItemContentType() {
        return isFirstCursor() ? this.mTypeA : this.mTypeB;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int i) {
        return this.mCursor.getLong(i);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int i) {
        return this.mCursor.getShort(i);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        return this.mCursor.getString(i);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getType(int i) {
        return this.mCursor.getType(i);
    }

    public boolean isCursorAClosed() {
        Cursor cursor = this.mCursorA;
        if (cursor != null) {
            return cursor.isClosed();
        }
        return false;
    }

    public boolean isCursorBClosed() {
        Cursor cursor = this.mCursorB;
        if (cursor != null) {
            return cursor.isClosed();
        }
        return false;
    }

    public boolean isFirstCursor() {
        return this.mCursor == this.mCursorA;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i) {
        return this.mCursor.isNull(i);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int i, int i2) {
        int i3;
        Cursor cursor;
        int i4;
        int i5;
        Cursor cursor2;
        int abs;
        long[] jArr = this.mPosMap;
        if (i2 > jArr.length) {
            return false;
        }
        long j = jArr[i2];
        long j2 = 0;
        long j3 = 1073741823;
        if (j != 0) {
            int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i6 > 0) {
                abs = (int) (Math.abs(j) & 1073741823);
                Cursor cursor3 = this.mCursorA;
                this.mCursor = cursor3;
                if (!this.mEmittedA && abs == cursor3.getCount() && this.mListener != null) {
                    this.mEmittedA = true;
                    int abs2 = ((int) ((Math.abs(j) >> 30) & 1073741823)) + abs;
                    int i7 = abs2 - 1;
                    if (i7 == getCount()) {
                        i7 = abs2 - 2;
                    }
                    this.mListener.onEndOfCursorReached(this.mCursorA, this.mTypeA, i7);
                }
                cursor = this.mCursorA;
            } else if (i6 < 0) {
                abs = (int) ((Math.abs(j) >> 30) & 1073741823);
                Cursor cursor4 = this.mCursorB;
                this.mCursor = cursor4;
                if (!this.mEmittedB && abs == cursor4.getCount() && this.mListener != null) {
                    this.mEmittedB = true;
                    int abs3 = ((int) (Math.abs(j) & 1073741823)) + abs;
                    int i8 = abs3 - 1;
                    if (i8 == getCount()) {
                        i8 = abs3 - 2;
                    }
                    this.mListener.onEndOfCursorReached(this.mCursorB, this.mTypeB, i8);
                }
                cursor = this.mCursorB;
            }
            i3 = abs - 1;
            return cursor.moveToPosition(i3);
        }
        int count = this.mCursorA.getCount();
        int count2 = this.mCursorB.getCount();
        int i9 = i2;
        while (i9 > 0 && jArr[i9] == 0) {
            i9--;
        }
        int i10 = 0;
        int i11 = 0;
        while (i9 <= i2) {
            long j4 = jArr[i9];
            if (j4 != j2) {
                long abs4 = Math.abs(j4);
                int i12 = count2;
                int i13 = (int) (abs4 & j3);
                int i14 = i13 - 1;
                int i15 = (int) ((abs4 >> 30) & j3);
                i11 = i15 - 1;
                if (jArr[i9] > j2) {
                    if (i9 == i2) {
                        Cursor cursor5 = this.mCursorA;
                        this.mCursor = cursor5;
                        cursor5.moveToPosition(i14);
                    }
                    i10 = i13;
                } else {
                    if (i9 == i2) {
                        Cursor cursor6 = this.mCursorB;
                        this.mCursor = cursor6;
                        cursor6.moveToPosition(i11);
                    }
                    i11 = i15;
                    i10 = i14;
                }
                i9++;
                count2 = i12;
            } else {
                int i16 = count2;
                if (i10 >= count || i11 >= i16) {
                    if (i10 >= count && !this.mExhausedA) {
                        EndOfCursorReachedListener endOfCursorReachedListener = this.mListener;
                        if (endOfCursorReachedListener != null) {
                            if (!this.mEmittedA) {
                                endOfCursorReachedListener.onEndOfCursorReached(this.mCursorA, this.mTypeA, i10 + i11);
                            }
                            if (!this.mEmittedB && (i5 = i10 + i11) == (count + i16) - 1) {
                                this.mListener.onEndOfCursorReached(this.mCursorB, this.mTypeB, i5);
                            }
                        }
                        this.mExhausedA = true;
                        this.mCursor = this.mCursorB;
                        i3 = i2 - i10;
                        int i17 = count + i16;
                        while (i9 < i17) {
                            i11++;
                            jArr[i9] = -((i11 << 30) | (i10 + 1));
                            i9++;
                        }
                        cursor = this.mCursorB;
                    } else if (i11 >= i16 && !this.mExhausedB) {
                        EndOfCursorReachedListener endOfCursorReachedListener2 = this.mListener;
                        if (endOfCursorReachedListener2 != null) {
                            if (!this.mEmittedB) {
                                endOfCursorReachedListener2.onEndOfCursorReached(this.mCursorB, this.mTypeB, i10 + i11);
                            }
                            if (!this.mEmittedA && (i4 = i10 + i11) == (count + i16) - 1) {
                                this.mListener.onEndOfCursorReached(this.mCursorA, this.mTypeA, i4);
                            }
                        }
                        this.mExhausedB = true;
                        this.mCursor = this.mCursorA;
                        i3 = i2 - i11;
                        int i18 = count + i16;
                        while (i9 < i18) {
                            i10++;
                            jArr[i9] = ((i11 + 1) << 30) | i10;
                            i9++;
                        }
                        cursor = this.mCursorA;
                    }
                    return cursor.moveToPosition(i3);
                }
                this.mCursorA.moveToPosition(i10);
                this.mCursorB.moveToPosition(i11);
                if (this.mComparator.compare(this.mCursorA, this.mCursorB) <= 0) {
                    i10++;
                    jArr[i9] = ((i11 + 1) << 30) | i10;
                    cursor2 = this.mCursorA;
                } else {
                    i11++;
                    jArr[i9] = -((i11 << 30) | (i10 + 1));
                    cursor2 = this.mCursorB;
                }
                this.mCursor = cursor2;
                i9++;
                count2 = i16;
                j2 = 0;
                j3 = 1073741823;
            }
        }
        return (this.mCursor.isBeforeFirst() || this.mCursor.isAfterLast()) ? false : true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        this.mCursorA.registerContentObserver(contentObserver);
        this.mCursorB.registerContentObserver(contentObserver);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.mCursorA.registerDataSetObserver(dataSetObserver);
        this.mCursorB.registerDataSetObserver(dataSetObserver);
    }

    public void resetListenerState() {
        this.mExhausedA = false;
        this.mExhausedB = false;
        this.mEmittedA = false;
        this.mEmittedB = false;
    }

    public void setEndOfCursorReachedListener(EndOfCursorReachedListener endOfCursorReachedListener) {
        this.mListener = endOfCursorReachedListener;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void setExtras(Bundle bundle) {
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        this.mBundle = bundle;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        this.mCursorA.unregisterContentObserver(contentObserver);
        this.mCursorB.unregisterContentObserver(contentObserver);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.mCursorA.unregisterDataSetObserver(dataSetObserver);
        this.mCursorB.unregisterDataSetObserver(dataSetObserver);
    }
}
