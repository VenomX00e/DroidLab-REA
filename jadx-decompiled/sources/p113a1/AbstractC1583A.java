package p113a1;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: a1.A */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1583A {

    /* JADX INFO: renamed from: a */
    public static Field f5416a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f5417b = false;

    static {
        new WeakHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x0029, B:17:0x0033), top: B:32:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    /* JADX INFO: renamed from: a */
    public static void m2996a(ViewGroup viewGroup, C1608b c1608b) {
        View.AccessibilityDelegate accessibilityDelegateM3190a;
        Object obj;
        if (c1608b == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                accessibilityDelegateM3190a = AbstractC1629w.m3190a(viewGroup);
            } else if (f5417b) {
                accessibilityDelegateM3190a = null;
            } else if (f5416a == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    f5416a = declaredField;
                    declaredField.setAccessible(true);
                    try {
                        obj = f5416a.get(viewGroup);
                        if (obj instanceof View.AccessibilityDelegate) {
                            accessibilityDelegateM3190a = (View.AccessibilityDelegate) obj;
                        } else {
                            accessibilityDelegateM3190a = null;
                        }
                    } catch (Throwable unused) {
                        f5417b = true;
                    }
                } catch (Throwable unused2) {
                    f5417b = true;
                }
            } else {
                obj = f5416a.get(viewGroup);
                if (obj instanceof View.AccessibilityDelegate) {
                    accessibilityDelegateM3190a = (View.AccessibilityDelegate) obj;
                } else {
                    accessibilityDelegateM3190a = null;
                }
            }
            if (accessibilityDelegateM3190a instanceof C1607a) {
                c1608b = new C1608b();
            }
        }
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(c1608b != null ? c1608b.f5455b : null);
    }
}
