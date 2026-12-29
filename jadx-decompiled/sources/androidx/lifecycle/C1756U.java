package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import p105Y1.C1485d;
import p201t1.C3156b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: androidx.lifecycle.U */
/* JADX INFO: loaded from: classes.dex */
public final class C1756U extends C1485d {

    /* JADX INFO: renamed from: l */
    public static C1756U f6102l;

    /* JADX INFO: renamed from: m */
    public static final C1485d f6103m = new C1485d(11);

    /* JADX INFO: renamed from: k */
    public final Application f6104k;

    public C1756U(Application application) {
        super(12);
        this.f6104k = application;
    }

    @Override // p105Y1.C1485d, androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: a */
    public final AbstractC1755T mo2643a(Class cls) {
        Application application = this.f6104k;
        if (application != null) {
            return m3589n(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // p105Y1.C1485d, androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: c */
    public final AbstractC1755T mo2645c(Class cls, C3156b c3156b) {
        if (this.f6104k != null) {
            return mo2643a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c3156b.f4505a).get(f6103m);
        if (application != null) {
            return m3589n(cls, application);
        }
        if (AbstractC1761a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.mo2643a(cls);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC1755T m3589n(Class cls, Application application) {
        if (!AbstractC1761a.class.isAssignableFrom(cls)) {
            return super.mo2643a(cls);
        }
        try {
            AbstractC1755T abstractC1755T = (AbstractC1755T) cls.getConstructor(Application.class).newInstance(application);
            AbstractC3284h.m5897d(abstractC1755T, "{\n                try {\n…          }\n            }");
            return abstractC1755T;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        }
    }
}
