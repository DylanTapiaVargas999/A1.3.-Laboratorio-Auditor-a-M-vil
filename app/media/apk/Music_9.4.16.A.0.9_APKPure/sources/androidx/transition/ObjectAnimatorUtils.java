package androidx.transition;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;
/* loaded from: classes.dex */
abstract class ObjectAnimatorUtils {

    /* loaded from: classes.dex */
    static class Api21Impl {
        static <T, V> ObjectAnimator ofObject(T t, Property<T, V> property, Path path) {
            return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ObjectAnimator ofPointF(Object obj, Property property, Path path) {
        return Api21Impl.ofObject(obj, property, path);
    }
}
