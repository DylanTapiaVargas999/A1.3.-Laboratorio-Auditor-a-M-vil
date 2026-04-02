package com.sonyericsson.music.proxyservice.audiosystem;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.sonyericsson.music.proxyservice.worker.Task;
/* loaded from: classes.dex */
public class AudioManagerWrapper {
    private AudioManager mAudioManager;
    private AudioFocusRequest mFocusRequest;

    public AudioManagerWrapper(Context context) {
        if (context != null) {
            this.mAudioManager = (AudioManager) context.getSystemService("audio");
        }
    }

    @TargetApi(Task.SHUFFLE_NEXT)
    private int abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest = this.mFocusRequest;
        if (audioFocusRequest != null) {
            return this.mAudioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
        return 0;
    }

    private int abandonAudioFocusPreO(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        return this.mAudioManager.abandonAudioFocus(onAudioFocusChangeListener);
    }

    @TargetApi(Task.SHUFFLE_NEXT)
    private int requestAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i) {
        AudioFocusRequest build = new AudioFocusRequest.Builder(i).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setOnAudioFocusChangeListener(onAudioFocusChangeListener).build();
        this.mFocusRequest = build;
        return this.mAudioManager.requestAudioFocus(build);
    }

    private int requestAudioFocusPreO(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        return this.mAudioManager.requestAudioFocus(onAudioFocusChangeListener, i, i2);
    }

    public int abandonAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        return abandonAudioFocus();
    }

    public int requestAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        return requestAudioFocus(onAudioFocusChangeListener, i2);
    }
}
