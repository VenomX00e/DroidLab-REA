package p162l;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p113a1.AbstractC1583A;

/* JADX INFO: renamed from: l.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2506s0 {

    /* JADX INFO: renamed from: a */
    public static final Method f8689a;

    static {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            f8689a = declaredMethod;
            if (declaredMethod.isAccessible()) {
                return;
            }
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4855a(View view) {
        Field field = AbstractC1583A.f5416a;
        return view.getLayoutDirection() == 1;
    }
}
