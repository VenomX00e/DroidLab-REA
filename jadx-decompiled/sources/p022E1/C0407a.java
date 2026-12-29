package p022E1;

import android.app.Activity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import p027F1.C0460c;
import p027F1.C0461d;
import p051K1.C0970b;
import p216w3.AbstractC3284h;
import p216w3.C3280d;

/* JADX INFO: renamed from: E1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0407a {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f1969a;

    public /* synthetic */ C0407a(ClassLoader classLoader) {
        this.f1969a = classLoader;
    }

    /* JADX INFO: renamed from: a */
    public C0461d m959a(Object obj, C3280d c3280d, Activity activity, C0970b c0970b) throws IllegalAccessException, InvocationTargetException {
        C0460c c0460c = new C0460c(c3280d, c0970b);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f1969a, new Class[]{m960b()}, c0460c);
        AbstractC3284h.m5897d(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, m960b()).invoke(obj, activity, objNewProxyInstance);
        return new C0461d(obj.getClass().getMethod("removeWindowLayoutInfoListener", m960b()), obj, objNewProxyInstance);
    }

    /* JADX INFO: renamed from: b */
    public Class m960b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f1969a.loadClass("java.util.function.Consumer");
        AbstractC3284h.m5897d(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
