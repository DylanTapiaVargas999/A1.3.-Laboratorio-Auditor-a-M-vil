package y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public final class f {

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f2147a;

        public a(View view) {
            this.f2147a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f2147a.setVisibility(0);
        }
    }

    public static void a(View view) {
        view.setAlpha(1.0f);
        view.animate().alpha(0.0f).setInterpolator(new AccelerateInterpolator(2.0f)).setDuration(200).setListener(new i(view));
    }

    public static void b(View view) {
        view.setAlpha(0.0f);
        view.animate().alpha(1.0f).setInterpolator(new DecelerateInterpolator(2.0f)).setDuration(300).setListener(new h(view));
    }

    public static void c(ImageView imageView, Bitmap bitmap) {
        imageView.animate().alpha(0.3f).setInterpolator(new AccelerateInterpolator(2.0f)).setDuration(150).setListener(new j(imageView, bitmap));
    }

    public static void d(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setBreakStrategy(0);
        textView.setHyphenationFrequency(0);
    }

    public static void e(TextView textView, String str, String str2) {
        int indexOf;
        if (str2 != null && (indexOf = str.toLowerCase().indexOf(str2)) >= 0) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 33);
            textView.setText(spannableString);
            return;
        }
        textView.setText(str);
    }

    public static void f(View view) {
        view.setTranslationY(((View) view.getParent()).getBottom() - view.getTop());
        view.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator(2.0f)).setDuration(500L).setListener(new a(view));
    }
}
