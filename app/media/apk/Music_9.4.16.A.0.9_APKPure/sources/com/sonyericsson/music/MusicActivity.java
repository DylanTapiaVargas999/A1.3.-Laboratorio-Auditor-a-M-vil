package com.sonyericsson.music;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.collection.ArraySet;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.mediarouter.app.MediaRouteActionProvider;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import androidx.preference.PreferenceManager;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.Wearable;
import com.sonyericsson.music.MusicApplication;
import com.sonyericsson.music.ViewRequestController;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.authentication.GoogleAccount;
import com.sonyericsson.music.authentication.GoogleSignIn;
import com.sonyericsson.music.authentication.GoogleSignInSignOutActivity;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.ApiAvailabilityManager;
import com.sonyericsson.music.common.AvailabilityUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.DrmUtilsImpl;
import com.sonyericsson.music.common.DrmUtilsStub;
import com.sonyericsson.music.common.GooglePlayServices;
import com.sonyericsson.music.common.IntentConstants;
import com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask;
import com.sonyericsson.music.common.MediaRouterUtils;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.PermissionListener;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.RefreshPlaylistArtWorker;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.common.ToDoWhenFragmentAllowedTask;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.datacollection.dataplatform.DataPlatformUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonyericsson.music.dialogs.GooglePlayServicesActionDialog;
import com.sonyericsson.music.dialogs.LoadingDialog;
import com.sonyericsson.music.dialogs.PermissionsHowToEnableDialog;
import com.sonyericsson.music.dialogs.ShowHowToEnablePermissionDlg;
import com.sonyericsson.music.landingpage.LandingPageFragment;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.GoogleDriveFragment;
import com.sonyericsson.music.like.model.MusicLikeDatabaseHelper;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.MusicInfoService;
import com.sonyericsson.music.metadata.UpdateMusicInfo;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment;
import com.sonyericsson.music.playbackcontrol.InternalPlaybackControlStateIntents;
import com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.player.PlayerState;
import com.sonyericsson.music.player.PlayerStateListener;
import com.sonyericsson.music.playlist.PlaylistAsyncTask;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonyericsson.music.playqueue.provider.PlayqueueProvider;
import com.sonyericsson.music.proxyservice.aidl.IMediaPlayback;
import com.sonyericsson.music.ui.BackgroundColorDrawable;
import com.sonyericsson.music.ui.ShadowingToolbar;
import com.sonymobile.music.common.FragmentUtil;
import com.sonymobile.music.common.ThreadingUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class MusicActivity extends ThemedActivity implements AsyncTaskWorker, ToDoWhenFragmentAllowedTask.FragmentAllowedLatchHandler, ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener, MusicApplication.ConfigFetchCompleteListener, SharedPreferences.OnSharedPreferenceChangeListener {
    private static final String ACCOUNT_CLEANUP_TASK_RETAIN_KEY = "account_cleanup_task_retain_key";
    private static final int BATCH_REQUEST = 3;
    private static final String COLD_START_PLAYBACK_PERFORMANCE_INTENT_ACTION = "com.sonyericsson.music.COLD_PLAYBACK_PERFORMANCE";
    public static final int EDIT_MUSIC_INFO_REQUEST = 6;
    private static final int GOOGLE_PLAY_SERVICES_ACTION_DLG_REQUEST = 1;
    private static final int GOOGLE_SIGN_IN_INTRO_REQUEST = 4;
    public static final String INTENT_EXTRA_LAUNCH_PLAYER = "launch_player";
    private static final long PENDING_ART_DELAY = 50;
    private static final String PERMISSION_DLG_SHOWN_RETAIN_KEY = "permission_dlg_key_shown_key";
    private static final int PERMISSION_REQUEST = 2;
    private static final int PLAYLIST_MODIFY_USER_PERMISSION_REQUEST = 5;
    private static final int PLAYON_LOADING_DLG_TIMEOUT = 20000;
    private static final int SETTINGS_REQUEST = 0;
    private static long sOnCreateTime;
    private static long sPlaybackTime;
    private boolean isMLCVariant;
    private ListenerBasedRetainedAsyncTask mAccountCleanupTask;
    boolean mAllowSelectRoute;
    ArtDecoder mArtDecoder;
    BackgroundColorDrawable mBackgroundColorDrawable;
    boolean mConnectingToDlna;
    boolean mDisableCastButtonVisibilityUpdate;
    private boolean mGooglePlayServicesCheckErrorHandled;
    Handler mHandler;
    private boolean mHasServiceBinder;
    private boolean mIsLandingPageToBeShown;
    private IMediaPlayback mMediaPlayback;
    boolean mMediaPlaybackReceiverRegistered;
    private MediaRouter.Callback mMediaRouteCallback;
    MenuItem mMediaRouteMenuItem;
    private MediaRouteSelector mMediaRouteSelector;
    private MediaRouter mMediaRouter;
    private MusicFragmentManager mMusicFragmentManager;
    private MusicInfoEditListener mMusicInfoEditListener;
    NavigationDrawerFragment mNavigationDrawerFragment;
    private AlertDialog mNoticeDialog;
    private NowPlayingUpdater mNowPlayingUpdater;
    private Runnable mPendingArtRunnable;
    boolean mPerformanceMeasurementReceiverRegistered;
    private BroadcastReceiver mPermissionAllowedReceiver;
    private boolean mPermissionsDialogShown;
    private Object mPlaylistTaskData;
    private int mStoragePermissionGrantResult;
    private Toast mToast;
    private ToolbarControl mToolbarControl;
    private static final String DLNA_CONNECTION_RETAIN_KEY = MusicActivity.class.getSimpleName() + "_dlnaConnection";
    private static final String LANDING_PAGE_TO_BE_SHOWN_KEY = MusicActivity.class.getSimpleName() + "_LandingPageToBeShown";
    private static final String GOOGLE_PLAY_SERVICES_CHECK_ERROR_HANDLED_RETAIN_KEY = MusicActivity.class.getSimpleName() + "_googlePlayServicesCheckErrorHandled";
    private static final String PLAYER_LAUNCHED_KEY = MusicActivity.class.getSimpleName() + "_player_launch_mode";
    private static final String LAUNCHED_PLAYER_BY_CONTENT_URI = MusicActivity.class.getSimpleName() + "_launched_player_by_uri";
    private boolean mIsLaunchPlayerByContentURI = false;
    private boolean mLaunchIntoPlayerMode = false;
    final List<MediaServiceConnection> mServiceConnectionListeners = new ArrayList();
    private final List<PermissionListener> mPermissionListeners = new ArrayList();
    private final AtomicReference<DrmUtils> mDrmUtils = new AtomicReference<>();
    boolean mVisible = false;
    private final List<CountDownLatch> mFragmentTransactionAllowedLatches = new ArrayList();
    boolean mIsInternalPlaybackListenerRegistered = false;
    private boolean mIsAudioListenerRegistered = false;
    private ToDoWhenFragmentAllowedTask mOpenPlayerTask = null;
    private ArtistInfoNotifier mArtistInfoNotifier = null;
    private Runnable mAccountCleanupRunnable = new Runnable() { // from class: com.sonyericsson.music.MusicActivity.1
        @Override // java.lang.Runnable
        public void run() {
            if (!MusicUtils.mlcUserNotAllowedReadAudio(MusicActivity.this) && MusicActivity.this.mAccountCleanupTask == null) {
                MusicActivity musicActivity = MusicActivity.this;
                musicActivity.mAccountCleanupTask = GoogleAccount.accountCleanup(musicActivity, MusicActivity.ACCOUNT_CLEANUP_TASK_RETAIN_KEY);
                MusicActivity.this.mAccountCleanupTask.setListener(MusicActivity.this);
            }
        }
    };
    private final OnBackPressedCallback mOnBackPressedCallback = new OnBackPressedCallback(true) { // from class: com.sonyericsson.music.MusicActivity.2
        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            MusicActivity.this.onBackPressedInner(BackSource.KEYCODE);
        }
    };
    private final NavigationDrawerFragment.MenuLoadedListener mMenuLoadedListener = new NavigationDrawerFragment.MenuLoadedListener() { // from class: com.sonyericsson.music.MusicActivity.3
        @Override // com.sonyericsson.music.navigationdrawer.NavigationDrawerFragment.MenuLoadedListener
        public void onStaticItemsLoaded() {
            MusicActivity.this.mNavigationDrawerFragment.removeMenuLoadedListener(this);
            if (MusicActivity.this.mEnqueueLandingPageLoad) {
                MusicActivity.this.mEnqueueLandingPageLoad = false;
                MusicActivity.this.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MusicActivity.this.tryToShowInitialPage();
                    }
                });
            }
        }
    };
    Intent mLaunchIntent = null;
    private final ServiceConnection mServiceConnection = new AnonymousClass4();
    private final BroadcastReceiver mMediaPlaybackListener = new BroadcastReceiver() { // from class: com.sonyericsson.music.MusicActivity.5
        private void showErrorToast(int i, String str) {
            if (str != null) {
                MusicActivity.this.showToastOnUiThread(str, 0);
            } else {
                MusicActivity.this.showToastOnUiThread(MusicUtils.getErrorText(i), 0);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (MusicActivity.this.mMediaPlaybackReceiverRegistered) {
                String action = intent.getAction();
                if (action.equals(PlaybackControlStateIntents.getTrackPreparedIntent(context)) || action.equals(PlaybackControlStateIntents.getTrackStartedIntent(context)) || action.equals(PlaybackControlStateIntents.getTrackSkippedIntent(context))) {
                    MusicActivity musicActivity = MusicActivity.this;
                    musicActivity.mHandler.removeCallbacks(musicActivity.mRemoveDlnaLoadingDlg);
                    MusicActivity.this.getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
                    MusicActivity.this.mConnectingToDlna = false;
                    action.equals(PlaybackControlStateIntents.getTrackStartedIntent(context));
                } else if (action.equals(PlaybackControlStateIntents.getBufferingUpdatedIntent(context))) {
                    MusicActivity.this.showDLNALoadingDlg();
                } else if (action.equals(PlaybackControlStateIntents.getPlaybackErrorIntent(context))) {
                    int intExtra = intent.getIntExtra("ERROR_CODE", -1);
                    MusicActivity.this.getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
                    if (MusicActivity.this.isFragmentTransactionAllowed()) {
                        String stringExtra = intent.getStringExtra(PlaybackControlStateIntents.EXTRA_ERROR_MESSAGE);
                        String stringExtra2 = intent.getStringExtra(PlaybackControlStateIntents.EXTRA_ERROR_TITLE);
                        if (intent.getBooleanExtra(PlaybackControlStateIntents.EXTRA_ERROR_PLAYING, true)) {
                            if (stringExtra2 != null && stringExtra != null) {
                                showErrorToast(intExtra, stringExtra2.concat("\n").concat(stringExtra));
                                return;
                            }
                        } else if (intExtra != 10 && intExtra != 60) {
                            return;
                        }
                        showErrorToast(intExtra, stringExtra);
                    }
                }
            }
        }
    };
    private final BroadcastReceiver mPerformanceMeasurementListener = new BroadcastReceiver() { // from class: com.sonyericsson.music.MusicActivity.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (MusicActivity.this.mPerformanceMeasurementReceiverRegistered) {
                intent.getAction().equals(MusicActivity.COLD_START_PLAYBACK_PERFORMANCE_INTENT_ACTION);
            }
        }
    };
    private final PlayerStateListener mPlayerStateListener = new PlayerStateListener.PlayerStateAdapter() { // from class: com.sonyericsson.music.MusicActivity.7
        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onRouteIdChanged(PlayerState playerState) {
            super.onRouteIdChanged(playerState);
            MusicActivity.this.updateMediaRouterSelectRoute();
        }
    };
    private final BroadcastReceiver mInternalPlaybackServiceListener = new BroadcastReceiver() { // from class: com.sonyericsson.music.MusicActivity.8
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (MusicActivity.this.mIsInternalPlaybackListenerRegistered && InternalPlaybackControlStateIntents.ENQUEUED_INTENT.equals(intent.getAction())) {
                MusicUtils.showEnqueueToast(context, intent.getIntExtra(InternalPlaybackControlStateIntents.EXTRA_ENQUEUED_TYPE, -1));
            }
        }
    };
    private final HandlerThread mHandlerThread = new HandlerThread("MusicActivity:Worker");
    final Runnable mRemoveDlnaLoadingDlg = new Runnable() { // from class: com.sonyericsson.music.MusicActivity.9
        @Override // java.lang.Runnable
        public void run() {
            MusicActivity.this.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.9.1
                @Override // java.lang.Runnable
                public void run() {
                    MusicActivity musicActivity = MusicActivity.this;
                    if (musicActivity.mConnectingToDlna && musicActivity.isFragmentTransactionAllowed()) {
                        MusicActivity.this.getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
                    }
                    MusicActivity.this.mConnectingToDlna = false;
                }
            });
        }
    };
    private final BroadcastReceiver mClearAudioPlusListener = new BroadcastReceiver() { // from class: com.sonyericsson.music.MusicActivity.10
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.sonymobile.audioeffect.intent.action.CLEARAUDIO_PLUS_STATUS".equals(intent.getAction())) {
                boolean z = intent.getIntExtra("com.sonymobile.audioeffect.intent.extra.CLEARAUDIO_PLUS_STATUS", 0) != 0;
                ActivityProcessPreferenceUtils.setClearAudioPlusEnabled(context, z);
                MusicActivity.this.getPlayerController().setClearAudioEnabled(z);
            }
        }
    };
    private List<ArtResetListener> mArtResetListeners = new ArrayList();
    private boolean mDelayStartupTasks = false;
    private List<StartupTask> mStartupTasks = new ArrayList();
    private boolean mEnqueueLandingPageLoad = false;

    /* renamed from: com.sonyericsson.music.MusicActivity$27  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass27 {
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

    /* renamed from: com.sonyericsson.music.MusicActivity$4  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass4 implements ServiceConnection {
        AnonymousClass4() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (MusicActivity.this.isFinishing()) {
                return;
            }
            try {
                MusicActivity.this.mMediaPlayback = IMediaPlayback.Stub.asInterface(iBinder);
                PlayerController playerController = MusicActivity.this.getPlayerController();
                playerController.setService(MusicActivity.this.mMediaPlayback);
                List<MediaServiceConnection> list = MusicActivity.this.mServiceConnectionListeners;
                if (list != null) {
                    for (MediaServiceConnection mediaServiceConnection : list) {
                        mediaServiceConnection.onMediaServiceConnected(playerController);
                    }
                }
                playerController.setClearAudioEnabled(ActivityProcessPreferenceUtils.isClearAudioPlusEnabled(MusicActivity.this));
                if (MusicActivity.this.mPermissionAllowedReceiver == null && MusicActivity.this.mStoragePermissionGrantResult == 0) {
                    MusicActivity.this.tryHandleIntent();
                }
                MusicActivity.this.mAllowSelectRoute = false;
                playerController.updateMediaRouteAndScan();
                playerController.loadPlayQueueIfEmpty();
                MusicActivity.this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MusicActivity.this.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.4.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MusicActivity musicActivity = MusicActivity.this;
                                musicActivity.mAllowSelectRoute = true;
                                musicActivity.updateMediaRouterSelectRoute();
                            }
                        });
                    }
                }, 2000L);
            } catch (RemoteException e) {
                Log.e(Constants.LOG_TAG, "Error in onServiceConnected: " + e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            List<MediaServiceConnection> list = MusicActivity.this.mServiceConnectionListeners;
            if (list != null) {
                for (MediaServiceConnection mediaServiceConnection : list) {
                    mediaServiceConnection.onMediaServiceDisconnected();
                }
            }
            MusicActivity musicActivity = MusicActivity.this;
            musicActivity.mAllowSelectRoute = false;
            try {
                musicActivity.getPlayerController().setService(null);
            } catch (IllegalStateException | NullPointerException unused) {
            }
            MusicActivity musicActivity2 = MusicActivity.this;
            if (!musicActivity2.mDisableCastButtonVisibilityUpdate) {
                musicActivity2.invalidateOptionsMenu();
            }
            MusicActivity.this.unregisterBroadCastReceiverMusicServiceIntents();
            MusicActivity.this.unregisterBroadCastReceiverPerformaceMeasurement();
            MusicActivity.this.mMediaPlayback = null;
        }
    }

    /* loaded from: classes.dex */
    public interface ArtResetListener {
        void onArtReset(boolean z, boolean z2);
    }

    /* loaded from: classes.dex */
    public enum BackSource {
        HOME,
        KEYCODE,
        SWIPE
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RestrictedApi"})
    /* loaded from: classes.dex */
    public class MediaRouterCallback extends MediaRouter.Callback {
        private MediaRouterCallback() {
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            super.onRouteAdded(mediaRouter, routeInfo);
            if (!MusicActivity.this.isFinishing() && routeInfo.matchesSelector(MusicActivity.this.mMediaRouteSelector)) {
                if (MusicActivity.this.mMediaRouter != null) {
                    CastGa.addDevice(MusicActivity.this.mMediaRouter, routeInfo);
                }
                MusicActivity musicActivity = MusicActivity.this;
                if (musicActivity.mDisableCastButtonVisibilityUpdate) {
                    return;
                }
                musicActivity.invalidateOptionsMenu();
            }
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            if (routeInfo.matchesSelector(MusicActivity.this.mMediaRouteSelector)) {
                MusicActivity musicActivity = MusicActivity.this;
                if (musicActivity.mDisableCastButtonVisibilityUpdate) {
                    return;
                }
                musicActivity.invalidateOptionsMenu();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
        @Override // androidx.mediarouter.media.MediaRouter.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onRouteSelected(androidx.mediarouter.media.MediaRouter r7, androidx.mediarouter.media.MediaRouter.RouteInfo r8) {
            /*
                r6 = this;
                com.sonyericsson.music.MusicActivity r7 = com.sonyericsson.music.MusicActivity.this
                com.sonyericsson.music.player.PlayerController r7 = r7.getPlayerController()
                com.sonyericsson.music.player.PlayerState r0 = r7.getPlayerState()
                com.sonyericsson.music.MusicActivity r1 = com.sonyericsson.music.MusicActivity.this
                boolean r1 = r1.isFinishing()
                if (r1 != 0) goto Lb1
                boolean r1 = r7.isServiceSet()
                if (r1 == 0) goto Lb1
                int r0 = r0.getRouteType()
                if (r0 == 0) goto Lb1
                com.sonyericsson.music.MusicActivity r0 = com.sonyericsson.music.MusicActivity.this
                boolean r1 = r0.mAllowSelectRoute
                if (r1 == 0) goto Lb1
                androidx.mediarouter.media.MediaRouter r0 = com.sonyericsson.music.MusicActivity.m143$$Nest$fgetmMediaRouter(r0)
                if (r0 != 0) goto L2c
                goto Lb1
            L2c:
                com.sonyericsson.music.MusicActivity r0 = com.sonyericsson.music.MusicActivity.this
                androidx.mediarouter.media.MediaRouteSelector r0 = com.sonyericsson.music.MusicActivity.m142$$Nest$fgetmMediaRouteSelector(r0)
                boolean r0 = r8.matchesSelector(r0)
                if (r0 == 0) goto Lb1
                com.sonyericsson.music.MusicActivity r0 = com.sonyericsson.music.MusicActivity.this
                androidx.mediarouter.media.MediaRouter r0 = com.sonyericsson.music.MusicActivity.m143$$Nest$fgetmMediaRouter(r0)
                int r0 = com.sonyericsson.music.common.MediaRouterUtils.getRouteType(r0, r8)
                r1 = 4
                r2 = 3
                if (r0 == r2) goto L4f
                if (r0 != r1) goto L49
                goto L4f
            L49:
                com.sonyericsson.music.MusicActivity r3 = com.sonyericsson.music.MusicActivity.this
                r3.setVolumeControlStream(r2)
                goto L56
            L4f:
                com.sonyericsson.music.MusicActivity r3 = com.sonyericsson.music.MusicActivity.this
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3.setVolumeControlStream(r4)
            L56:
                java.lang.String r3 = "cast_connect_charger_dialog"
                r4 = 0
                r5 = 1
                if (r0 != r1) goto L72
                com.sonyericsson.music.MusicActivity r1 = com.sonyericsson.music.MusicActivity.this
                boolean r1 = com.sonyericsson.music.common.ActivityProcessPreferenceUtils.isShowCastConnectChargerDlg(r1, r5)
                if (r1 == 0) goto L72
                com.sonyericsson.music.dialogs.CastConnectChargerDialog r0 = com.sonyericsson.music.dialogs.CastConnectChargerDialog.newInstance(r4)
            L68:
                com.sonyericsson.music.MusicActivity r1 = com.sonyericsson.music.MusicActivity.this
                androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
                r0.show(r1, r3)
                goto L81
            L72:
                if (r0 != r2) goto L81
                com.sonyericsson.music.MusicActivity r0 = com.sonyericsson.music.MusicActivity.this
                boolean r0 = com.sonyericsson.music.common.ActivityProcessPreferenceUtils.isShowCastConnectChargerDlg(r0, r4)
                if (r0 == 0) goto L81
                com.sonyericsson.music.dialogs.CastConnectChargerDialog r0 = com.sonyericsson.music.dialogs.CastConnectChargerDialog.newInstance(r5)
                goto L68
            L81:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                boolean r1 = r8.isGroup()
                if (r1 == 0) goto La6
                java.util.List r1 = r8.getMemberRoutes()
            L90:
                int r2 = r1.size()
                if (r4 >= r2) goto La6
                java.lang.Object r2 = r1.get(r4)
                androidx.mediarouter.media.MediaRouter$RouteInfo r2 = (androidx.mediarouter.media.MediaRouter.RouteInfo) r2
                java.lang.String r2 = r2.getId()
                r0.add(r2)
                int r4 = r4 + 1
                goto L90
            La6:
                android.os.Bundle r1 = r8.getExtras()
                java.lang.String r8 = r8.getId()
                r7.setMediaRoute(r1, r8, r0)
            Lb1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MusicActivity.MediaRouterCallback.onRouteSelected(androidx.mediarouter.media.MediaRouter, androidx.mediarouter.media.MediaRouter$RouteInfo):void");
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteUnselected(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        }
    }

    /* loaded from: classes.dex */
    public interface MusicInfoEditListener {
        void onMusicInfoEdit(boolean z);
    }

    /* loaded from: classes.dex */
    private static class OpenPlayerFragmentWhenAllowed extends ToDoWhenFragmentAllowedTask.ToDoWhenFragmentAllowed {
        private OpenPlayerFragmentWhenAllowed() {
        }

        @Override // com.sonyericsson.music.common.ToDoWhenFragmentAllowedTask.ToDoWhenFragmentAllowed
        public void run(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null || fragmentActivity.isFinishing()) {
                return;
            }
            MusicUtils.openPlayerFragment(fragmentActivity, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class StartupDrive extends AsyncTask<Void, Void, Boolean> {
        private final GoogleSignInSignOutActivity.LaunchAction mAction;
        private final WeakReference<MusicActivity> mActivity;

        StartupDrive(MusicActivity musicActivity, GoogleSignInSignOutActivity.LaunchAction launchAction) {
            this.mActivity = new WeakReference<>(musicActivity);
            this.mAction = launchAction;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Void... voidArr) {
            MusicActivity musicActivity = this.mActivity.get();
            return Boolean.valueOf(musicActivity != null ? GoogleSignIn.shouldShowIntroduction(musicActivity) : true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            MusicActivity musicActivity = this.mActivity.get();
            if (musicActivity == null || musicActivity.isFinishing()) {
                return;
            }
            if (bool.booleanValue()) {
                GoogleSignInSignOutActivity.startForResult(musicActivity, this.mAction, 4);
            } else {
                GoogleDriveFragment.open(musicActivity.getMusicFragmentManager());
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class StartupTask {
        public abstract void run(MusicActivity musicActivity);
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    private void addRetainedControllerFragments() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(new PlayerController(), PlayerController.TAG);
        beginTransaction.add(new IlluminationController(), IlluminationController.TAG);
        beginTransaction.commit();
        getSupportFragmentManager().executePendingTransactions();
    }

    private void checkAndPurgeMusicStoreDatabase() {
        final Context applicationContext = getApplicationContext();
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.24
            @Override // java.lang.Runnable
            public void run() {
                new UpdateMusicInfo(applicationContext).cleanUpUnusedArt();
            }
        }, 30000L);
    }

    private void clearMUFiles() {
        final Context applicationContext = getApplicationContext();
        if (ActivityProcessPreferenceUtils.isMUFilesCleared(applicationContext)) {
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.23
            @Override // java.lang.Runnable
            public void run() {
                Context context = applicationContext;
                if (context != null) {
                    MusicUtils.deleteMUFiles(context);
                    ActivityProcessPreferenceUtils.setMUFilesCleared(applicationContext);
                }
            }
        }, 5000L);
    }

    private void clearMusicLikeDB() {
        final Context applicationContext = getApplicationContext();
        if (ActivityProcessPreferenceUtils.isMusicLikeDBCleared(applicationContext)) {
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.21
            @Override // java.lang.Runnable
            public void run() {
                Context context = applicationContext;
                if (context != null) {
                    MusicLikeDatabaseHelper.deletMusicLikeDatabase(context);
                    ActivityProcessPreferenceUtils.setMusicLikeDBCleared(applicationContext);
                }
            }
        }, 5000L);
    }

    private void clearOldSharedPrefs() {
        final Context applicationContext = getApplicationContext();
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.20
            @Override // java.lang.Runnable
            public void run() {
                Context context = applicationContext;
                if (context != null) {
                    ActivityProcessPreferenceUtils.cleanupOfOldKeys(context);
                }
            }
        }, 5000L);
    }

    private void clearSunsetFiles() {
        final Context applicationContext = getApplicationContext();
        if (ActivityProcessPreferenceUtils.isSunsetFilesCleared(applicationContext)) {
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.22
            @Override // java.lang.Runnable
            public void run() {
                Context context = applicationContext;
                if (context != null) {
                    MusicUtils.deleteSunsetFiles(context);
                    ActivityProcessPreferenceUtils.setSunsetFilesCleared(applicationContext);
                }
            }
        }, 5000L);
    }

    private void clearWearData() {
        final Context applicationContext = getApplicationContext();
        this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.25
            private <T extends Result> T await(PendingResult pendingResult) {
                return (T) pendingResult.await(30L, TimeUnit.SECONDS);
            }

            @Override // java.lang.Runnable
            public void run() {
                DataItemBuffer dataItemBuffer;
                GoogleApiClient build = new GoogleApiClient.Builder(applicationContext).addApi(Wearable.API).build();
                if (!build.blockingConnect(30L, TimeUnit.SECONDS).isSuccess() || (dataItemBuffer = (DataItemBuffer) await(Wearable.DataApi.getDataItems(build))) == null) {
                    return;
                }
                Iterator it = dataItemBuffer.iterator();
                while (it.hasNext()) {
                    await(Wearable.DataApi.deleteDataItems(build, ((DataItem) it.next()).getUri()));
                }
                dataItemBuffer.release();
            }
        }, 35000L);
    }

    private Intent createLauncherIntent() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        return intent;
    }

    private void dismissGooglePlayServicesActionDlg(FragmentManager fragmentManager) {
        GooglePlayServicesActionDialog googlePlayServicesActionDialog = (GooglePlayServicesActionDialog) fragmentManager.findFragmentByTag(GooglePlayServicesActionDialog.TAG);
        if (googlePlayServicesActionDialog != null) {
            googlePlayServicesActionDialog.dismiss();
        }
    }

    private void doPermissionProtectedSetup() {
        ArrayList<String> arrayList = new ArrayList();
        int i = 0;
        this.mStoragePermissionGrantResult = 0;
        if (PermissionUtils.isStoragePermissionGranted(this)) {
            handleStoragePermissionResult(0, false);
        } else {
            this.mStoragePermissionGrantResult = -1;
            arrayList.add(PermissionUtils.getStoragePermissionString(true));
        }
        if (MusicUtils.SUPPORT_SDK_T_API && !PermissionUtils.isPostNotificationPermissionGranted(this)) {
            arrayList.add(PermissionUtils.POST_NOTIFICATION_PERMISSION);
        }
        if (arrayList.size() > 0) {
            String[] strArr = new String[arrayList.size()];
            for (String str : arrayList) {
                strArr[i] = str;
                i++;
            }
            getMusicFragmentManager().removeFragment(PermissionsHowToEnableDialog.TAG);
            this.mPermissionsDialogShown = true;
            ActivityCompat.requestPermissions(this, strArr, 2);
        }
    }

    private void handleGooglePlayServicesAvailability() {
        Pair<Long, Integer> googlePlayServicesCheck = ActivityProcessPreferenceUtils.getGooglePlayServicesCheck(this);
        int availability = GooglePlayServices.getAvailability(this);
        if (availability != ((Integer) googlePlayServicesCheck.second).intValue()) {
            this.mGooglePlayServicesCheckErrorHandled = false;
            ActivityProcessPreferenceUtils.setGooglePlayServicesCheck(this, 0L, availability);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (availability == 13) {
            ActivityProcessPreferenceUtils.setGooglePlayServicesCheck(this, -1L, availability);
        } else if (availability == 0) {
            initMediaRouter();
            dismissGooglePlayServicesActionDlg(supportFragmentManager);
            ActivityProcessPreferenceUtils.setGooglePlayServicesCheck(this, -1L, availability);
        } else if (this.mGooglePlayServicesCheckErrorHandled) {
        } else {
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
            if (googleApiAvailability.isUserResolvableError(availability)) {
                if (((Long) ActivityProcessPreferenceUtils.getGooglePlayServicesCheck(this).first).longValue() == 0) {
                    dismissGooglePlayServicesActionDlg(supportFragmentManager);
                    GooglePlayServicesActionDialog.newInstance(availability, 1).show(supportFragmentManager, GooglePlayServicesActionDialog.TAG);
                    ActivityProcessPreferenceUtils.setGooglePlayServicesCheck(this, System.currentTimeMillis(), availability);
                } else {
                    googleApiAvailability.showErrorNotification(this, availability);
                }
            }
            this.mGooglePlayServicesCheckErrorHandled = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
        r6.mStoragePermissionGrantResult = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
        if (r7 != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002a, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002c, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002d, code lost:
        if (r0 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002f, code lost:
        com.sonyericsson.music.proxyservice.AnalyticsService.sendAnalytics(r6);
        r3 = com.sonyericsson.music.common.MusicUtils.SUPPORT_SDK_R_API;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
        if (r3 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0036, code lost:
        com.sonyericsson.music.metadata.MusicInfoService.startMediaStoreDataSync(r6, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0039, code lost:
        com.sonyericsson.music.metadata.MusicInfoService.startPlaylistSync(r6);
        com.sonyericsson.music.metadata.MusicInfoService.startHighResContainersSync(r6);
        getPlayerController().loadPlayQueueIfEmpty();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
        if (r3 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
        r6.mHandler.postDelayed(new com.sonyericsson.music.MusicActivity.AnonymousClass13(r6), 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
        r8 = r6.mPermissionListeners.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
        if (r8.hasNext() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
        r8.next().onStoragePermissionChanged(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean handleStoragePermissionResult(int r7, boolean r8) {
        /*
            r6 = this;
            boolean r0 = com.sonyericsson.music.common.AvailabilityUtils.isCtaPackageInstalled(r6)
            r1 = 1
            if (r0 == 0) goto Lc
            boolean r0 = com.sonyericsson.music.common.ActivityProcessPreferenceUtils.isCtaCtaReadAudioAllowed(r6)
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r2 = 0
            if (r0 != 0) goto L15
            if (r7 != 0) goto L13
            goto L14
        L13:
            r1 = r2
        L14:
            return r1
        L15:
            boolean r3 = com.sonyericsson.music.common.PermissionUtils.isDataTrafficWarningRequired(r6)
            if (r3 == 0) goto L22
            int r3 = r6.mStoragePermissionGrantResult
            if (r7 != r3) goto L26
            if (r0 == 0) goto L6a
            goto L26
        L22:
            int r0 = r6.mStoragePermissionGrantResult
            if (r7 == r0) goto L6a
        L26:
            r6.mStoragePermissionGrantResult = r7
            if (r7 != 0) goto L2c
            r0 = r1
            goto L2d
        L2c:
            r0 = r2
        L2d:
            if (r0 == 0) goto L54
            com.sonyericsson.music.proxyservice.AnalyticsService.sendAnalytics(r6)
            boolean r3 = com.sonyericsson.music.common.MusicUtils.SUPPORT_SDK_R_API
            if (r3 == 0) goto L39
            com.sonyericsson.music.metadata.MusicInfoService.startMediaStoreDataSync(r6, r8)
        L39:
            com.sonyericsson.music.metadata.MusicInfoService.startPlaylistSync(r6)
            com.sonyericsson.music.metadata.MusicInfoService.startHighResContainersSync(r6)
            com.sonyericsson.music.player.PlayerController r8 = r6.getPlayerController()
            r8.loadPlayQueueIfEmpty()
            if (r3 == 0) goto L54
            android.os.Handler r8 = r6.mHandler
            com.sonyericsson.music.MusicActivity$13 r3 = new com.sonyericsson.music.MusicActivity$13
            r3.<init>()
            r4 = 1000(0x3e8, double:4.94E-321)
            r8.postDelayed(r3, r4)
        L54:
            java.util.List<com.sonyericsson.music.common.PermissionListener> r8 = r6.mPermissionListeners
            java.util.Iterator r8 = r8.iterator()
        L5a:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L6a
            java.lang.Object r3 = r8.next()
            com.sonyericsson.music.common.PermissionListener r3 = (com.sonyericsson.music.common.PermissionListener) r3
            r3.onStoragePermissionChanged(r0)
            goto L5a
        L6a:
            if (r7 != 0) goto L6d
            goto L6e
        L6d:
            r1 = r2
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MusicActivity.handleStoragePermissionResult(int, boolean):boolean");
    }

    private void initBackground() {
        BackgroundColorDrawable backgroundColorDrawable = new BackgroundColorDrawable();
        this.mBackgroundColorDrawable = backgroundColorDrawable;
        backgroundColorDrawable.setColor(ThemeColor.window(this));
        findViewById(R.id.content_group).setBackground(this.mBackgroundColorDrawable);
    }

    private void initDrmUtils() {
        this.mDrmUtils.set(new DrmUtilsStub());
        new Thread() { // from class: com.sonyericsson.music.MusicActivity.16
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                MusicActivity.this.mDrmUtils.set(new DrmUtilsImpl(MusicActivity.this.getApplicationContext()));
            }
        }.start();
    }

    private void initMediaRouter() {
        if (this.mMediaRouter == null) {
            this.mMediaRouter = MediaRouter.getInstance(this);
            this.mMediaRouteSelector = MediaRouterUtils.buildSelector(this);
            this.mMediaRouteCallback = new MediaRouterCallback();
            CastGa.initialize(this);
        }
        this.mMediaRouter.removeCallback(this.mMediaRouteCallback);
        this.mMediaRouter.addCallback(this.mMediaRouteSelector, this.mMediaRouteCallback, 3);
        if (MusicUtils.SUPPORT_SDK_R_API) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.14
                @Override // java.lang.Runnable
                public void run() {
                    MusicActivity.this.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MusicActivity.this.updateMediaRouterSelectRoute();
                        }
                    });
                }
            }, 2000L);
        } else {
            updateMediaRouterSelectRoute();
        }
    }

    private static boolean isLaunchPlayerIntent(Intent intent) {
        return intent.getBooleanExtra(INTENT_EXTRA_LAUNCH_PLAYER, false);
    }

    private boolean isLauncherIntent(Intent intent) {
        return intent != null && "android.intent.action.MAIN".equals(intent.getAction()) && intent.hasCategory("android.intent.category.LAUNCHER");
    }

    private void persistPermissionDialogShown(RetainManager retainManager, boolean z) {
        retainManager.put(PERMISSION_DLG_SHOWN_RETAIN_KEY, Boolean.valueOf(z));
    }

    private void registerBroadCastReceiverMusicServiceIntents() {
        if (this.mMediaPlaybackReceiverRegistered) {
            return;
        }
        this.mMediaPlaybackReceiverRegistered = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PlaybackControlStateIntents.getTrackStartedIntent(this));
        intentFilter.addAction(PlaybackControlStateIntents.getPlaybackErrorIntent(this));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackPreparedIntent(this));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackSkippedIntent(this));
        int i = Build.VERSION.SDK_INT;
        Context applicationContext = getApplicationContext();
        BroadcastReceiver broadcastReceiver = this.mMediaPlaybackListener;
        if (i >= 33) {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null, 4);
        } else {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null);
        }
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(PlaybackControlStateIntents.getBufferingUpdatedIntent(this));
        intentFilter2.setPriority(PermissionUtils.BroadcastPriorities.BROADCAST_PRIORITY_BUFFERING_DEFAULT.getPriority());
        if (i >= 33) {
            getApplicationContext().registerReceiver(this.mMediaPlaybackListener, intentFilter2, PermissionUtils.BROADCAST_PERMISSION, null, 4);
        } else {
            getApplicationContext().registerReceiver(this.mMediaPlaybackListener, intentFilter2, PermissionUtils.BROADCAST_PERMISSION, null);
        }
    }

    private void registerBroadCastReceiverPerformaceMeasurement() {
    }

    private void registerBroadCastReceiverPermissionAllowedIntents() {
        this.mPermissionAllowedReceiver = new BroadcastReceiver() { // from class: com.sonyericsson.music.MusicActivity.19
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (MusicActivity.this.mStoragePermissionGrantResult == 0) {
                    if (MusicInfoStore.INTENT_ACTION_MEDIA_SYNC_COMPLETED.equals(intent != null ? intent.getAction() : null)) {
                        MusicActivity.this.tryHandleIntent();
                        MusicActivity.this.unregisterBroadCastReceiverPermissionAllowedIntents();
                    }
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 33) {
            getApplicationContext().registerReceiver(this.mPermissionAllowedReceiver, new IntentFilter(MusicInfoStore.INTENT_ACTION_MEDIA_SYNC_COMPLETED), 4);
        } else {
            getApplicationContext().registerReceiver(this.mPermissionAllowedReceiver, new IntentFilter(MusicInfoStore.INTENT_ACTION_MEDIA_SYNC_COMPLETED));
        }
    }

    private void runStartupTasks() {
        for (StartupTask startupTask : this.mStartupTasks) {
            startupTask.run(this);
        }
        this.mStartupTasks.clear();
    }

    private void setLaunchPlayerByContentURI(Intent intent) {
        if (intent != null) {
            this.mIsLaunchPlayerByContentURI = FirebaseConstants.EventParams.LANDINGPAGE_CONTENT.equals(intent.getScheme());
        }
    }

    private void setupRetainedState() {
        if (isFragmentTransactionAllowed()) {
            Boolean bool = (Boolean) RetainManager.getInstance().get(DLNA_CONNECTION_RETAIN_KEY);
            this.mConnectingToDlna = bool == null ? false : bool.booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDLNALoadingDlg() {
        PlayerController playerController = getPlayerController();
        PlayerState playerState = playerController != null ? playerController.getPlayerState() : PlayerState.EMPTY;
        if (playerState.getRouteType() == 3) {
            if (playerState.getLoadingState() != PlayerState.LoadingState.IDLE) {
                showLoadingDialog(null, false);
                this.mConnectingToDlna = true;
                return;
            }
            this.mHandler.removeCallbacks(this.mRemoveDlnaLoadingDlg);
            getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
            this.mConnectingToDlna = false;
        }
    }

    private void showHowToEnablePermissionDialog(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add(MusicUtils.SUPPORT_SDK_T_API ? new PermissionsHowToEnableDialog.PermissionInfo(PermissionUtils.MEDIA_AUDIO_PERMISSION_GROUP, R.string.music_permission_storage) : new PermissionsHowToEnableDialog.PermissionInfo(PermissionUtils.STORAGE_PERMISSION_GROUP, R.string.music_permission_storage));
        }
        if (!z2 && MusicUtils.SUPPORT_SDK_T_API) {
            arrayList.add(new PermissionsHowToEnableDialog.PermissionInfo(PermissionUtils.NOTIFICATION_PERMISSION_GROUP, R.string.music_permission_notification));
        }
        if (arrayList.size() > 0) {
            ShowHowToEnablePermissionDlg showHowToEnablePermissionDlg = new ShowHowToEnablePermissionDlg((PermissionsHowToEnableDialog.PermissionInfo[]) arrayList.toArray(new PermissionsHowToEnableDialog.PermissionInfo[0]));
            if (FragmentUtil.isFragmentTransactionAllowed((FragmentActivity) this)) {
                showHowToEnablePermissionDlg.run(this);
            } else {
                new ToDoWhenFragmentAllowedTask(this, this, showHowToEnablePermissionDlg).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryHandleIntent() {
        PlayerController playerController = getPlayerController();
        if (this.mVisible && playerController.isServiceSet()) {
            ViewRequestController.IntentHandler intentHandler = ViewRequestController.getIntentHandler(this, this.mLaunchIntent);
            if (intentHandler != null) {
                if (intentHandler instanceof ViewRequestController.ViewUriHandler) {
                    setLaunchPlayerByContentURI(this.mLaunchIntent);
                }
                intentHandler.runIntent();
                setIsLandingPageToBeShown(false);
            } else if (!isLauncherIntent(this.mLaunchIntent) && !isLaunchPlayerIntent(this.mLaunchIntent)) {
                this.mMusicFragmentManager.openLandingPage();
            } else if (isLaunchPlayerIntent(this.mLaunchIntent)) {
                setIsLandingPageToBeShown(false);
                setLaunchIntoPlayerMode(true);
                MusicUtils.openPlayerLauncherFragment(this);
            } else if (MusicUtils.SUPPORT_SDK_R_API) {
                this.mHandler.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.15
                    @Override // java.lang.Runnable
                    public void run() {
                        MusicActivity.this.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.15.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MusicActivity.this.showSyncUserNoticeDialog();
                            }
                        });
                    }
                }, 1000L);
            }
            setIntent(createLauncherIntent());
        }
    }

    private void updateCacheAndRegistForPlayQueue() {
        getContentResolver().call(PlayqueueProvider.getPlayqueueContentUri(this), PlayqueueProvider.START_UPDATE_CACHE_AND_OBSERVER_REGISTRATION, (String) null, (Bundle) null);
    }

    private void updateCastButtonVisibility(PlayerController playerController, MenuItem menuItem) {
        boolean z;
        if (playerController == null || !playerController.isServiceSet() || playerController.getPlayerState().getRouteType() == 0) {
            z = false;
        } else {
            MediaRouter mediaRouter = this.mMediaRouter;
            if (mediaRouter == null) {
                return;
            }
            z = MediaRouterUtils.checkCastDevice(mediaRouter);
        }
        menuItem.setVisible(z);
        menuItem.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMediaRouterSelectRoute() {
        PlayerController playerController;
        try {
            playerController = getPlayerController();
        } catch (IllegalStateException unused) {
            playerController = null;
        }
        if (isFinishing() || playerController == null || !this.mAllowSelectRoute) {
            return;
        }
        if (this.mMediaRouter != null && playerController.isServiceSet()) {
            MediaRouter.RouteInfo mediaRouteInfo = MediaRouterUtils.getMediaRouteInfo(this.mMediaRouter, playerController.getPlaybackState().getRouteId());
            if (mediaRouteInfo != null && !mediaRouteInfo.isSelected()) {
                this.mMediaRouter.selectRoute(mediaRouteInfo);
            }
        }
        if (this.mDisableCastButtonVisibilityUpdate) {
            return;
        }
        invalidateOptionsMenu();
    }

    @Override // com.sonyericsson.music.common.ToDoWhenFragmentAllowedTask.FragmentAllowedLatchHandler
    public void addFragmentTransactionAllowedLatch(CountDownLatch countDownLatch) {
        this.mFragmentTransactionAllowedLatches.add(countDownLatch);
    }

    public void addMusicServiceConnectedListener(MediaServiceConnection mediaServiceConnection) {
        PlayerController playerController;
        if (mediaServiceConnection != null && !this.mServiceConnectionListeners.contains(mediaServiceConnection)) {
            this.mServiceConnectionListeners.add(mediaServiceConnection);
        }
        if (mediaServiceConnection == null || (playerController = getPlayerController()) == null || !playerController.isServiceSet()) {
            return;
        }
        mediaServiceConnection.onMediaServiceConnected(getPlayerController());
    }

    public boolean addOnArtResetListener(ArtResetListener artResetListener) {
        if (this.mArtResetListeners.contains(artResetListener)) {
            return false;
        }
        return this.mArtResetListeners.add(artResetListener);
    }

    public void addOnMusicInfoEditListener(MusicInfoEditListener musicInfoEditListener) {
        this.mMusicInfoEditListener = musicInfoEditListener;
    }

    public void addPermissionListener(PermissionListener permissionListener) {
        if (permissionListener == null || this.mPermissionListeners.contains(permissionListener)) {
            return;
        }
        this.mPermissionListeners.add(permissionListener);
    }

    public void closeAndLockDrawer() {
        NavigationDrawerFragment navigationDrawerFragment = this.mNavigationDrawerFragment;
        if (navigationDrawerFragment != null) {
            navigationDrawerFragment.closeAndLockDrawer();
        }
    }

    public void disableCastButtonVisibilityUpdate(boolean z) {
        this.mDisableCastButtonVisibilityUpdate = z;
    }

    @Override // com.sonyericsson.music.AsyncTaskWorker
    public void doAsync(Runnable runnable) {
        this.mHandler.post(runnable);
    }

    @Override // com.sonyericsson.music.AsyncTaskWorker
    public void doAsyncPrioritized(Runnable runnable) {
        this.mHandler.postAtFrontOfQueue(runnable);
    }

    @Override // com.sonyericsson.music.AsyncTaskWorker
    public void doParallelAsync(Runnable runnable) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
    }

    public void finishStartup() {
        if (this.mDelayStartupTasks) {
            this.mDelayStartupTasks = false;
            runStartupTasks();
        }
    }

    public ArtistInfoNotifier getArtistInfoNotifier() {
        return this.mArtistInfoNotifier;
    }

    public DrmUtils getDrmUtils() {
        return this.mDrmUtils.get();
    }

    public IMediaPlayback getMediaPlayback() {
        return this.mMediaPlayback;
    }

    public MusicFragmentManager getMusicFragmentManager() {
        return this.mMusicFragmentManager;
    }

    public NowPlayingUpdater getNowPlayingUpdater() {
        return this.mNowPlayingUpdater;
    }

    public PlayerController getPlayerController() {
        Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(PlayerController.TAG);
        if (findFragmentByTag == null || (findFragmentByTag instanceof PlayerController)) {
            return (PlayerController) findFragmentByTag;
        }
        throw new IllegalStateException("player controller is not correct");
    }

    public ShadowingToolbar getToolbar() {
        return this.mToolbarControl.getToolbar();
    }

    public ToolbarControl getToolbarControl() {
        return this.mToolbarControl;
    }

    public BaseFragment getTopFragment() {
        MusicFragmentManager musicFragmentManager = this.mMusicFragmentManager;
        if (musicFragmentManager != null) {
            return musicFragmentManager.getTopFragment();
        }
        return null;
    }

    public void googleSignIn(GoogleSignInSignOutActivity.LaunchAction launchAction) {
        if (PermissionUtils.isDataAllowed(this)) {
            new StartupDrive(this, launchAction).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else {
            MusicToast.show(this, R.string.permission_missing_network, 1);
        }
    }

    public boolean isFragmentTransactionAllowed() {
        return FragmentUtil.isFragmentTransactionAllowed((FragmentActivity) this);
    }

    public boolean isLandingPageToBeShown() {
        return this.mIsLandingPageToBeShown;
    }

    public boolean isLaunchIntoPlayerMode() {
        return this.mLaunchIntoPlayerMode;
    }

    public boolean isLaunchPlayerByContentURI() {
        return this.mIsLaunchPlayerByContentURI;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            if (intent != null) {
                if (intent.getBooleanExtra(IntentConstants.EXTRA_RELOAD, false)) {
                    MusicUtils.restartMusicActivity(this);
                } else if (intent.getBooleanExtra(IntentConstants.EXTRA_LAUNCH_GOOGLE_DRIVE, false)) {
                    googleSignIn(GoogleSignInSignOutActivity.LaunchAction.SETTINGS_SIGN_IN);
                } else if (intent.getBooleanExtra(IntentConstants.EXTRA_POP_GOOGLE_DRIVE, false)) {
                    GoogleDriveFragment.close(this, getMusicFragmentManager());
                }
            }
        } else if (i == 3) {
            this.mMusicFragmentManager.openLandingPage();
        } else if (i == 4) {
            if (i2 == -1 && GoogleSignInSignOutActivity.shouldLaunchDriveFragmentAfterResult(intent)) {
                GoogleDriveFragment.open(getMusicFragmentManager());
            }
        } else if (i == 5) {
            if (i2 == -1) {
                if (this.mPlaylistTaskData != null) {
                    new PlaylistAsyncTask(this).execute(this.mPlaylistTaskData);
                }
                this.mPlaylistTaskData = null;
            }
        } else if (i == 6 && i2 == -1 && this.mMusicInfoEditListener != null) {
            this.mMusicInfoEditListener.onMusicInfoEdit(intent.getBooleanExtra(EditMusicInfoUtils.COVER_CHANGED, false));
        }
    }

    public void onBackPressedInner(BackSource backSource) {
        if (isFragmentTransactionAllowed()) {
            if (this.mNavigationDrawerFragment.isDrawerOpen()) {
                this.mNavigationDrawerFragment.closeDrawer();
            } else if (isLaunchIntoPlayerMode()) {
                setLaunchIntoPlayerMode(false);
                if (this.mMusicFragmentManager.hasLandingPage()) {
                    this.mMusicFragmentManager.popBackStack(this);
                } else {
                    this.mMusicFragmentManager.openLandingPage();
                }
            } else if (this.mMusicFragmentManager.dispatchBackPressed(backSource)) {
            } else {
                if (getTopFragment() == null) {
                    moveTaskToBack(true);
                } else if (getTopFragment().getTag() == LandingPageFragment.TAG || this.mMusicFragmentManager.getBackStackCount() == 0) {
                    moveTaskToBack(true);
                } else {
                    this.mMusicFragmentManager.popBackStack(this);
                }
            }
        }
    }

    @Override // com.sonyericsson.music.MusicApplication.ConfigFetchCompleteListener
    public void onConfigFetchComplete() {
        MusicApplication musicApplication = (MusicApplication) getApplication();
        if (musicApplication != null && MusicApplication.isConfigFetchComplete()) {
            musicApplication.sendAnalytics();
        }
        MusicApplication.removeConfigFetchCompleteListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d9  */
    @Override // com.sonyericsson.music.ThemedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @android.annotation.TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MusicActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        View actionView;
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.options_base_menu, menu);
        if (this.mMediaRouter != null) {
            MenuItem findItem = menu.findItem(R.id.action_mediaroute);
            this.mMediaRouteMenuItem = findItem;
            MediaRouteActionProvider mediaRouteActionProvider = (MediaRouteActionProvider) MenuItemCompat.getActionProvider(findItem);
            if (mediaRouteActionProvider != null) {
                mediaRouteActionProvider.setRouteSelector(this.mMediaRouteSelector);
            }
            MenuItem menuItem = this.mMediaRouteMenuItem;
            if (menuItem == null || (actionView = menuItem.getActionView()) == null) {
                return true;
            }
            actionView.setPadding(0, 0, 0, 0);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        getPlayerController().setService(null);
        OnBackPressedCallback onBackPressedCallback = this.mOnBackPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.setEnabled(false);
        }
        super.onDestroy();
        this.mIsLaunchPlayerByContentURI = false;
        if (!isChangingConfigurations()) {
            RetainManager.getInstance().remove(LAUNCHED_PLAYER_BY_CONTENT_URI);
        }
        if (this.mHasServiceBinder) {
            unbindService(this.mServiceConnection);
        }
        this.mHasServiceBinder = false;
        if (this.mDrmUtils.get() != null) {
            this.mDrmUtils.get().close();
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandlerThread.getLooper().quit();
        if (isFinishing()) {
            ArtDecoder.deinit();
        }
        this.mNowPlayingUpdater = null;
        ArtDecoder artDecoder = this.mArtDecoder;
        if (artDecoder != null) {
            artDecoder.destroy();
            this.mArtDecoder = null;
        }
        this.mMusicFragmentManager.onActivityDestroyed();
        CastGa.report(this);
        PreferenceManager.getDefaultSharedPreferences(this).unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        PlayerController playerController = getPlayerController();
        boolean handleKeyEvent = playerController != null ? playerController.handleKeyEvent(i, keyEvent) : false;
        return !handleKeyEvent ? super.onKeyDown(i, keyEvent) : handleKeyEvent;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        PlayerController playerController = getPlayerController();
        boolean handleKeyEvent = (playerController == null || keyEvent.isCanceled()) ? false : playerController.handleKeyEvent(i, keyEvent);
        return !handleKeyEvent ? super.onKeyUp(i, keyEvent) : handleKeyEvent;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        if (intent != null) {
            setIntent(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (this.mNavigationDrawerFragment != null && isFragmentTransactionAllowed()) {
                this.mNavigationDrawerFragment.toggleDrawer();
            }
            return true;
        } else if (itemId == R.id.menu_option_search) {
            if (this.mNavigationDrawerFragment.isDrawerOpen()) {
                this.mNavigationDrawerFragment.closeDrawer();
            }
            openSearchResultFragment(null);
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        MediaRouter mediaRouter;
        super.onPause();
        this.mVisible = false;
        unregisterBroadCastReceiverMusicServiceIntents();
        unregisterBroadCastReceiverPerformaceMeasurement();
        getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
        if (this.mIsAudioListenerRegistered && ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.CLEAR_AUDIO_PLUS)) {
            unregisterReceiver(this.mClearAudioPlusListener);
            this.mIsAudioListenerRegistered = false;
        }
        if (this.mIsInternalPlaybackListenerRegistered) {
            unregisterReceiver(this.mInternalPlaybackServiceListener);
            this.mIsInternalPlaybackListenerRegistered = false;
        }
        NavigationDrawerFragment navigationDrawerFragment = this.mNavigationDrawerFragment;
        if (navigationDrawerFragment != null) {
            navigationDrawerFragment.removeMenuLoadedListener(this.mMenuLoadedListener);
        }
        if (isFinishing() && (mediaRouter = this.mMediaRouter) != null) {
            mediaRouter.removeCallback(this.mMediaRouteCallback);
        }
        if (this.mAccountCleanupTask == null) {
            this.mHandler.removeCallbacks(this.mAccountCleanupRunnable);
            return;
        }
        if (isFinishing()) {
            this.mAccountCleanupTask.cancelAndRemoveTask();
        } else {
            RetainManager.getInstance().put(ACCOUNT_CLEANUP_TASK_RETAIN_KEY, this.mAccountCleanupTask);
        }
        this.mAccountCleanupTask.setListener(null);
        this.mAccountCleanupTask = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onPrepareOptionsMenu(android.view.Menu r5) {
        /*
            r4 = this;
            boolean r0 = r4.isFinishing()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = com.sonyericsson.music.R.id.action_mediaroute
            android.view.MenuItem r0 = r5.findItem(r0)
            r4.mMediaRouteMenuItem = r0
            if (r0 == 0) goto L52
            androidx.mediarouter.media.MediaRouter r0 = r4.mMediaRouter
            if (r0 == 0) goto L52
            r0 = 0
            com.sonyericsson.music.player.PlayerController r2 = r4.getPlayerController()     // Catch: java.lang.Throwable -> L20
            com.sonyericsson.music.player.PlayerState r3 = r2.getPlayerState()     // Catch: java.lang.Throwable -> L21
            goto L22
        L20:
            r2 = r0
        L21:
            r3 = r0
        L22:
            if (r3 == 0) goto L29
            com.sonyericsson.music.common.Track r3 = r3.getCurrentTrack()
            goto L2a
        L29:
            r3 = r0
        L2a:
            if (r3 == 0) goto L30
            android.net.Uri r0 = r3.getUri()
        L30:
            if (r0 == 0) goto L48
            android.content.Context r3 = r4.getApplicationContext()
            boolean r3 = com.sonyericsson.music.common.DBUtils.isPlayQueueModeUri(r3, r0)
            if (r3 == 0) goto L48
            boolean r0 = com.sonyericsson.music.common.DBUtils.isUriCloudFileType(r0)
            if (r0 != 0) goto L48
            android.view.MenuItem r0 = r4.mMediaRouteMenuItem
            r4.updateCastButtonVisibility(r2, r0)
            goto L52
        L48:
            android.view.MenuItem r0 = r4.mMediaRouteMenuItem
            r0.setVisible(r1)
            android.view.MenuItem r0 = r4.mMediaRouteMenuItem
            r0.setEnabled(r1)
        L52:
            boolean r0 = r4.isLaunchPlayerByContentURI()
            if (r0 == 0) goto L61
            int r0 = com.sonyericsson.music.R.id.menu_option_search
            android.view.MenuItem r5 = r5.findItem(r0)
            r5.setVisible(r1)
        L61:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MusicActivity.onPrepareOptionsMenu(android.view.Menu):boolean");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.mPermissionsDialogShown = false;
        persistPermissionDialogShown(RetainManager.getInstance(), this.mPermissionsDialogShown);
        if (i == 2) {
            int length = strArr.length;
            boolean z = true;
            boolean z2 = true;
            for (int i2 = 0; i2 < length; i2++) {
                String str = strArr[i2];
                int i3 = iArr[i2];
                boolean z3 = MusicUtils.SUPPORT_SDK_T_API;
                if ((z3 && PermissionUtils.READ_MEDIA_AUDIO_PERMISSION.equals(str)) || PermissionUtils.WRITE_STORAGE_PERMISSION.equals(str)) {
                    z = handleStoragePermissionResult(i3, false);
                } else if (z3 && PermissionUtils.POST_NOTIFICATION_PERMISSION.equals(str)) {
                    z2 = i3 == 0;
                }
            }
            if (length > 0) {
                showHowToEnablePermissionDialog(z, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mLaunchIntent = getIntent();
        if (this.mNavigationDrawerFragment.isDrawerOpen() && !isLandingPageToBeShown()) {
            this.mNavigationDrawerFragment.closeDrawer();
        }
        this.mVisible = true;
        showDLNALoadingDlg();
        if (this.mConnectingToDlna) {
            this.mHandler.removeCallbacks(this.mRemoveDlnaLoadingDlg);
            this.mHandler.postDelayed(this.mRemoveDlnaLoadingDlg, 20000L);
        }
        ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask = (ListenerBasedRetainedAsyncTask) RetainManager.getInstance().remove(ACCOUNT_CLEANUP_TASK_RETAIN_KEY);
        this.mAccountCleanupTask = listenerBasedRetainedAsyncTask;
        if (listenerBasedRetainedAsyncTask == null) {
            this.mHandler.postDelayed(this.mAccountCleanupRunnable, 5000L);
        } else if (listenerBasedRetainedAsyncTask.isCancelled()) {
            this.mAccountCleanupTask.setListener(null);
            this.mAccountCleanupTask = null;
        } else {
            this.mAccountCleanupTask.setListener(this);
        }
        registerBroadCastReceiverMusicServiceIntents();
        registerBroadCastReceiverPerformaceMeasurement();
        if (!this.mIsInternalPlaybackListenerRegistered) {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(this.mInternalPlaybackServiceListener, new IntentFilter(InternalPlaybackControlStateIntents.ENQUEUED_INTENT), PermissionUtils.BROADCAST_PERMISSION, null, 4);
            } else {
                registerReceiver(this.mInternalPlaybackServiceListener, new IntentFilter(InternalPlaybackControlStateIntents.ENQUEUED_INTENT), PermissionUtils.BROADCAST_PERMISSION, null);
            }
            this.mIsInternalPlaybackListenerRegistered = true;
        }
        if (this.mPermissionAllowedReceiver == null && this.mStoragePermissionGrantResult == 0) {
            tryHandleIntent();
        }
        if (!this.mIsAudioListenerRegistered && ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.CLEAR_AUDIO_PLUS)) {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(this.mClearAudioPlusListener, new IntentFilter("com.sonymobile.audioeffect.intent.action.CLEARAUDIO_PLUS_STATUS"), 2);
            } else {
                registerReceiver(this.mClearAudioPlusListener, new IntentFilter("com.sonymobile.audioeffect.intent.action.CLEARAUDIO_PLUS_STATUS"));
            }
            this.mIsAudioListenerRegistered = true;
        }
        if (!this.isMLCVariant) {
            handleGooglePlayServicesAvailability();
        }
        if (DataPlatformUtils.debugDataPlatformData(this) != -1) {
            DataPlatformUtils.sendDataPlatformUserData(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity
    public void onResumeFragments() {
        super.onResumeFragments();
        if (!this.mFragmentTransactionAllowedLatches.isEmpty()) {
            Iterator<CountDownLatch> it = this.mFragmentTransactionAllowedLatches.iterator();
            while (it.hasNext()) {
                it.next().countDown();
                it.remove();
            }
        }
        tryToShowInitialPage();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        getMusicFragmentManager().removeFragment(LoadingDialog.TAG_LOADING_DIALOG);
        RetainManager retainManager = RetainManager.getInstance();
        retainManager.put(DLNA_CONNECTION_RETAIN_KEY, Boolean.valueOf(this.mConnectingToDlna));
        retainManager.put(LANDING_PAGE_TO_BE_SHOWN_KEY, Boolean.valueOf(this.mIsLandingPageToBeShown));
        retainManager.put(GOOGLE_PLAY_SERVICES_CHECK_ERROR_HANDLED_RETAIN_KEY, Boolean.valueOf(this.mGooglePlayServicesCheckErrorHandled));
        retainManager.put(PLAYER_LAUNCHED_KEY, Boolean.valueOf(this.mLaunchIntoPlayerMode));
        retainManager.put(LAUNCHED_PLAYER_BY_CONTENT_URI, Boolean.valueOf(this.mIsLaunchPlayerByContentURI));
        persistPermissionDialogShown(retainManager, this.mPermissionsDialogShown);
        this.mArtistInfoNotifier.retainNotifier();
        super.onSaveInstanceState(bundle);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (PermissionUtils.isStoragePermissionGranted(this) && ActivityProcessPreferenceUtils.KEY_CTA_READ_AUDIO_ALLOWED.equals(str) && ActivityProcessPreferenceUtils.isCtaCtaReadAudioAllowed(this)) {
            if (AvailabilityUtils.isCtaPackageInstalled(this) && ((MusicApplication) getApplicationContext()).isAllowReadAudio()) {
                updateCacheAndRegistForPlayQueue();
                this.mHandler.postDelayed(this.mAccountCleanupRunnable, 5000L);
            }
            handleStoragePermissionResult(0, true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (MusicUtils.SUPPORT_SDK_T_API && this.mStoragePermissionGrantResult != 0) {
            registerBroadCastReceiverPermissionAllowedIntents();
        }
        if (!this.mPermissionsDialogShown) {
            doPermissionProtectedSetup();
        }
        boolean isCtaCtaReadAudioAllowed = AvailabilityUtils.isCtaPackageInstalled(this) ? ActivityProcessPreferenceUtils.isCtaCtaReadAudioAllowed(this) : true;
        if (MusicUtils.SUPPORT_SDK_S_API && this.mStoragePermissionGrantResult == 0 && isCtaCtaReadAudioAllowed) {
            MusicInfoService.startMediaStoreDataSync(this, false);
            MusicInfoService.startPlaylistSync(this);
            MusicInfoService.startHighResContainersSync(this);
        }
        this.mNowPlayingUpdater.start(this);
        this.mArtistInfoNotifier.start();
        this.mNavigationDrawerFragment.setDelegate(this.mMusicFragmentManager);
        MediaRouter mediaRouter = this.mMediaRouter;
        if (mediaRouter != null) {
            mediaRouter.removeCallback(this.mMediaRouteCallback);
            this.mMediaRouter.addCallback(this.mMediaRouteSelector, this.mMediaRouteCallback, 3);
        }
        getPlayerController().updateMediaRouteAndScan();
        getPlayerController().registerPlayerStateListener(this.mPlayerStateListener);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mNowPlayingUpdater.stop();
        this.mArtistInfoNotifier.retainNotifier();
        this.mArtistInfoNotifier.stop();
        MediaRouter mediaRouter = this.mMediaRouter;
        if (mediaRouter != null) {
            mediaRouter.removeCallback(this.mMediaRouteCallback);
        }
        AlertDialog alertDialog = this.mNoticeDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mNoticeDialog.dismiss();
        }
        getPlayerController().unregisterPlayerStateListener(this.mPlayerStateListener);
        unregisterBroadCastReceiverPermissionAllowedIntents();
        if (UIUtils.isInteractive(this) && isLaunchPlayerByContentURI() && !isChangingConfigurations()) {
            MusicUtils.finishAndStopPlaybackService(this);
        }
    }

    @Override // com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener
    public void onTaskDone(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && !bool.booleanValue()) {
            GoogleDriveFragment.close(this, getMusicFragmentManager());
        }
        ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask2 = this.mAccountCleanupTask;
        if (listenerBasedRetainedAsyncTask2 != null) {
            listenerBasedRetainedAsyncTask2.setListener(null);
            this.mAccountCleanupTask = null;
        }
    }

    @Override // com.sonyericsson.music.common.ListenerBasedRetainedAsyncTask.RetainedAsyncTaskListener
    public void onTaskPreExecute(ListenerBasedRetainedAsyncTask listenerBasedRetainedAsyncTask) {
    }

    public boolean openAndPlayContent(Uri uri, OpenAndPlayConditions openAndPlayConditions) {
        try {
            PlayerController playerController = getPlayerController();
            if (playerController.isServiceSet()) {
                playerController.open(uri, openAndPlayConditions.getTracksPosition(), openAndPlayConditions.isShuffle(), openAndPlayConditions.getSourcePosition());
                return true;
            }
            return false;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public void openAndPlaySmartPlaylist(int i, OpenAndPlayConditions openAndPlayConditions) {
        try {
            PlayerController playerController = getPlayerController();
            if (playerController.isServiceSet()) {
                playerController.openSmartPlaylist(i, openAndPlayConditions.getTracksPosition(), openAndPlayConditions.isShuffle());
            }
        } catch (IllegalStateException unused) {
        }
    }

    public void openPodcast() {
        Intent intent = new Intent(IntentConstants.INTENT_PODCAST_ACTION_SHOW_CHANNELS);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    public void openSearchResultFragment(String str) {
        MusicFragmentManager musicFragmentManager;
        if (!isFragmentTransactionAllowed() || (musicFragmentManager = this.mMusicFragmentManager) == null) {
            return;
        }
        musicFragmentManager.openSearchView(str);
    }

    public void openSettings() {
        startActivityForResult(new Intent(this, SettingsActivity.class), 0);
    }

    public void playContent() {
        PlayerController playerController = getPlayerController();
        if (playerController.isServiceSet()) {
            playerController.play();
        }
    }

    public void playPQTrack(Uri uri, OpenAndPlayConditions openAndPlayConditions) {
        if (uri != null) {
            DrmUtils drmUtils = getDrmUtils();
            int i = AnonymousClass27.$SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[drmUtils.hasValidRights(uri).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                drmUtils.renewRights(this, uri);
                return;
            }
            PlayerController playerController = getPlayerController();
            if (playerController.getPlayerState().isInPlayQueueMode()) {
                playerController.setPlayQueuePosition(openAndPlayConditions.getTracksPosition(), true);
            } else {
                openAndPlaySmartPlaylist(8, openAndPlayConditions);
            }
        }
    }

    @Override // com.sonyericsson.music.common.ToDoWhenFragmentAllowedTask.FragmentAllowedLatchHandler
    public void removeFragmentTransactionAllowedLatch(CountDownLatch countDownLatch) {
        this.mFragmentTransactionAllowedLatches.remove(countDownLatch);
    }

    public void removeMusicServiceConnectedListener(MediaServiceConnection mediaServiceConnection) {
        List<MediaServiceConnection> list = this.mServiceConnectionListeners;
        if (list == null || mediaServiceConnection == null) {
            return;
        }
        list.remove(mediaServiceConnection);
    }

    public void removeOnArtResetListener(ArtResetListener artResetListener) {
        this.mArtResetListeners.remove(artResetListener);
    }

    public void removeOnMusicInfoEditListener() {
        this.mMusicInfoEditListener = null;
    }

    public void removePermissionListener(PermissionListener permissionListener) {
        if (permissionListener != null) {
            this.mPermissionListeners.remove(permissionListener);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @TargetApi(19)
    public void reportFullyDrawn() {
        if (isLauncherIntent(this.mLaunchIntent)) {
            try {
                super.reportFullyDrawn();
            } catch (SecurityException unused) {
            }
        }
    }

    public boolean requestPermission(String str) {
        if (PermissionUtils.isPermissionGranted(this, str)) {
            return false;
        }
        if (isFragmentTransactionAllowed()) {
            getMusicFragmentManager().removeFragment(PermissionsHowToEnableDialog.TAG);
        }
        this.mPermissionsDialogShown = true;
        ActivityCompat.requestPermissions(this, new String[]{str}, 2);
        return true;
    }

    public void runAfterStartup(StartupTask startupTask) {
        ThreadingUtils.throwIfNotMainDebug();
        this.mStartupTasks.add(startupTask);
        if (this.mDelayStartupTasks) {
            return;
        }
        runStartupTasks();
    }

    public void setActionBarTitle(int i) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(i);
        }
    }

    public void setActionBarTitle(CharSequence charSequence) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(charSequence);
        }
    }

    public void setAppBarFooter(View view) {
        this.mToolbarControl.setAppBarFooter(view);
    }

    public void setBackgroundColor(int i) {
        this.mBackgroundColorDrawable.setColorWithAnimation(i);
    }

    public void setColorizedView(View view) {
        this.mToolbarControl.setColorizedView(view);
    }

    public void setDrawerHighlight(String str) {
        this.mNavigationDrawerFragment.setFocus(str);
    }

    public void setDrawerIndicator(NavigationDrawerFragment.DrawerIndicator drawerIndicator) {
        NavigationDrawerFragment navigationDrawerFragment = this.mNavigationDrawerFragment;
        if (navigationDrawerFragment != null) {
            navigationDrawerFragment.setDrawerIndicator(drawerIndicator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsLandingPageToBeShown(boolean z) {
        this.mIsLandingPageToBeShown = z;
    }

    public void setLaunchIntoPlayerMode(boolean z) {
        this.mLaunchIntoPlayerMode = z;
    }

    public void setMiniplayerShadow() {
        getMusicFragmentManager().setMiniplayerShadow();
    }

    public void setToolbarColorized(boolean z) {
        this.mToolbarControl.setAppBarColorized(z);
    }

    public void setToolbarNavigationClickListener(View.OnClickListener onClickListener) {
        this.mNavigationDrawerFragment.setToolbarNavigationClickListener(onClickListener);
    }

    public void setToolbarTransparent() {
        this.mToolbarControl.setAppBarTransparent();
    }

    public void showLandingPage() {
        if (this.mNavigationDrawerFragment == null || !isFragmentTransactionAllowed()) {
            this.mEnqueueLandingPageLoad = true;
        } else {
            this.mNavigationDrawerFragment.showLandingPage();
        }
    }

    void showLoadingDialog(Intent intent, boolean z) {
        if (isFragmentTransactionAllowed()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (((DialogFragment) supportFragmentManager.findFragmentByTag(LoadingDialog.TAG_LOADING_DIALOG)) == null) {
                boolean z2 = intent != null ? intent.getExtras().getBoolean(PlaybackControlStateIntents.EXTRA_IS_PLAYQUEUE_SUPPORTED, true) : true;
                if (z || !z2 || getPlayerController().getPlayerState().getRouteType() == 3) {
                    LoadingDialog.newInstance().show(supportFragmentManager, LoadingDialog.TAG_LOADING_DIALOG);
                    supportFragmentManager.executePendingTransactions();
                }
            }
        }
    }

    public void showOverflowMenu() {
        this.mToolbarControl.getToolbar().showOverflowMenu();
    }

    public void showRequestDialogToModifyPlaylist(Object obj, long j) {
        PendingIntent createWriteRequest;
        if (MusicUtils.SUPPORT_SDK_R_API) {
            this.mPlaylistTaskData = obj;
            Uri build = MediaStore.Audio.Playlists.getContentUri("external_primary").buildUpon().appendEncodedPath(String.valueOf(DBUtils.getPlaylistMediaStoreId(getContentResolver(), j))).build();
            ArraySet arraySet = new ArraySet();
            arraySet.add(build);
            createWriteRequest = MediaStore.createWriteRequest(getContentResolver(), arraySet);
            try {
                startIntentSenderForResult(createWriteRequest.getIntentSender(), 5, null, 0, 0, 0, null);
            } catch (IntentSender.SendIntentException e) {
                e.printStackTrace();
            }
        }
    }

    public void showSyncUserNoticeDialog() {
        IMediaPlayback iMediaPlayback;
        if (MusicUtils.SUPPORT_SDK_R_API) {
            try {
                if (PermissionUtils.isStoragePermissionGranted(this) && (iMediaPlayback = this.mMediaPlayback) != null && iMediaPlayback.shouldShowSyncUserNoticeDialog()) {
                    AlertDialog alertDialog = this.mNoticeDialog;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        AlertDialog create = new AlertDialog.Builder(this).setTitle(getString(R.string.music_dialog_title_bg_scan_notice)).setMessage(getString(R.string.music_dialog_body_bg_scan_notice_message)).setCancelable(false).setPositiveButton(getString(R.string.gui_ok_txt), new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.MusicActivity.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                try {
                                    MusicActivity.this.mMediaPlayback.setShowSyncUserNoticeDialog(false);
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                }
                            }
                        }).create();
                        this.mNoticeDialog = create;
                        if (create != null) {
                            create.show();
                        }
                    }
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public void showToastOnUiThread(final int i, final int i2) {
        runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.17
            @Override // java.lang.Runnable
            public void run() {
                if (MusicActivity.this.mToast != null) {
                    MusicActivity.this.mToast.cancel();
                }
                MusicActivity musicActivity = MusicActivity.this;
                musicActivity.mToast = MusicToast.create(musicActivity.getApplicationContext(), i, i2);
                MusicActivity.this.mToast.show();
            }
        });
    }

    public void showToastOnUiThread(final String str, final int i) {
        runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MusicActivity.18
            @Override // java.lang.Runnable
            public void run() {
                MusicToast.show(MusicActivity.this.getApplicationContext(), str, i);
            }
        });
    }

    public void triggerOpenPlayerTask() {
        ToDoWhenFragmentAllowedTask toDoWhenFragmentAllowedTask = this.mOpenPlayerTask;
        if (toDoWhenFragmentAllowedTask != null) {
            toDoWhenFragmentAllowedTask.cancel(true);
        }
        ToDoWhenFragmentAllowedTask toDoWhenFragmentAllowedTask2 = new ToDoWhenFragmentAllowedTask(this, this, new OpenPlayerFragmentWhenAllowed());
        this.mOpenPlayerTask = toDoWhenFragmentAllowedTask2;
        toDoWhenFragmentAllowedTask2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void tryToShowInitialPage() {
        if (this.mNavigationDrawerFragment == null || !isFragmentTransactionAllowed()) {
            return;
        }
        boolean hasLandingPage = this.mMusicFragmentManager.hasLandingPage();
        if (isLandingPageToBeShown() && !hasLandingPage) {
            this.mNavigationDrawerFragment.tryToShowInitialPage();
        } else if (!isLandingPageToBeShown() && hasLandingPage && this.mMusicFragmentManager.getBackStackCount() == 0) {
            this.mNavigationDrawerFragment.reset();
        }
    }

    public void unlockDrawer() {
        NavigationDrawerFragment navigationDrawerFragment = this.mNavigationDrawerFragment;
        if (navigationDrawerFragment != null) {
            navigationDrawerFragment.unlockDrawer();
        }
    }

    void unregisterBroadCastReceiverMusicServiceIntents() {
        if (this.mMediaPlaybackReceiverRegistered) {
            this.mMediaPlaybackReceiverRegistered = false;
            getApplicationContext().unregisterReceiver(this.mMediaPlaybackListener);
        }
    }

    void unregisterBroadCastReceiverPerformaceMeasurement() {
        if (this.mPerformanceMeasurementReceiverRegistered) {
            this.mPerformanceMeasurementReceiverRegistered = false;
            getApplicationContext().unregisterReceiver(this.mPerformanceMeasurementListener);
        }
    }

    void unregisterBroadCastReceiverPermissionAllowedIntents() {
        if (this.mPermissionAllowedReceiver != null) {
            getApplicationContext().unregisterReceiver(this.mPermissionAllowedReceiver);
            this.mPermissionAllowedReceiver = null;
        }
    }

    public void updatePlaylistArt(final int i, final boolean z) {
        if (i == -1) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.sonyericsson.music.MusicActivity.26
            @Override // java.lang.Runnable
            public void run() {
                int playlistTracksCount = DBUtils.getPlaylistTracksCount(MusicActivity.this.getContentResolver(), i);
                boolean isPlaylistArtExist = DBUtils.isPlaylistArtExist(MusicActivity.this, PlaylistArtStore.LocalPlaylistArtUri.getUriWithId(MusicActivity.this, i));
                if ((playlistTracksCount <= 0 || isPlaylistArtExist) && !z) {
                    return;
                }
                RefreshPlaylistArtWorker.updatePlaylistArt(MusicActivity.this, i);
            }
        };
        this.mPendingArtRunnable = runnable;
        this.mHandler.postDelayed(runnable, PENDING_ART_DELAY);
    }
}
