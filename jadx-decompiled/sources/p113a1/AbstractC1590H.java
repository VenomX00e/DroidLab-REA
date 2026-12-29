package p113a1;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: a1.H */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1590H {

    /* JADX INFO: renamed from: a */
    public static final Field f5419a;

    /* JADX INFO: renamed from: b */
    public static final Field f5420b;

    /* JADX INFO: renamed from: c */
    public static final Field f5421c;

    /* JADX INFO: renamed from: d */
    public static final boolean f5422d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f5419a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f5420b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f5421c = declaredField3;
            declaredField3.setAccessible(true);
            f5422d = true;
        } catch (ReflectiveOperationException e2) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
        }
    }
}
