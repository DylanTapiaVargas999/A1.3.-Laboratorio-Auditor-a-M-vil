package com.sonyericsson.music.delete;

import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.RetainManager;
import com.sonyericsson.music.ThemedActivity;
import com.sonyericsson.music.common.FolderActions;
import com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.delete.DeleteDialog;
import com.sonyericsson.music.delete.DeleteUtils;
import com.sonyericsson.music.delete.LaunchSdcardAccessDialog;
import com.sonyericsson.music.delete.PrepareDeletionTask;
import com.sonymobile.music.common.FragmentUtil;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.io.File;
import java.util.List;
/* loaded from: classes.dex */
public class DeleteActivity extends ThemedActivity implements DeleteDialog.ConfirmationListener, LaunchSdcardAccessDialog.ConfirmationListener, ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener {
    private static final String COLON = "%3A";
    private static final int DELETE_PERMISSION_REQUEST_CODE = 123;
    private static final int DELETE_PERMISSION_REQUEST_CODE_FROM_Q = 124;
    private static final int DELETE_PERMISSION_REQUEST_CODE_FROM_R = 125;
    private static final int EXTERNAL_STORAGE_PATH_ROOT_DEPTH = 3;
    private static final String FOLDER_ID = "folder_id";
    private static final String ROOT = "root";
    private static final String TITLE = "title";
    private static final String TREE = "tree";
    private List<DeleteUtils.DeleteFile> mDeleteFiles;
    private Uri mDeleteUri;
    private String mFolderId;
    private boolean mLaunchedDirectoryAccessDlg;
    private boolean mLaunchedSdcardAccessDlg;
    private PrepareDeletionTask mPrepareDeletionTask;
    private Uri mRootUri;
    private int mSdcardAccessDialogType;
    private boolean mShouldShowRetryDialog;
    private boolean mShowingDeleteDialog;
    private List<StorageVolume> mStorageVolumes;
    private String mTitle;
    private static final String RETAIN_KEY_PREPARE_TASK = DeleteActivity.class.getName() + "_prepare_delete_key";
    private static final String RETAIN_KEY_DELETE_DATA = DeleteActivity.class.getName() + "_delete_data_key";

    /* loaded from: classes.dex */
    private static class RetainData {
        final List<DeleteUtils.DeleteFile> mDeleteFiles;
        final boolean mLaunchedDirectoryAccessDlg;
        final boolean mLaunchedSdcardAccessDlg;
        final int mSdcardAccessDialogType;
        final boolean mShowingDeleteDialog;
        final List<StorageVolume> mStorageVolumes;

        RetainData(List<DeleteUtils.DeleteFile> list, List<StorageVolume> list2, boolean z, boolean z2, boolean z3, int i) {
            this.mDeleteFiles = list;
            this.mStorageVolumes = list2;
            this.mShowingDeleteDialog = z;
            this.mLaunchedDirectoryAccessDlg = z2;
            this.mLaunchedSdcardAccessDlg = z3;
            this.mSdcardAccessDialogType = i;
        }
    }

    private void askForVolumeApproval() {
        Intent createAccessIntent;
        int i;
        StorageVolume storageVolume = this.mStorageVolumes.get(0);
        if (Build.VERSION.SDK_INT >= 29) {
            createAccessIntent = storageVolume.createOpenDocumentTreeIntent();
            this.mRootUri = (Uri) createAccessIntent.getExtras().get("android.provider.extra.INITIAL_URI");
            i = DELETE_PERMISSION_REQUEST_CODE_FROM_Q;
        } else {
            createAccessIntent = storageVolume.createAccessIntent(null);
            i = DELETE_PERMISSION_REQUEST_CODE;
        }
        startActivityForResult(createAccessIntent, i);
    }

    private Uri buildDocumentUri(Uri uri, String str) {
        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        String[] split = new File(str).getAbsolutePath().split(File.separator, 0);
        if (split.length < 3) {
            return null;
        }
        StringBuilder sb = new StringBuilder(GoogleAnalyticsConstants.EMPTY_LABEL);
        for (int i = 3; i < split.length; i++) {
            sb.append(Uri.encode(split[i]));
            if (i != split.length - 1) {
                sb.append(Uri.encode(File.separator));
            }
        }
        return Uri.parse(buildDocumentUriUsingTree + sb.toString());
    }

    private void completeWithDocumentUri(Uri uri) {
        List<DeleteUtils.DeleteFile> list = this.mDeleteFiles;
        if (list != null) {
            for (DeleteUtils.DeleteFile deleteFile : list) {
                if (!deleteFile.mIsPrimaryStorage) {
                    deleteFile.setDocumentFileUri(buildDocumentUri(uri, deleteFile.mPath));
                }
            }
        }
    }

    public static Intent createDeleteAlbumIntent(Context context, String str, Uri uri) {
        return createDeleteIntent(context, str, uri, null);
    }

    public static Intent createDeleteArtistIntent(Context context, String str, Uri uri) {
        return createDeleteIntent(context, str, uri, null);
    }

    public static Intent createDeleteFolderTrackIntent(Context context, String str, Uri uri, String str2) {
        return createDeleteIntent(context, str, uri, str2);
    }

    private static Intent createDeleteIntent(Context context, String str, Uri uri, String str2) {
        if (uri != null) {
            Intent intent = new Intent();
            intent.setClass(context, DeleteActivity.class);
            intent.setData(uri);
            intent.putExtra("title", str);
            intent.putExtra(FOLDER_ID, str2);
            return intent;
        }
        throw new IllegalArgumentException("Uri is not allowed to be null");
    }

    public static Intent createDeleteTrackIntent(Context context, String str, Uri uri) {
        return createDeleteIntent(context, str, uri, null);
    }

    private void deleteTracks() {
        List<DeleteUtils.DeleteFile> list = this.mDeleteFiles;
        if (list == null || list.isEmpty()) {
            return;
        }
        new DeleteTask(this, this.mDeleteFiles, this.mTitle, isSingleItem(), this.mFolderId).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    private String getReplacedRootUri() {
        Uri uri = this.mRootUri;
        if (uri != null) {
            String replace = uri.toString().replace("root", TREE);
            return replace + COLON;
        }
        return GoogleAnalyticsConstants.EMPTY_LABEL;
    }

    private boolean hasExternalStorageContent() {
        List<StorageVolume> list = this.mStorageVolumes;
        return (list == null || list.isEmpty()) ? false : true;
    }

    private boolean isSdcardAccessAllowed() {
        String uuid = this.mStorageVolumes.get(0).getUuid();
        if (uuid != null) {
            List<UriPermission> persistedUriPermissions = getContentResolver().getPersistedUriPermissions();
            if (persistedUriPermissions.isEmpty()) {
                return false;
            }
            for (UriPermission uriPermission : persistedUriPermissions) {
                Uri uri = uriPermission.getUri();
                String uri2 = uri.toString();
                if (uri2.endsWith(uuid + COLON)) {
                    this.mRootUri = uri;
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean isSingleItem() {
        return MediaStoreUriMatcher.getUriType(this.mDeleteUri) == 3;
    }

    private void recoverDeleteDialog() {
        DeleteDialog find = DeleteDialog.find(this);
        if (find == null) {
            showDeleteDialog(this.mTitle, this.mDeleteUri);
        } else {
            find.setListener(this);
        }
    }

    private boolean showDeleteDialog(String str, Uri uri) {
        if (FragmentUtil.isFragmentTransactionAllowed((FragmentActivity) this) && uri != null && PermissionUtils.isStoragePermissionGranted(this)) {
            DeleteDialog.show(this, str, false, this);
            return true;
        }
        return false;
    }

    private boolean showLaunchDirectoryAccessDialog() {
        if (FragmentUtil.isFragmentTransactionAllowed((FragmentActivity) this)) {
            LaunchDirectoryAccessDialog.show(this);
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        int i3;
        switch (i) {
            case DELETE_PERMISSION_REQUEST_CODE /* 123 */:
                if (i2 == -1) {
                    if (intent != null) {
                        Uri data = intent.getData();
                        completeWithDocumentUri(data);
                        getContentResolver().takePersistableUriPermission(data, intent.getFlags() & 2);
                        if (!showDeleteDialog(this.mTitle, this.mDeleteUri)) {
                            finish();
                        }
                        this.mShowingDeleteDialog = true;
                        return;
                    }
                } else if (showLaunchDirectoryAccessDialog()) {
                    this.mLaunchedDirectoryAccessDlg = true;
                    return;
                }
                break;
            case DELETE_PERMISSION_REQUEST_CODE_FROM_Q /* 124 */:
                if (intent != null) {
                    Uri data2 = intent.getData();
                    if (!getReplacedRootUri().equals(data2.toString())) {
                        this.mShouldShowRetryDialog = true;
                        return;
                    }
                    completeWithDocumentUri(data2);
                    getContentResolver().takePersistableUriPermission(data2, intent.getFlags() & 2);
                    List<DeleteUtils.DeleteFile> list = this.mDeleteFiles;
                    if (list != null && !list.isEmpty()) {
                        deleteTracks();
                        break;
                    }
                }
                break;
            case DELETE_PERMISSION_REQUEST_CODE_FROM_R /* 125 */:
                if (i2 == -1) {
                    String str = this.mFolderId;
                    if (str != null) {
                        FolderActions.refreshFolderArts(this, str, true);
                    }
                    i3 = R.string.toast_deleted;
                } else {
                    i3 = R.string.music_delete_failed_one_or_many;
                }
                MusicToast.show(this, getString(i3), 1);
                break;
        }
        finish();
    }

    @Override // com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.mDeleteUri = intent.getData();
        this.mTitle = intent.getStringExtra("title");
        this.mFolderId = intent.getStringExtra(FOLDER_ID);
        if (bundle == null) {
            PrepareDeletionTask prepareDeletionTask = new PrepareDeletionTask(this, this.mDeleteUri, RETAIN_KEY_PREPARE_TASK);
            this.mPrepareDeletionTask = prepareDeletionTask;
            prepareDeletionTask.setListener(this);
            this.mPrepareDeletionTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return;
        }
        RetainManager retainManager = RetainManager.getInstance();
        this.mPrepareDeletionTask = (PrepareDeletionTask) retainManager.remove(RETAIN_KEY_PREPARE_TASK);
        RetainData retainData = (RetainData) retainManager.remove(RETAIN_KEY_DELETE_DATA);
        PrepareDeletionTask prepareDeletionTask2 = this.mPrepareDeletionTask;
        if (prepareDeletionTask2 != null) {
            prepareDeletionTask2.setListener(this);
        } else if (retainData != null) {
            this.mDeleteFiles = retainData.mDeleteFiles;
            this.mStorageVolumes = retainData.mStorageVolumes;
            boolean z = retainData.mShowingDeleteDialog;
            this.mShowingDeleteDialog = z;
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                if (!z) {
                    boolean z2 = retainData.mLaunchedSdcardAccessDlg;
                    this.mLaunchedSdcardAccessDlg = z2;
                    this.mSdcardAccessDialogType = retainData.mSdcardAccessDialogType;
                    if (z2) {
                        LaunchSdcardAccessDialog find = LaunchSdcardAccessDialog.find(this);
                        if (find == null) {
                            LaunchSdcardAccessDialog.show(this, this.mSdcardAccessDialogType, this);
                            return;
                        } else {
                            find.setListener(this);
                            return;
                        }
                    }
                    return;
                }
            } else if (i == 28) {
                boolean z3 = retainData.mLaunchedDirectoryAccessDlg;
                this.mLaunchedDirectoryAccessDlg = z3;
                if (z3 || !z) {
                    return;
                }
            } else if (!z) {
                return;
            }
            recoverDeleteDialog();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
        if (r0.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
        deleteTracks();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        if (r0.isEmpty() == false) goto L35;
     */
    @Override // com.sonyericsson.music.delete.DeleteDialog.ConfirmationListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDeletionConfirmed() {
        /*
            r8 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L48
            androidx.collection.ArraySet r0 = new androidx.collection.ArraySet
            r0.<init>()
            java.util.List<com.sonyericsson.music.delete.DeleteUtils$DeleteFile> r1 = r8.mDeleteFiles
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            com.sonyericsson.music.delete.DeleteUtils$DeleteFile r2 = (com.sonyericsson.music.delete.DeleteUtils.DeleteFile) r2
            int r2 = r2.mId
            long r2 = (long) r2
            java.lang.String r4 = "external"
            android.net.Uri r2 = com.sonyericsson.music.delete.DeleteActivity$$ExternalSyntheticApiModelOutline1.m(r4, r2)
            if (r2 == 0) goto L11
            r0.add(r2)
            goto L11
        L2c:
            android.content.ContentResolver r1 = r8.getContentResolver()
            android.app.PendingIntent r0 = com.sonyericsson.music.delete.DeleteActivity$$ExternalSyntheticApiModelOutline2.m(r1, r0)
            android.content.IntentSender r2 = r0.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L43
            r6 = 0
            r7 = 0
            r3 = 125(0x7d, float:1.75E-43)
            r4 = 0
            r5 = 0
            r1 = r8
            r1.startIntentSenderForResult(r2, r3, r4, r5, r6, r7)     // Catch: android.content.IntentSender.SendIntentException -> L43
            goto L85
        L43:
            r0 = move-exception
            r0.printStackTrace()
            goto L85
        L48:
            r1 = 29
            if (r0 < r1) goto L7a
            boolean r0 = r8.hasExternalStorageContent()
            if (r0 == 0) goto L7a
            r0 = 0
            r8.mShowingDeleteDialog = r0
            boolean r0 = r8.isSdcardAccessAllowed()
            if (r0 != 0) goto L64
            r0 = 1
            r8.mSdcardAccessDialogType = r0
            com.sonyericsson.music.delete.LaunchSdcardAccessDialog.show(r8, r0, r8)
            r8.mLaunchedSdcardAccessDlg = r0
            goto L85
        L64:
            android.net.Uri r0 = r8.mRootUri
            r8.completeWithDocumentUri(r0)
            java.util.List<com.sonyericsson.music.delete.DeleteUtils$DeleteFile> r0 = r8.mDeleteFiles
            if (r0 == 0) goto L76
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L76
        L73:
            r8.deleteTracks()
        L76:
            r8.finish()
            goto L85
        L7a:
            java.util.List<com.sonyericsson.music.delete.DeleteUtils$DeleteFile> r0 = r8.mDeleteFiles
            if (r0 == 0) goto L76
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L76
            goto L73
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.delete.DeleteActivity.onDeletionConfirmed():void");
    }

    @Override // com.sonyericsson.music.delete.DeleteDialog.ConfirmationListener
    public void onDeletionDenied() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            RetainManager retainManager = RetainManager.getInstance();
            retainManager.remove(RETAIN_KEY_DELETE_DATA);
            PrepareDeletionTask prepareDeletionTask = (PrepareDeletionTask) retainManager.remove(RETAIN_KEY_PREPARE_TASK);
            if (prepareDeletionTask != null) {
                prepareDeletionTask.setListener(null);
                prepareDeletionTask.cancel(true);
            }
        }
    }

    @Override // com.sonyericsson.music.delete.LaunchSdcardAccessDialog.ConfirmationListener
    public void onLaunchingSdcardAccessCanceled() {
        finish();
    }

    @Override // com.sonyericsson.music.delete.LaunchSdcardAccessDialog.ConfirmationListener
    public void onLaunchingSdcardAccessConfirmed() {
        askForVolumeApproval();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.mPrepareDeletionTask != null) {
            RetainManager.getInstance().put(RETAIN_KEY_PREPARE_TASK, this.mPrepareDeletionTask);
            this.mPrepareDeletionTask.setListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.mPrepareDeletionTask == null) {
            this.mPrepareDeletionTask = (PrepareDeletionTask) RetainManager.getInstance().get(RETAIN_KEY_PREPARE_TASK);
        }
        PrepareDeletionTask prepareDeletionTask = this.mPrepareDeletionTask;
        if (prepareDeletionTask != null) {
            prepareDeletionTask.setListener(this);
        }
        if (this.mShouldShowRetryDialog) {
            this.mShouldShowRetryDialog = false;
            this.mSdcardAccessDialogType = 2;
            LaunchSdcardAccessDialog.show(this, 2, this);
            this.mLaunchedSdcardAccessDlg = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        RetainManager.getInstance().put(RETAIN_KEY_DELETE_DATA, new RetainData(this.mDeleteFiles, this.mStorageVolumes, this.mShowingDeleteDialog, this.mLaunchedDirectoryAccessDlg, this.mLaunchedSdcardAccessDlg, this.mSdcardAccessDialogType));
    }

    @Override // com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener
    public void onTaskDone(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask, Object obj) {
        this.mPrepareDeletionTask.setListener(null);
        this.mPrepareDeletionTask = null;
        PrepareDeletionTask.PreparedData preparedData = (PrepareDeletionTask.PreparedData) obj;
        if (preparedData != null) {
            this.mStorageVolumes = preparedData.mStorageVolumes;
            List<DeleteUtils.DeleteFile> list = preparedData.mDeleteFiles;
            this.mDeleteFiles = list;
            if (list != null && !list.isEmpty()) {
                if (Build.VERSION.SDK_INT == 28 && hasExternalStorageContent()) {
                    askForVolumeApproval();
                    return;
                }
                if (!showDeleteDialog(this.mTitle, this.mDeleteUri)) {
                    finish();
                }
                this.mShowingDeleteDialog = true;
                return;
            }
        }
        finish();
    }

    @Override // com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener
    public void onTaskPreExecute(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask) {
    }

    @Override // com.sonyericsson.music.ThemedActivity
    protected ThemedActivity.Theme provideTheme() {
        return ThemedActivity.Theme.DEFAULT_TRANSPARENT;
    }
}
