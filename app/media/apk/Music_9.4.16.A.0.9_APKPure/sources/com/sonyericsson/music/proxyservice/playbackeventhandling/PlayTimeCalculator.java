package com.sonyericsson.music.proxyservice.playbackeventhandling;
/* loaded from: classes.dex */
public class PlayTimeCalculator {
    private final long mBucketDurationInMs;
    private final long[] mPlayTimeBuckets;
    private long mPreviousBucket;

    public PlayTimeCalculator(long[] jArr, long j, long j2) {
        if (jArr == null) {
            throw new NullPointerException("PlayTimeBuckets must not be null!");
        }
        this.mPlayTimeBuckets = (long[]) jArr.clone();
        this.mBucketDurationInMs = j;
        this.mPreviousBucket = j2 / j;
    }

    public void addPlay(long j, long j2) {
        int length = this.mPlayTimeBuckets.length;
        long j3 = j / this.mBucketDurationInMs;
        long j4 = length;
        long max = Math.max(this.mPreviousBucket, j3 - j4);
        this.mPreviousBucket = max;
        while (true) {
            max++;
            if (max > j3) {
                long[] jArr = this.mPlayTimeBuckets;
                int i = (int) (j3 % j4);
                jArr[i] = jArr[i] + j2;
                this.mPreviousBucket = j3;
                return;
            }
            this.mPlayTimeBuckets[(int) (max % j4)] = 0;
        }
    }

    public long getAveragePlayTimeInMs(long j) {
        long j2 = 0;
        addPlay(j, 0L);
        for (long j3 : this.mPlayTimeBuckets) {
            j2 += j3;
        }
        return j2 / this.mPlayTimeBuckets.length;
    }

    public long[] getPlayTimeBuckets() {
        return (long[]) this.mPlayTimeBuckets.clone();
    }
}
