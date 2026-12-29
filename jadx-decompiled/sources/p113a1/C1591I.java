package p113a1;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p088T0.C1369c;

/* JADX INFO: renamed from: a1.I */
/* JADX INFO: loaded from: classes.dex */
public final class C1591I extends AbstractC1594L {

    /* JADX INFO: renamed from: c */
    public static Field f5423c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f5424d = false;

    /* JADX INFO: renamed from: e */
    public static Constructor f5425e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f5426f = false;

    /* JADX INFO: renamed from: a */
    public WindowInsets f5427a = m3011e();

    /* JADX INFO: renamed from: b */
    public C1369c f5428b;

    /* JADX INFO: renamed from: e */
    private static WindowInsets m3011e() {
        if (!f5424d) {
            try {
                f5423c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f5424d = true;
        }
        Field field = f5423c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e4);
            }
        }
        if (!f5426f) {
            try {
                f5425e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e5);
            }
            f5426f = true;
        }
        Constructor constructor = f5425e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e6);
            }
        }
        return null;
    }

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: b */
    public C1603V mo3012b() {
        m3015a();
        C1603V c1603vM3069a = C1603V.m3069a(this.f5427a, null);
        C1601T c1601t = c1603vM3069a.f5447a;
        c1601t.mo3023n(null);
        c1601t.mo3032p(this.f5428b);
        return c1603vM3069a;
    }

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: c */
    public void mo3013c(C1369c c1369c) {
        this.f5428b = c1369c;
    }

    @Override // p113a1.AbstractC1594L
    /* JADX INFO: renamed from: d */
    public void mo3014d(C1369c c1369c) {
        WindowInsets windowInsets = this.f5427a;
        if (windowInsets != null) {
            this.f5427a = windowInsets.replaceSystemWindowInsets(c1369c.f4918a, c1369c.f4919b, c1369c.f4920c, c1369c.f4921d);
        }
    }
}
