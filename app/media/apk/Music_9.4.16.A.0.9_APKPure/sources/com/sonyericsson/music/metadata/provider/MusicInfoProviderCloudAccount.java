package com.sonyericsson.music.metadata.provider;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.sonyericsson.music.common.EncryptionUtils;
import com.sonyericsson.music.metadata.cloud.db.AccountTable;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import java.util.Arrays;
/* loaded from: classes.dex */
final class MusicInfoProviderCloudAccount {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Selection {
        private final String[] mArgs;
        private final String mClause;

        Selection(String str, String[] strArr) {
            this.mClause = str;
            this.mArgs = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : null;
        }

        public String getArg(int i) {
            if (i >= 0) {
                String[] strArr = this.mArgs;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            }
            return null;
        }

        public String[] getArgs() {
            return this.mArgs;
        }

        public String getClause() {
            return this.mClause;
        }

        public void setArg(int i, String str) {
            if (i >= 0) {
                String[] strArr = this.mArgs;
                if (i < strArr.length) {
                    strArr[i] = str;
                }
            }
        }
    }

    private MusicInfoProviderCloudAccount() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int delete(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        Selection encryptWhereArgs = encryptWhereArgs(str, strArr);
        return sQLiteDatabase.delete("cloud_account", encryptWhereArgs.getClause(), encryptWhereArgs.getArgs());
    }

    private static ContentValues encryptContentValues(ContentValues contentValues) {
        if (contentValues != null) {
            ContentValues contentValues2 = new ContentValues(contentValues.size());
            contentValues2.putAll(contentValues);
            for (String str : MusicInfoStore.CloudAccounts.ENCRYPTED_COLUMNS) {
                if (contentValues2.containsKey(str)) {
                    contentValues2.put(str, EncryptionUtils.getInstance().encryptIfNeeded(contentValues2.getAsString(str)));
                }
            }
            return contentValues2;
        }
        return null;
    }

    private static Selection encryptWhereArgs(String str, String[] strArr) {
        String[] split;
        Selection selection = new Selection(str, strArr);
        if (str != null && strArr != null && (split = selection.getClause().split("\\s*=\\s*\\?\\s*(AND|OR)?\\s*")) != null && split.length == selection.getArgs().length) {
            for (int i = 0; i < split.length; i++) {
                String trim = split[i].trim();
                for (String str2 : MusicInfoStore.CloudAccounts.ENCRYPTED_COLUMNS) {
                    if (trim.equals(str2)) {
                        selection.setArg(i, EncryptionUtils.getInstance().encryptIfNeeded(selection.getArg(i)));
                    }
                }
            }
        }
        return selection;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Pair<String, Integer> getAccountNameAndServiceType(int i, SQLiteDatabase sQLiteDatabase) {
        Cursor query = query(sQLiteDatabase, null, AccountTable.WHERE_CLOUD_ACCOUNT_FOR_ACCOUNT_ID, new String[]{String.valueOf(i)}, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return new Pair<>(query.getString(query.getColumnIndex("name")), Integer.valueOf(query.getInt(query.getColumnIndex(MusicInfoStore.CloudAccounts.Columns.SERVICE_ID))));
                }
            } finally {
                query.close();
            }
        }
        return query != null ? null : null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long insert(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        if (contentValues != null) {
            return sQLiteDatabase.insert("cloud_account", null, encryptContentValues(contentValues));
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        char c;
        Selection encryptWhereArgs = encryptWhereArgs(str, strArr2);
        Cursor query = sQLiteDatabase.query("cloud_account", strArr, encryptWhereArgs.getClause(), encryptWhereArgs.getArgs(), str2, null, str3);
        if (query != null) {
            String[] columnNames = query.getColumnNames();
            MatrixCursor matrixCursor = new MatrixCursor(columnNames);
            try {
                if (!query.moveToFirst()) {
                    query.close();
                    return matrixCursor;
                }
                do {
                    int length = columnNames.length;
                    Object[] objArr = new Object[length];
                    for (int i = 0; i < length; i++) {
                        int columnIndex = query.getColumnIndex(columnNames[i]);
                        String str4 = columnNames[i];
                        switch (str4.hashCode()) {
                            case -1849187859:
                                if (str4.equals(MusicInfoStore.CloudAccounts.Columns.SYNC_STATE)) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1724763419:
                                if (str4.equals(MusicInfoStore.CloudAccounts.Columns.SERVICE_ID)) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1480346608:
                                if (str4.equals("_count")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 94650:
                                if (str4.equals("_id")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 3373707:
                                if (str4.equals("name")) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 109757585:
                                if (str4.equals(MusicInfoStore.CloudAccounts.Columns.STATE)) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1515765865:
                                if (str4.equals(MusicInfoStore.CloudAccounts.Columns.LAST_SYNC_DATE)) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                objArr[i] = Integer.valueOf(query.getInt(columnIndex));
                                break;
                            case 5:
                                objArr[i] = Long.valueOf(query.getLong(columnIndex));
                                break;
                            case 6:
                                String string = query.getString(columnIndex);
                                if (MusicInfoStore.CloudAccounts.ENCRYPTED_COLUMNS.contains(columnNames[i])) {
                                    string = EncryptionUtils.getInstance().decryptIfNeeded(string);
                                }
                                objArr[i] = string;
                                break;
                        }
                    }
                    matrixCursor.addRow(objArr);
                } while (query.moveToNext());
                query.close();
                return matrixCursor;
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int update(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String str, String[] strArr) {
        ContentValues encryptContentValues = encryptContentValues(contentValues);
        Selection encryptWhereArgs = encryptWhereArgs(str, strArr);
        return sQLiteDatabase.updateWithOnConflict("cloud_account", encryptContentValues, encryptWhereArgs.getClause(), encryptWhereArgs.getArgs(), 5);
    }

    private static boolean validateArguments(String str, String[] strArr) {
        if (str == null || !(strArr == null || strArr.length == 0)) {
            if (str != null || strArr == null || strArr.length <= 0) {
                if (str == null && (strArr == null || strArr.length == 0)) {
                    return true;
                }
                int length = str != null ? str.length() : 0;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if ("=".equals(String.valueOf(str.charAt(i2)))) {
                        i++;
                    }
                }
                return i == strArr.length;
            }
            return false;
        }
        return false;
    }
}
