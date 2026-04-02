package com.sonyericsson.music.metadata.cloud.db;

import android.database.Cursor;
import com.sonyericsson.music.common.CursorWrapper;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public final class CloudAccount {
    private final String mAccountName;
    private final int mId;
    private final long mLastSyncDate;
    private final int mServiceId;
    private final int mState;
    private final int mSyncState;

    public CloudAccount(Cursor cursor) {
        CursorWrapper wrap = CursorWrapper.wrap(cursor);
        this.mId = wrap.getInt("_id");
        this.mServiceId = wrap.getInt(MusicInfoStore.CloudAccounts.Columns.SERVICE_ID);
        this.mAccountName = wrap.getString("name");
        this.mState = wrap.getInt(MusicInfoStore.CloudAccounts.Columns.STATE);
        this.mSyncState = wrap.getInt(MusicInfoStore.CloudAccounts.Columns.SYNC_STATE);
        this.mLastSyncDate = wrap.getLong(MusicInfoStore.CloudAccounts.Columns.LAST_SYNC_DATE).longValue();
    }

    public String getAccountName() {
        return this.mAccountName;
    }

    public int getId() {
        return this.mId;
    }

    public long getLastSyncDate() {
        return this.mLastSyncDate;
    }

    public int getServiceId() {
        return this.mServiceId;
    }

    public int getState() {
        return this.mState;
    }

    public int getSyncState() {
        return this.mSyncState;
    }
}
