package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import p105Y1.C1485d;
import p201t1.C3156b;
import p206u1.C3174a;
import p206u1.C3175b;
import p216w3.AbstractC3284h;
import p229z1.C3493e;
import p229z1.InterfaceC3494f;

/* JADX INFO: renamed from: androidx.lifecycle.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C1753Q implements InterfaceC1757V {

    /* JADX INFO: renamed from: i */
    public final Application f6094i;

    /* JADX INFO: renamed from: j */
    public final C1756U f6095j;

    /* JADX INFO: renamed from: k */
    public final Bundle f6096k;

    /* JADX INFO: renamed from: l */
    public final AbstractC1776p f6097l;

    /* JADX INFO: renamed from: m */
    public final C3493e f6098m;

    public C1753Q(Application application, InterfaceC3494f interfaceC3494f, Bundle bundle) {
        C1756U c1756u;
        this.f6098m = interfaceC3494f.getSavedStateRegistry();
        this.f6097l = interfaceC3494f.getLifecycle();
        this.f6096k = bundle;
        this.f6094i = application;
        if (application != null) {
            if (C1756U.f6102l == null) {
                C1756U.f6102l = new C1756U(application);
            }
            c1756u = C1756U.f6102l;
            AbstractC3284h.m5895b(c1756u);
        } else {
            c1756u = new C1756U(null);
        }
        this.f6095j = c1756u;
    }

    @Override // androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: a */
    public final AbstractC1755T mo2643a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m3584d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.InterfaceC1757V
    /* JADX INFO: renamed from: c */
    public final AbstractC1755T mo2645c(Class cls, C3156b c3156b) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) c3156b.f4505a;
        String str = (String) linkedHashMap.get(C3175b.f10867a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC1750N.f6086a) == null || linkedHashMap.get(AbstractC1750N.f6087b) == null) {
            if (this.f6097l != null) {
                return m3584d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C1756U.f6103m);
        boolean zIsAssignableFrom = AbstractC1761a.class.isAssignableFrom(cls);
        Constructor constructorM3585a = (!zIsAssignableFrom || application == null) ? AbstractC1754S.m3585a(cls, AbstractC1754S.f6100b) : AbstractC1754S.m3585a(cls, AbstractC1754S.f6099a);
        if (constructorM3585a == null) {
            return this.f6095j.mo2645c(cls, c3156b);
        }
        return (!zIsAssignableFrom || application == null) ? AbstractC1754S.m3586b(cls, constructorM3585a, AbstractC1750N.m3578c(c3156b)) : AbstractC1754S.m3586b(cls, constructorM3585a, application, AbstractC1750N.m3578c(c3156b));
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1755T m3584d(Class cls, String str) {
        AutoCloseable autoCloseable;
        Application application;
        AbstractC1776p abstractC1776p = this.f6097l;
        if (abstractC1776p == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC1761a.class.isAssignableFrom(cls);
        Constructor constructorM3585a = (!zIsAssignableFrom || this.f6094i == null) ? AbstractC1754S.m3585a(cls, AbstractC1754S.f6100b) : AbstractC1754S.m3585a(cls, AbstractC1754S.f6099a);
        if (constructorM3585a == null) {
            if (this.f6094i != null) {
                return this.f6095j.mo2643a(cls);
            }
            if (C1485d.f5171j == null) {
                C1485d.f5171j = new C1485d(12);
            }
            C1485d c1485d = C1485d.f5171j;
            AbstractC3284h.m5895b(c1485d);
            return c1485d.mo2643a(cls);
        }
        C3493e c3493e = this.f6098m;
        AbstractC3284h.m5895b(c3493e);
        Bundle bundle = this.f6096k;
        Bundle bundleM6117a = c3493e.m6117a(str);
        Class[] clsArr = C1747K.f6077f;
        C1747K c1747kM3577b = AbstractC1750N.m3577b(bundleM6117a, bundle);
        C1748L c1748l = new C1748L(str, c1747kM3577b);
        c1748l.m3575e(abstractC1776p, c3493e);
        EnumC1775o enumC1775o = ((C1785y) abstractC1776p).f6139d;
        if (enumC1775o == EnumC1775o.f6124j || enumC1775o.compareTo(EnumC1775o.f6126l) >= 0) {
            c3493e.m6120d();
        } else {
            abstractC1776p.mo3597a(new C1767g(abstractC1776p, c3493e));
        }
        AbstractC1755T abstractC1755TM3586b = (!zIsAssignableFrom || (application = this.f6094i) == null) ? AbstractC1754S.m3586b(cls, constructorM3585a, c1747kM3577b) : AbstractC1754S.m3586b(cls, constructorM3585a, application, c1747kM3577b);
        abstractC1755TM3586b.getClass();
        C3174a c3174a = abstractC1755TM3586b.f6101a;
        if (c3174a == null) {
            return abstractC1755TM3586b;
        }
        if (c3174a.f10866d) {
            C3174a.m5807a(c1748l);
            return abstractC1755TM3586b;
        }
        synchronized (c3174a.f10863a) {
            autoCloseable = (AutoCloseable) c3174a.f10864b.put("androidx.lifecycle.savedstate.vm.tag", c1748l);
        }
        C3174a.m5807a(autoCloseable);
        return abstractC1755TM3586b;
    }
}
