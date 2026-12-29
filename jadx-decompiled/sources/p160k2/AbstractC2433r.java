package p160k2;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: k2.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2433r {

    /* JADX INFO: renamed from: a */
    public static final Object f8436a = new Object();

    /* JADX INFO: renamed from: b */
    public static boolean f8437b;

    /* JADX INFO: renamed from: c */
    public static int f8438c;

    /* JADX INFO: renamed from: a */
    public static void m4772a(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            throw new IllegalStateException("Must be called on " + handler.getLooper().getThread().getName() + " thread, but got " + name + ".");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4773b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4774c(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4775d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
