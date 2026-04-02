package com.sonyericsson.music.library;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.MediaServiceConnection;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.player.PlayerController;
/* loaded from: classes.dex */
public abstract class LibraryBaseFragment extends BaseFragment {
    protected PlayerController mPlayerController;
    protected View mRootView;
    private final MediaServiceConnection mServiceConnectionListener = new MediaServiceConnection() { // from class: com.sonyericsson.music.library.LibraryBaseFragment.1
        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceConnected(PlayerController playerController) {
            LibraryBaseFragment libraryBaseFragment = LibraryBaseFragment.this;
            libraryBaseFragment.mPlayerController = playerController;
            libraryBaseFragment.onPlayerControllerConnected();
        }

        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceDisconnected() {
            LibraryBaseFragment.this.onPlayerControllerDisconnected();
            LibraryBaseFragment.this.mPlayerController = null;
        }
    };
    protected boolean mViewDestroyed;

    protected abstract View getHeaderView();

    protected abstract int getRootLayoutResource();

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mymusic, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mViewDestroyed = false;
        View inflate = layoutInflater.inflate(getRootLayoutResource(), viewGroup, false);
        this.mRootView = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        UIUtils.unbindDrawables(this.mRootView);
        this.mRootView.setOnTouchListener(null);
        this.mViewDestroyed = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPlayerControllerConnected() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPlayerControllerDisconnected() {
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity instanceof MusicActivity) {
            ((MusicActivity) activity).addMusicServiceConnectedListener(this.mServiceConnectionListener);
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity instanceof MusicActivity) {
            ((MusicActivity) activity).removeMusicServiceConnectedListener(this.mServiceConnectionListener);
            onPlayerControllerDisconnected();
            this.mPlayerController = null;
        }
    }
}
