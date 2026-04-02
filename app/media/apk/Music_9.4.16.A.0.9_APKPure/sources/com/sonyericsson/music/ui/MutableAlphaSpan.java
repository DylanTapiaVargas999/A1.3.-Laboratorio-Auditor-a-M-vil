package com.sonyericsson.music.ui;

import android.os.Parcel;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
/* loaded from: classes.dex */
public class MutableAlphaSpan extends ForegroundColorSpan {
    private int mAlpha;

    public MutableAlphaSpan(int i) {
        super(0);
        this.mAlpha = i;
    }

    public MutableAlphaSpan(Parcel parcel) {
        super(0);
        this.mAlpha = parcel.readInt();
    }

    @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setAlpha(int i) {
        this.mAlpha = i;
    }

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setAlpha(this.mAlpha);
    }

    @Override // android.text.style.ForegroundColorSpan, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mAlpha);
    }
}
