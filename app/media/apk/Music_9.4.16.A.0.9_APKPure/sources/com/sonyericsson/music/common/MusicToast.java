package com.sonyericsson.music.common;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class MusicToast {
    public static Toast create(Context context, int i, int i2) {
        return create(context, context.getString(i), i2);
    }

    public static Toast create(Context context, CharSequence charSequence, int i) {
        if (Build.VERSION.SDK_INT < 30) {
            View inflate = LayoutInflater.from(context).inflate(R.layout.transient_notification, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.message)).setText(charSequence);
            Toast toast = new Toast(context);
            toast.setDuration(i);
            toast.setView(inflate);
            return toast;
        }
        return Toast.makeText(context, charSequence, i);
    }

    public static void show(Context context, int i, int i2) {
        show(context, context.getString(i), i2);
    }

    public static void show(Context context, CharSequence charSequence, int i) {
        create(context, charSequence, i).show();
    }
}
