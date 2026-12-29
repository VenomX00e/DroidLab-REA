package p034G3;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p029F3.C0614s;
import p029F3.InterfaceC0616t;
import p171m3.AbstractC2540a;

/* JADX INFO: renamed from: G3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0649b extends AbstractC2540a implements InterfaceC0616t {
    private volatile Object _preHandler;

    public C0649b() {
        super(C0614s.f2589i);
        this._preHandler = this;
    }

    @Override // p029F3.InterfaceC0616t
    /* JADX INFO: renamed from: u */
    public final void mo142u(Throwable th) {
        Method declaredMethod;
        if (Build.VERSION.SDK_INT < 28) {
            Object obj = this._preHandler;
            if (obj != this) {
                declaredMethod = (Method) obj;
            } else {
                try {
                    declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
                    if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isStatic(declaredMethod.getModifiers())) {
                        declaredMethod = null;
                    }
                } catch (Throwable unused) {
                }
                this._preHandler = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, null) : null;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
        }
    }
}
