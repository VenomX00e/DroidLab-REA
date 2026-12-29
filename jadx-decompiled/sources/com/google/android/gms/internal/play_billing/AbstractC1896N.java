package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.N */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1896N extends AbstractC1922a0 implements InterfaceFutureC1913W {

    /* JADX INFO: renamed from: l */
    public static final Object f6587l = new Object();

    /* JADX INFO: renamed from: m */
    public static final C1911V f6588m = new C1911V(C1919Z.class);

    /* JADX INFO: renamed from: n */
    public static final boolean f6589n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC1541a f6590o;

    /* JADX INFO: renamed from: i */
    public volatile Object f6591i;

    /* JADX INFO: renamed from: j */
    public volatile C1881H f6592j;

    /* JADX INFO: renamed from: k */
    public volatile C1894M f6593k;

    static {
        boolean z4;
        AbstractC1541a c1890k;
        Throwable th;
        Throwable th2;
        try {
            z4 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z4 = false;
        }
        f6589n = z4;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                c1890k = new C1892L();
            } catch (Error | Exception e2) {
                try {
                    c1890k = new C1887J();
                } catch (Error | Exception e4) {
                    th3 = e4;
                    c1890k = new C1890K();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                c1890k = new C1887J();
            } catch (NoClassDefFoundError unused2) {
                c1890k = new C1890K();
            }
        }
        th = null;
        th2 = null;
        f6590o = c1890k;
        if (th != null) {
            C1911V c1911v = f6588m;
            Logger loggerM3903a = c1911v.m3903a();
            Level level = Level.SEVERE;
            loggerM3903a.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c1911v.m3903a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3870c(C1894M c1894m) {
        c1894m.f6583a = null;
        while (true) {
            C1894M c1894m2 = this.f6593k;
            if (c1894m2 != C1894M.f6582c) {
                C1894M c1894m3 = null;
                while (c1894m2 != null) {
                    C1894M c1894m4 = c1894m2.f6584b;
                    if (c1894m2.f6583a != null) {
                        c1894m3 = c1894m2;
                    } else if (c1894m3 != null) {
                        c1894m3.f6584b = c1894m4;
                        if (c1894m3.f6583a == null) {
                        }
                    } else if (!f6590o.mo2851i0(this, c1894m2, c1894m4)) {
                    }
                    c1894m2 = c1894m4;
                }
                return;
            }
            return;
        }
    }
}
