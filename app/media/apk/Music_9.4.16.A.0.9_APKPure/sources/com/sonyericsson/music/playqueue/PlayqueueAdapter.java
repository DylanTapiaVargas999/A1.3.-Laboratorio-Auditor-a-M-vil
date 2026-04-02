package com.sonyericsson.music.playqueue;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.TextStyleUtil;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.library.RearrangeAdapter;
import com.sonyericsson.music.player.PlayerState;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
/* loaded from: classes.dex */
class PlayqueueAdapter extends RearrangeAdapter {
    private final View.OnClickListener mContextMenuTouchAreaOnClickListener;
    private Track mCurrentTrack;
    private boolean mInPlayQueueMode;
    private boolean mIsBuffering;
    private boolean mIsPlaying;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.playqueue.PlayqueueAdapter$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState;

        static {
            int[] iArr = new int[PlayingState.values().length];
            $SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState = iArr;
            try {
                iArr[PlayingState.BUFFERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState[PlayingState.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState[PlayingState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    private enum PlayingState {
        NONE,
        BUFFERING,
        PLAYING,
        PAUSED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ViewHolder {
        ImageView contextMenuIcon;
        FrameLayout contextMenuTouchArea;
        ImageView hdAudioIcon;
        PlayIndicatorView playIndicator;
        TextView text1;
        TextView text2;
        TextView text3;

        ViewHolder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayingIndicator(PlayingState playingState) {
            PlayIndicatorView playIndicatorView;
            int i;
            int i2 = AnonymousClass2.$SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState[playingState.ordinal()];
            if (i2 == 1) {
                this.playIndicator.setVisibility(0);
                this.playIndicator.showBuffering();
                return;
            }
            if (i2 == 2) {
                this.playIndicator.setVisibility(0);
                playIndicatorView = this.playIndicator;
                i = R.drawable.ic_queue_play;
            } else if (i2 != 3) {
                this.playIndicator.setVisibility(4);
                return;
            } else {
                this.playIndicator.setVisibility(0);
                playIndicatorView = this.playIndicator;
                i = R.drawable.ic_queue_pause;
            }
            playIndicatorView.setPlayIndicator(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlayingTextAppearance(Context context, PlayingState playingState) {
            int i = AnonymousClass2.$SwitchMap$com$sonyericsson$music$playqueue$PlayqueueAdapter$PlayingState[playingState.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                TextStyleUtil.setTextStyle(context, true, this.text1, TextStyleUtil.TextStyle.MEDIUM);
                TextView textView = this.text2;
                TextStyleUtil.TextStyle textStyle = TextStyleUtil.TextStyle.SMALL_SECONDARY;
                TextStyleUtil.setTextStyle(context, true, textView, textStyle);
                TextStyleUtil.setTextStyle(context, true, this.text3, textStyle);
                return;
            }
            TextStyleUtil.setTextStyle(context, false, this.text1, TextStyleUtil.TextStyle.MEDIUM);
            TextView textView2 = this.text2;
            TextStyleUtil.TextStyle textStyle2 = TextStyleUtil.TextStyle.SMALL_SECONDARY;
            TextStyleUtil.setTextStyle(context, false, textView2, textStyle2);
            TextStyleUtil.setTextStyle(context, false, this.text3, textStyle2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlayqueueAdapter(Context context) {
        super(context);
        this.mIsBuffering = false;
        this.mIsPlaying = false;
        this.mCurrentTrack = null;
        this.mInPlayQueueMode = false;
        this.mContextMenuTouchAreaOnClickListener = new View.OnClickListener() { // from class: com.sonyericsson.music.playqueue.PlayqueueAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                view.showContextMenu();
            }
        };
    }

    private void setEnabled(View view, ViewHolder viewHolder, boolean z) {
        view.setEnabled(z);
        viewHolder.text1.setEnabled(z);
        viewHolder.text2.setEnabled(z);
        viewHolder.text3.setEnabled(z);
        viewHolder.contextMenuIcon.setEnabled(z);
        viewHolder.contextMenuTouchArea.setEnabled(z);
        ImageView imageView = viewHolder.hdAudioIcon;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        Track track;
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        setEnabled(view, viewHolder, cursor.getLong(cursor.getColumnIndex("available")) == 1);
        viewHolder.text1.setText(cursor.getString(cursor.getColumnIndex("title")));
        viewHolder.text2.setText(StringUtils.replaceUnknownArtistWithLocalizedString(context, cursor.getString(cursor.getColumnIndex("artist"))));
        int i = cursor.getInt(cursor.getColumnIndex("duration"));
        if (i >= 0) {
            viewHolder.text3.setVisibility(0);
            viewHolder.text3.setText(StringUtils.formatDuration(i / 1000));
        } else {
            viewHolder.text3.setVisibility(4);
        }
        PlayingState playingState = PlayingState.NONE;
        if (this.mInPlayQueueMode && (track = this.mCurrentTrack) != null && track.getPlayqueuePosition() == getCursor().getPosition()) {
            playingState = this.mIsBuffering ? PlayingState.BUFFERING : this.mIsPlaying ? PlayingState.PLAYING : PlayingState.PAUSED;
        }
        viewHolder.setPlayingIndicator(playingState);
        viewHolder.setPlayingTextAppearance(context, playingState);
        viewHolder.hdAudioIcon.setVisibility(cursor.getInt(cursor.getColumnIndex(PlayqueueStoreInternal.Columns.HD_AUDIO)) == 1 ? 0 : 8);
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = View.inflate(context, R.layout.listitem_expandable_frame, null);
        ViewStub viewStub = (ViewStub) inflate.findViewById(R.id.content_stub);
        viewStub.setLayoutResource(R.layout.listitem_playqueue);
        viewStub.setVisibility(0);
        ViewHolder viewHolder = new ViewHolder();
        inflate.setTag(viewHolder);
        viewHolder.text1 = (TextView) inflate.findViewById(R.id.text1);
        viewHolder.text2 = (TextView) inflate.findViewById(R.id.text2);
        viewHolder.text3 = (TextView) inflate.findViewById(R.id.text3);
        viewHolder.playIndicator = (PlayIndicatorView) inflate.findViewById(R.id.play_indicator);
        viewHolder.contextMenuIcon = (ImageView) inflate.findViewById(R.id.context_menu_icon);
        FrameLayout frameLayout = (FrameLayout) inflate.findViewById(R.id.context_menu_touch_area);
        viewHolder.contextMenuTouchArea = frameLayout;
        frameLayout.setOnClickListener(this.mContextMenuTouchAreaOnClickListener);
        viewHolder.hdAudioIcon = (ImageView) inflate.findViewById(R.id.high_res_indicator);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onLoadingStateChanged(PlayerState playerState) {
        boolean z = playerState.getLoadingState() == PlayerState.LoadingState.PREPARING;
        if (this.mIsBuffering != z) {
            this.mIsBuffering = z;
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPlayQueueChanged(PlayerState playerState) {
        swapCursor(playerState.getPlayQueueCursor());
        this.mCurrentTrack = playerState.getCurrentTrack();
        this.mInPlayQueueMode = playerState.isInPlayQueueMode();
        this.mIsPlaying = playerState.isPlaying();
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPlayQueueModeChanged(PlayerState playerState) {
        if (this.mInPlayQueueMode != playerState.isInPlayQueueMode()) {
            this.mInPlayQueueMode = playerState.isInPlayQueueMode();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPlayingStateChanged(PlayerState playerState) {
        if (this.mIsPlaying != playerState.isPlaying()) {
            this.mIsPlaying = playerState.isPlaying();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onTrackChanged(PlayerState playerState) {
        Track track = this.mCurrentTrack;
        if (track == null || !track.isSame(playerState.getCurrentTrack(), true)) {
            this.mCurrentTrack = playerState.getCurrentTrack();
            notifyDataSetChanged();
        }
    }
}
