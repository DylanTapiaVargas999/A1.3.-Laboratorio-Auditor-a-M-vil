package com.sonyericsson.music.http;

import com.sonyericsson.music.common.FolderUtils;
/* loaded from: classes.dex */
public class ByteRange {
    private static final long UNSET = Long.MIN_VALUE;
    private long mEnd;
    private long mStart;

    /* loaded from: classes.dex */
    public static class RangeException extends Exception {
        public RangeException(String str) {
            super(str);
        }
    }

    private ByteRange(long j, long j2) throws RangeException {
        this.mStart = j;
        this.mEnd = j2;
        int i = (j > UNSET ? 1 : (j == UNSET ? 0 : -1));
        if (i == 0 && j2 == UNSET) {
            throw new RangeException("Start or end must be set");
        }
        int i2 = (j2 > UNSET ? 1 : (j2 == UNSET ? 0 : -1));
        if (i2 != 0 && i != 0) {
            if (j < 0) {
                throw new RangeException("Start must be > 0 if there is an end");
            }
            if (j2 < j) {
                throw new RangeException("End must be >= start if both are set");
            }
        }
        if (i2 != 0 && i == 0) {
            throw new RangeException("Start cannot be unset if end is set");
        }
    }

    public static ByteRange parse(String str) throws RangeException {
        int indexOf = str.indexOf(61);
        if (indexOf >= 0) {
            if (str.substring(0, indexOf).trim().equals("bytes")) {
                String trim = str.substring(indexOf + 1).trim();
                int indexOf2 = trim.indexOf(45);
                if (indexOf2 >= 0) {
                    long j = UNSET;
                    long parseLong = indexOf2 > 0 ? Long.parseLong(trim.substring(0, indexOf2).trim()) : Long.MIN_VALUE;
                    int i = indexOf2 + 1;
                    long parseLong2 = i < trim.length() ? Long.parseLong(trim.substring(i).trim()) : Long.MIN_VALUE;
                    if (parseLong != UNSET || parseLong2 == UNSET) {
                        j = parseLong2;
                    } else {
                        parseLong = -parseLong2;
                    }
                    return new ByteRange(parseLong, j);
                }
                throw new RangeException("Byte range does not follow expected format (dash not found)");
            }
            throw new RangeException("Byte range unit must be bytes");
        }
        throw new RangeException("Byte range does not follow expected format (equals not found)");
    }

    public String getContentRange(long j) {
        return "bytes " + getStart(j) + "-" + getEnd(j) + FolderUtils.SLASH + j;
    }

    public long getEnd(long j) {
        long j2 = this.mEnd;
        return (j2 == UNSET || j2 >= j) ? j - 1 : j2;
    }

    public long getSize(long j) {
        long j2 = this.mEnd;
        if (j2 != UNSET) {
            return j2 >= j ? j - this.mStart : (j2 - this.mStart) + 1;
        }
        long j3 = this.mStart;
        return j3 < 0 ? -j3 : j - j3;
    }

    public long getStart(long j) {
        if (this.mEnd == UNSET) {
            long j2 = this.mStart;
            if (j2 < 0) {
                return j + j2;
            }
        }
        return this.mStart;
    }
}
