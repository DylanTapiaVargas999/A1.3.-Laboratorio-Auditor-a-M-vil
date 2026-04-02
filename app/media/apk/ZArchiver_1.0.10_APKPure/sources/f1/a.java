package f1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import y0.c;
/* loaded from: classes.dex */
public final class a extends ReplacementSpan {

    /* renamed from: c  reason: collision with root package name */
    public static final float f786c = c.a(8);

    /* renamed from: d  reason: collision with root package name */
    public static final float f787d = c.a(4);

    /* renamed from: a  reason: collision with root package name */
    public final int f788a;

    /* renamed from: b  reason: collision with root package name */
    public final int f789b = -1;

    public a(int i2) {
        this.f788a = i2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        Paint paint2 = new Paint(paint);
        paint2.setColor(this.f788a);
        float f3 = i4;
        float f4 = f787d;
        float f5 = f3 + f4;
        float textSize = paint2.getTextSize() + f5 + f4;
        float measureText = paint2.measureText(charSequence.subSequence(i2, i3).toString());
        float f6 = f786c;
        float f7 = 2.0f * f6;
        canvas.drawRoundRect(new RectF(f2, f3, Math.round(measureText + f6 + f6) + f2, textSize), f7, f7, paint2);
        paint2.setColor(this.f789b);
        canvas.drawText(charSequence, i2, i3, f6 + f2, (paint2.getTextSize() * 0.9f) + f5, paint2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        float measureText = paint.measureText(charSequence.subSequence(i2, i3).toString());
        float f2 = f786c;
        return Math.round(measureText + f2 + f2);
    }
}
