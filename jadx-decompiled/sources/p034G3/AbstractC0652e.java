package p034G3;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p152i3.C2241h;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: G3.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0652e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f2717a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objM6062s;
        try {
            objM6062s = new C0651d(m1254a(Looper.getMainLooper()));
        } catch (Throwable th) {
            objM6062s = AbstractC3457a.m6062s(th);
        }
        if (objM6062s instanceof C2241h) {
            objM6062s = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m1254a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            AbstractC3284h.m5896c(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
